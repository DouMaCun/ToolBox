package com.toolbox;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 百宝箱应用启动入口。
 * 开启 MyBatis-Plus Mapper 自动扫描，扫描 {@code com.toolbox.module.**.mapper} 包。
 */
@SpringBootApplication
@MapperScan("com.toolbox.module.**.mapper")
public class ToolBoxApplication {

    /** 应用主入口：引导 Spring Boot 启动并初始化所有模块。 */
    public static void main(String[] args) {
        SpringApplication.run(ToolBoxApplication.class, args);
    }
}
