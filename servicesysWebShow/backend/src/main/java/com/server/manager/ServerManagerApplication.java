package com.server.manager;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mail.MailSenderAutoConfiguration;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(exclude = {MailSenderAutoConfiguration.class})
@EnableScheduling
@MapperScan("com.server.manager.mapper")
public class ServerManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServerManagerApplication.class, args);
        System.out.println("==========================================");
        System.out.println("  机房服务器管理平台启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("  接口文档: http://localhost:8080/doc.html");
        System.out.println("  H2控制台: http://localhost:8080/h2-console");
        System.out.println("  Druid监控: http://localhost:8080/druid");
        System.out.println("==========================================");
    }
}