package org.example.demo.config.dao;

import com.zaxxer.hikari.HikariDataSource;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 配置datasource到ioc容器里面
 * */
@Configuration//标签表明告诉spring容器需要来到这个类下面检索相关的Bean,在spring初始化的时候就会检索这个类
@MapperScan("org.example.demo..dao")//配置mybatis 扫码路径
public class DataSourceConfiguration {
    @Value("${jdbc.driver}")//读取application.properties里面的配置信息  使用下一行的jdbcDriver变量保存
    private String jdbcDriver;
    @Value("${jdbc.url}")
    private String jdbcUrl;
    @Value("${jdbc.username}")
    private String jdbcUsername;
    @Value("${jdbc.password}")
    private String jdbcPassword;

    /**
     * 生成与spring-dao.xml对应的bean dataSource
     */
    @Bean(name = "dataSource")  //用dataSource作为这个Bean的名字
    public HikariDataSource createDataSource() {  //使用HikariCP连接池
        HikariDataSource dataSource = new HikariDataSource();

        // 驱动
        dataSource.setDriverClassName(jdbcDriver);
        // 数据库连接URL
        dataSource.setJdbcUrl(jdbcUrl);
        // 设置用户名
        dataSource.setUsername(jdbcUsername);
        // 设置用户密码
        dataSource.setPassword(jdbcPassword);

        // 配置HikariCP连接池属性
        // 连接池最大连接数
        dataSource.setMaximumPoolSize(30);
        // 连接池最小空闲连接数
        dataSource.setMinimumIdle(10);
        // 连接超时时间（毫秒）
        dataSource.setConnectionTimeout(10000);
        // 关闭连接后不自动commit
        dataSource.setAutoCommit(false);
        return dataSource;
    }

}

