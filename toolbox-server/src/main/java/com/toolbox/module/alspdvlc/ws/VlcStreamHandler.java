package com.toolbox.module.alspdvlc.ws;

import cn.hutool.core.util.StrUtil;
import com.toolbox.module.alspdvlc.entity.VlcDevice;
import com.toolbox.module.alspdvlc.service.VlcDeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.AbstractWebSocketHandler;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * VLC 视频流 WebSocket 处理器。
 * 接收前端 WebSocket 连接，根据 {@code deviceId} 参数查找设备，
 * 启动 FFmpeg 子进程将 RTSP 流实时转码为 MPEG1 TS 并通过 WebSocket 二进制帧推送到前端。
 * 每个连接对应一个 FFmpeg 进程，连接关闭时自动销毁。
 */
@Slf4j
@Component
public class VlcStreamHandler extends AbstractWebSocketHandler {

    /** 设备 Service，用于查询 RTSP 地址及设备状态 */
    private final VlcDeviceService deviceService;
    /** FFmpeg 可执行文件路径，从配置项 {@code toolbox.ffmpeg-path} 读取，默认 "ffmpeg" */
    private final String ffmpegPath;
    /** 连接会话 ID → FFmpeg 进程的映射，用于连接关闭时销毁对应进程 */
    private final Map<String, Process> streamProcesses = new ConcurrentHashMap<>();

    /** 构造注入设备 Service 和 FFmpeg 路径 */
    public VlcStreamHandler(VlcDeviceService deviceService,
                            @Value("${toolbox.ffmpeg-path:ffmpeg}") String ffmpegPath) {
        this.deviceService = deviceService;
        this.ffmpegPath = ffmpegPath;
    }

    /**
     * WebSocket 连接建立后触发。
     * <ol>
     *   <li>从 query string 解析 {@code deviceId}</li>
     *   <li>查库获取设备信息及状态</li>
     *   <li>拼装带认证的 RTSP URL</li>
     *   <li>启动 FFmpeg 子进程转码，将输出通过 WebSocket 推送到前端</li>
     * </ol>
     * 为避免响应延迟，转码阶段在 WebSocket 回调线程中同步执行。
     */
    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        String deviceId = getDeviceId(session);
        if (deviceId == null) {
            closeSession(session, CloseStatus.BAD_DATA);
            return;
        }

        VlcDevice device = deviceService.getById(Long.valueOf(deviceId));
        if (device == null || device.getStatus() == 0) {
            closeSession(session, CloseStatus.NORMAL);
            return;
        }

        String rtspUrl = buildRtspUrl(device);
        log.info("VLC stream connected: device={}, rtsp={}", device.getName(), rtspUrl);

        try {
            ProcessBuilder pb = new ProcessBuilder(
                    ffmpegPath,
                    "-rtsp_transport", "tcp",
                    "-i", rtspUrl,
                    "-f", "mpegts",
                    "-codec:v", "mpeg1video",
                    "-b:v", "800k",
                    "-r", "25",
                    "-an",
                    "-"
            );
            pb.redirectErrorStream(true);
            Process process = pb.start();
            streamProcesses.put(session.getId(), process);

            byte[] buf = new byte[8192];
            try (var in = process.getInputStream()) {
                int len;
                while ((len = in.read(buf)) != -1 && session.isOpen()) {
                    session.sendMessage(new BinaryMessage(buf, 0, len, true));
                }
            }
        } catch (Exception e) {
            log.error("Stream error for device {}: {}", device.getName(), e.getMessage());
            try {
                session.sendMessage(new TextMessage("error: " + e.getMessage()));
            } catch (IOException ignored) {}
        } finally {
            cleanup(session);
        }
    }

    /** WebSocket 连接关闭后触发，清理 FFmpeg 进程资源 */
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        cleanup(session);
    }

    /** WebSocket 传输异常时触发，记录日志并清理资源 */
    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) {
        log.error("WS transport error: {}", exception.getMessage());
        cleanup(session);
        try {
            session.close();
        } catch (IOException ignored) {}
    }

    /** 不支持分片消息，每条 WebSocket 帧作为完整单位处理 */
    @Override
    public boolean supportsPartialMessages() {
        return false;
    }

    /**
     * 根据设备配置构建带认证信息的完整 RTSP URL。
     * 若设备配置了用户名密码，则插入 {@code username:password@} 到 {@code rtsp://} 之后。
     */
    private String buildRtspUrl(VlcDevice device) {
        String url = device.getRtspUrl();
        if (StrUtil.isNotBlank(device.getUsername()) && StrUtil.isNotBlank(device.getPassword())) {
            String prefix = "rtsp://";
            if (url.startsWith(prefix)) {
                url = prefix + device.getUsername() + ":" + device.getPassword() + "@"
                        + url.substring(prefix.length());
            }
        }
        return url;
    }

    /** 从 WebSocket 连接的 query string 中提取 {@code deviceId} 参数 */
    private String getDeviceId(WebSocketSession session) {
        String query = session.getUri() != null ? session.getUri().getQuery() : null;
        if (StrUtil.isBlank(query)) return null;
        for (String param : query.split("&")) {
            String[] kv = param.split("=", 2);
            if (kv.length == 2 && "deviceId".equals(kv[0])) {
                return kv[1];
            }
        }
        return null;
    }

    /** 销毁指定会话对应的 FFmpeg 进程（若仍在运行则强制终止） */
    private void cleanup(WebSocketSession session) {
        Process process = streamProcesses.remove(session.getId());
        if (process != null && process.isAlive()) {
            process.destroyForcibly();
        }
    }

    /** 关闭 WebSocket 会话，忽略关闭过程中的 IO 异常 */
    private void closeSession(WebSocketSession session, CloseStatus status) {
        try {
            session.close(status);
        } catch (IOException ignored) {}
    }
}
