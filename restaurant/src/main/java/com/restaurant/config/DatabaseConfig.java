package com.restaurant.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
public class DatabaseConfig {
    // 使用 application.properties 中的 datasource 配置即可。
    // 如果需要自定义 DataSource / EntityManagerFactory，可在这里添加。
}
