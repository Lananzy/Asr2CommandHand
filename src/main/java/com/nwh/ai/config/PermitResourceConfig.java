package com.nwh.ai.config;

import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.YamlMapFactoryBean;
import org.springframework.core.env.Environment;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Component
public class PermitResourceConfig {

    @Autowired
    private Environment environment;
    @Value("${auth.public_urls}")
    private String permitUrlsStr;
    /**
     * 指定被 spring security 忽略的URL
     */
    @SneakyThrows
    public List<String> getPermitList() {
        if (permitUrlsStr.isEmpty()) {
            return Arrays.asList("/".split(","));
        }
        List<String> permitList = Arrays.asList(permitUrlsStr.split(","));
        return permitList;
    }
}
