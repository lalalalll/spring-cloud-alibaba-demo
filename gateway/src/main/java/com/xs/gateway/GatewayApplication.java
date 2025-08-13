package com.xs.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 网关服务启动类
 * 
 * 功能说明：
 * 1. 作为微服务架构的统一入口
 * 2. 负责请求的路由转发
 * 3. 提供负载均衡功能
 * 4. 集成Nacos进行服务发现和配置管理
 * 
 * 技术栈：
 * - Spring Boot 3.2.5
 * - Spring Cloud Gateway
 * - Nacos Discovery (服务发现)
 * - Nacos Config (配置中心)
 * - Spring Cloud LoadBalancer (负载均衡)
 * 
 */
@SpringBootApplication
public class GatewayApplication {

    /**
     * 应用程序入口方法
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 启动Spring Boot应用程序
        // 会自动扫描当前包及其子包下的所有组件
        SpringApplication.run(GatewayApplication.class, args);
    }

}
