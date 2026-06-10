-- ToolBox VLC 模块 - 设备表
DROP TABLE IF EXISTS `tool_vlc_device`;
CREATE TABLE `tool_vlc_device` (
  `id`            BIGINT       NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `name`          VARCHAR(100) NOT NULL                  COMMENT '设备名称',
  `rtsp_url`      VARCHAR(500) NOT NULL                  COMMENT 'RTSP流地址',
  `username`      VARCHAR(50)  DEFAULT NULL              COMMENT '登录用户名',
  `password`      VARCHAR(100) DEFAULT NULL              COMMENT '登录密码',
  `status`        TINYINT      DEFAULT 1                 COMMENT '状态 0-停用 1-启用',
  `sort_order`    INT          DEFAULT 0                 COMMENT '排序号',
  `remark`        VARCHAR(500) DEFAULT NULL              COMMENT '备注',
  `create_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted`    TINYINT      DEFAULT 0                 COMMENT '逻辑删除 0-未删除 1-已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='VLC设备表';
