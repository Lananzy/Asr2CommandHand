package com.nwh;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"com.nwh.ai", "com.nwh.framework",  "com.nwh.minio.**","com.nwh.minio.config","com.nwh","com.nwh.framework.base","com.nwh.product"})
@MapperScan(basePackages = {"com.nwh.ai.dao",  "com.nwh.framework.**.dao","com.nwh.product.dao"})
@SpringBootApplication
public class AiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiApplication.class, args);
    }

}
