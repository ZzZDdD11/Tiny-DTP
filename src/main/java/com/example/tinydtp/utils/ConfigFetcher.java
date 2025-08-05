package com.example.tinydtp.utils;


import com.example.tinydtpserver.model.ThreadPoolConfig;
import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ConfigFetcher {
    private final String serverAddr = "http://localhost:8080"; // 服务端地址
    private final Gson gson = new Gson();

    public ThreadPoolConfig fetchConfig(String threadPoolId){
        String urlString = serverAddr + "/config/" + threadPoolId;
        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            if (conn.getResponseCode() != 200) {
                System.err.println("请求失败，响应码: " + conn.getResponseCode());
                return null;
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String output;
            while ((output = br.readLine()) != null) {
                response.append(output);
            }
            conn.disconnect();
            // 解析 JSON
            return gson.fromJson(response.toString(), ThreadPoolConfig.class);
        }catch (Exception e){
            System.err.println("拉取配置异常: " + e.getMessage());
            return null;
        }
    }
}
