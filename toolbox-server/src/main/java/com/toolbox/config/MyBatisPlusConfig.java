package com.toolbox.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

/**
 * MyBatis-Plus 配置，注册自动填充处理器。
 * 在插入时自动填充创建时间、更新时间、逻辑删除标记；
 * 在更新时自动填充更新时间。
 */
@Configuration
public class MyBatisPlusConfig {

    /**
     * 注册 MetaObjectHandler，接管实体字段的自动填充逻辑。
     * 无需在每个实体/service 层手动 setTime / setIsDeleted。
     */
    @Bean
    public MetaObjectHandler metaObjectHandler() {
        return new MetaObjectHandler() {
            /** 插入时自动填充 createTime、updateTime、isDeleted */
            @Override
            public void insertFill(MetaObject metaObject) {
                this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
                this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
                this.strictInsertFill(metaObject, "isDeleted", Integer.class, 0);
            }

            /** 更新时自动填充 updateTime */
            @Override
            public void updateFill(MetaObject metaObject) {
                this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
            }
        };
    }
}
