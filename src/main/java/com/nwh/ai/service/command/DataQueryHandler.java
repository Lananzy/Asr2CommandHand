package com.nwh.ai.service.command;

import dev.langchain4j.data.document.Metadata;
import com.nwh.framework.util.response.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@EnableConfigurationProperties(DataQueryHandler.DataSourceConfig.class)
public class DataQueryHandler implements CommandHandler {

    @Autowired
    private DataSourceConfig dataSourceConfig;

    @Override
    public ResponseEntity execute(Metadata metadata, String voiceInput) {
        ResponseEntity responseEntity = new ResponseEntity();
        String sql = metadata.getString("target");
        responseEntity.setType("DATA_QUERY");
        responseEntity.setMessage("查询SQL:" + sql);

        try (Connection conn = DriverManager.getConnection(
                dataSourceConfig.getUrl(),
                dataSourceConfig.getUsername(),
                dataSourceConfig.getPassword()
        );
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            List<Map<String, Object>> dataList = new ArrayList<>();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.put(metaData.getColumnName(i), rs.getObject(i));
                }
                dataList.add(row);
            }

            if (!dataList.isEmpty()) {
                responseEntity.setCode("1");
                responseEntity.setData(dataList);
            } else {
                responseEntity.setCode("0");
                responseEntity.setMessage("查询结果为空");
                responseEntity.setData(null);
            }
            return responseEntity;

        } catch (SQLException e) {
            responseEntity.setCode("0");
            responseEntity.setMessage("查询失败: " + e.getMessage());
            return responseEntity;
        }
    }

    @ConfigurationProperties(prefix = "spring.datasource")
    public static class DataSourceConfig {
        private String url;
        private String username;
        private String password;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}