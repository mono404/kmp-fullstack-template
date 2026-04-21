package com.example.app.backend.config

import org.jetbrains.exposed.v1.jdbc.Database
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import javax.sql.DataSource

@Configuration
class DatabaseConfig {

    @Bean
    @ConditionalOnBean(DataSource::class)
    fun exposedDatabase(dataSource: DataSource): Database = Database.connect(dataSource)
}
