package com.nwh.ai.service.command;


import dev.langchain4j.data.document.Metadata;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.nwh.framework.util.response.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class DataQueryHandler implements CommandHandler {
    private static final String DB_URL = "jdbc:mysql://172.168.10.91:2883/nwh_zhangye_new?serverTimezone=GMT%2B8&useSSL=true&allowMultiQueries=true";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "/S|e1v9EqbAN2";

    @Override
    public ResponseEntity execute(Metadata metadata, String voiceInput) {
        ResponseEntity responseEntity=new ResponseEntity();
        String sql = metadata.getString("target");
        responseEntity.setType("DATA_QUERY");
        responseEntity.setMessage("查询SQL:"+sql);

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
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
            }else {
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
}