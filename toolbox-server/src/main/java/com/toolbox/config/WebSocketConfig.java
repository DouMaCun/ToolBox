package com.toolbox.config;

import com.toolbox.module.alspdvlc.ws.VlcStreamHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

/**
 * WebSocket 配置，注册 VLC 视频流处理器的端点。
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final VlcStreamHandler vlcStreamHandler;

    /** 构造注入 VLC 视频流处理器 */
    public WebSocketConfig(VlcStreamHandler vlcStreamHandler) {
        this.vlcStreamHandler = vlcStreamHandler;
    }

    /**
     * 注册 WebSocket 端点 {@code /ws/vlc/stream}。
     * 前端通过 {@code ws://host:port/ws/vlc/stream?deviceId=1} 连接，
     * 后端将 RTSP 流转码后通过 WebSocket 推送 MPEG1 视频。
     */
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(vlcStreamHandler, "/ws/vlc/stream")
                .setAllowedOriginPatterns("*");
    }
}
