## ToolBox — 百宝箱

日常开发工具集，当前包含 **VLC 视频播放器** 模块，用于管理 IPC 摄像头设备并实时查看 RTSP 视频流。

### 项目结构

```
ToolBox
├── toolbox-server/        Spring Boot 后端 (Java 17, port 60003)
├── toolbox-ui/            Vue 3 前端 (Vite, port 50003)
├── sql/                   数据库初始化脚本
└── pom.xml                父 POM
```

### 技术栈

**后端**
- Spring Boot 3.2.0
- MyBatis Plus 3.5.5
- Druid 连接池
- MySQL 8
- WebSocket (JSR 356)
- FFmpeg (RTSP → MPEG1 实时转码)

**前端**
- Vue 3 + Composition API
- Vite 5
- Vue Router 4 (Hash 模式)
- Axios
- JSMpeg (WebSocket 视频解码播放)

### 功能

- IPC 设备 CRUD：添加、编辑、删除摄像头设备，配置 RTSP 地址、用户名/密码、排序等
- 多路播放器：支持 1 / 4 路同时播放，通过 WebSocket 实时拉取视频流
- 设备状态管理：启用/停用控制

### 快速开始

**环境要求**

- Java 17+
- Node.js 18+
- MySQL 8.0+
- FFmpeg（需在系统 PATH 中可用，或通过 `toolbox.ffmpeg-path` 配置）

**1. 初始化数据库**

执行 `sql/tool_vlc_device.sql` 创建数据库表：

```bash
mysql -u root -p alspd-ai < sql/tool_vlc_device.sql
```

数据库连接配置见 `toolbox-server/src/main/resources/application.yml`，可按需修改。

**2. 启动后端**

```bash
cd toolbox-server
mvn spring-boot:run
```

后端默认运行在 `http://localhost:60003`。

**3. 启动前端**

```bash
cd toolbox-ui
npm install
npm run dev
```

前端开发服务器运行在 `http://localhost:50003`，API 和 WebSocket 请求会自动代理到后端。

### 配置说明

`application.yml` 中的关键配置项：

| 配置项 | 默认值 | 说明 |
|---|---|---|
| `server.port` | 60003 | 后端端口 |
| `spring.datasource.druid.url` | — | 数据库连接地址 |
| `toolbox.ffmpeg-path` | ffmpeg | FFmpeg 可执行文件路径 |

### 工作原理

```
浏览器 (JSMpeg) ←--- WebSocket (Binary Message) ---→ 后端 (VlcStreamHandler)
                                                         │
                                                    FFmpeg 子进程
                                                  (RTSP → MPEG1 TS)
                                                         │
                                                    摄像头 (RTSP)
```

前端通过 WebSocket 连接到 `/ws/vlc/stream?deviceId={id}`，后端启动 FFmpeg 子进程从摄像头拉取 RTSP 流并转码为 MPEG1 视频，通过 WebSocket 二进制帧推送到前端，前端使用 JSMpeg 在 Canvas 上解码渲染。

### 项目 License

内部项目，暂无开源协议。
