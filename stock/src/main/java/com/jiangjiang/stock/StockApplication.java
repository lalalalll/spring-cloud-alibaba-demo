package com.jiangjiang.stock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 库存服务启动类
 * 
 * 功能说明：
 * 1. 库存的查询、扣减、管理等核心业务逻辑
 * 2. 与订单服务配合，确保库存数据一致性
 * 3. 集成分布式事务，保证数据完整性
 * 4. 提供库存相关的REST API接口
 * 
 * 技术栈：
 * - Spring Boot 3.2.5
 * - Nacos Discovery (服务发现)
 * - Nacos Config (配置中心)
 * - MyBatis (数据访问)
 * - Seata (分布式事务)
 * - Druid (连接池)
 * 
 * 业务流程：
 * 1. 接收库存查询请求
 * 2. 接收库存扣减请求
 * 3. 与订单服务配合完成分布式事务
 * 4. 确保库存数据的准确性
 *
 */
@SpringBootApplication
@EnableDiscoveryClient  // 启用服务发现客户端，自动注册到Nacos
public class StockApplication {

    /**
     * 应用程序入口方法
     * 
     * 功能：
     * 1. 启动Spring Boot应用程序
     * 2. 自动扫描当前包及其子包下的所有组件
     * 3. 注册到Nacos服务发现中心
     * 4. 加载配置文件和应用配置
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 启动Spring Boot应用程序
        SpringApplication.run(StockApplication.class,args);
    }

}
