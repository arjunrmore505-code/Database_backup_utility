package com.arjun.dbbackup.config;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class PostgresConfig {

    @Bean(name = "pgDataSource")
    public DataSource pgDataSource() {
        return DataSourceBuilder.create()
                .url("jdbc:postgresql://localhost:5432/studentdb_pg")
                .username("postgres")
                .password("1234")
                .driverClassName("org.postgresql.Driver")
                .build();
    }
}