package com.nwh.ai;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@ComponentScan(basePackages = {"com.nwh.ai", "com.nwh.framework",  "com.nwh.minio.**","com.nwh.minio.config","com.nwh","com.nwh.framework.base"})
@MapperScan(basePackages = {"com.nwh.ai.dao.**",  "com.nwh.framework.**.dao.**"})
@SpringBootApplication
public class AiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiApplication.class, args);
    }

}
