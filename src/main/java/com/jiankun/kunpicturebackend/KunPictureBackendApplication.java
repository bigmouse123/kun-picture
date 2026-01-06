package com.jiankun.kunpicturebackend;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@Slf4j
@SpringBootApplication
@EnableAsync
@MapperScan("com.jiankun.kunpicturebackend.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
public class KunPictureBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(KunPictureBackendApplication.class, args);
        String repeat = "====================";
        log.warn("\n{} 智能协同云图库启动成功 {}", repeat, repeat);
    }

}
