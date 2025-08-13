package com.jiangjiang.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

/**
 * 订单服务启动类
 * 
 * 功能说明：
 * 1. 订单的创建、查询、管理等核心业务逻辑
 * 2. 与库存服务进行交互，确保库存充足
 * 3. 集成分布式事务，保证数据一致性
 * 4. 提供熔断降级功能，提高系统稳定性
 * 
 * 技术栈：
 * - Spring Boot 3.2.5
 * - Spring Cloud OpenFeign (服务调用)
 * - Nacos Discovery (服务发现)
 * - Nacos Config (配置中心)
 * - MyBatis (数据访问)
 * - Seata (分布式事务)
 * - Sentinel (熔断降级)
 * - Druid (连接池)
 *
 */
@SpringBootApplication
@EnableDiscoveryClient  // 启用服务发现客户端，自动注册到Nacos
@EnableFeignClients     // 启用Feign客户端，支持声明式服务调用
public class OrderApplication {

    /**
     * 应用程序入口方法
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 启动Spring Boot应用程序
        SpringApplication.run(OrderApplication.class,args);
    }

    /**
     * 配置RestTemplate Bean
     * 
     * 功能：
     * 1. 提供HTTP客户端功能，用于服务间调用
     * 2. 集成负载均衡功能，自动选择可用的服务实例
     * 3. 支持服务名的解析和负载均衡
     * 
     * @return 配置了负载均衡的RestTemplate实例
     */
    @Bean
    @LoadBalanced  // 启用负载均衡功能
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
