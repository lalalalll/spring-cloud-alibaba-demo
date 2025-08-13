package com.jiangjiang.order.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis配置类
 * 
 * 功能说明：
 * 1. 配置MyBatis与Spring Boot的集成
 * 2. 扫描Mapper接口，自动注册为Spring Bean
 * 3. 简化MyBatis的使用，无需手动配置SqlSessionFactory
 * 
 * 技术特点：
 * - 使用@MapperScan注解自动扫描Mapper接口
 * - 自动配置SqlSessionFactory和SqlSessionTemplate
 * - 支持MyBatis的注解和XML配置方式
 * - 与Spring Boot的自动配置完美集成
 * 
 * 配置说明：
 * - @MapperScan("com.jiangjiang.order.mapper"): 扫描指定包下的所有Mapper接口
 * - 自动注册为Spring Bean，可以在其他组件中直接注入使用
 * - 支持事务管理和连接池配置
 * 
 * 使用场景：
 * - 订单数据的增删改查操作
 * - 与数据库的交互
 * - 支持分布式事务
 *
 */
@Configuration
@MapperScan("com.jiangjiang.order.mapper")   // 扫描Mapper接口，整合MyBatis
public class MyBatisConfig {

}
