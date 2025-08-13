# Spring Cloud Alibaba 整合示例

## 项目概述
这是一个完整的Spring Cloud Alibaba微服务架构示例项目，展示了现代微服务开发的最佳实践。

## 项目架构
本项目采用微服务架构，包含以下核心组件：

### 服务模块
- **gateway**: 网关服务，统一入口，负责路由转发和负载均衡
- **order**: 订单服务，处理订单相关业务逻辑
- **stock**: 库存服务，管理商品库存信息
- **integrated-praise-provider**: 消息生产者，处理点赞等异步业务
- **integrated-praise-consumer**: 消息消费者，消费消息队列中的业务消息

### 技术栈
- **Spring Boot 3.2.5**: 基础框架
- **Spring Cloud 2023.0.3**: 微服务框架
- **Spring Cloud Alibaba 2023.0.1.0**: 阿里巴巴微服务组件
- **Nacos**: 服务发现和配置中心
- **Gateway**: 网关服务
- **OpenFeign**: 服务间调用
- **LoadBalancer**: 负载均衡
- **MyBatis**: 数据访问层
- **Druid**: 数据库连接池
- **Seata**: 分布式事务
- **Sentinel**: 熔断降级
- **RocketMQ**: 消息队列


## main分支完整整合
main分支整合了所有核心功能：
- Nacos服务发现+Nacos配置中心+LoadBalancer+GateWay+OpenFeign
- Mybatis+druid+seata+sentinel+rocketmq

## 环境要求
- **JDK版本**: 最低支持 JDK 17
- **Spring Boot版本**: 3.2.x
- **Spring Cloud版本**: 2023.x

## 快速开始

### 1. 环境准备
确保已安装并启动以下服务：
- Nacos Server (127.0.0.1:8848)
- RocketMQ (127.0.0.1:9876)
- Seata Server (127.0.0.1:8091)
- Sentinel Dashboard (127.0.0.1:8888)
- MySQL数据库

### 2. 启动顺序
1. 启动Nacos服务发现和配置中心
2. 启动RocketMQ消息队列
3. 启动Seata分布式事务协调器
4. 启动Sentinel控制台
5. 启动各个微服务（顺序不限）

### 3. 服务端口
- Gateway: 8088
- Order Service: 8010
- Stock Service: 8011
- Praise Provider: 8015
- Praise Consumer: 8014

## 核心功能演示

### 1. 订单创建流程
```
POST /order/add
```
- 创建订单记录
- 调用库存服务扣减库存
- 使用Seata确保分布式事务一致性

### 2. 消息队列演示
```
GET /praise/rocketmq?itemId=123
```
- 发送点赞消息到RocketMQ
- 消费者异步处理点赞逻辑

### 3. 熔断降级测试
```
GET /order/test
```
- 模拟耗时操作
- 测试Sentinel熔断降级功能

## 项目特色
1. **完整的微服务架构**: 涵盖服务发现、配置管理、网关、服务调用等核心功能
2. **分布式事务**: 使用Seata确保跨服务数据一致性
3. **熔断降级**: 集成Sentinel提高系统稳定性
4. **异步处理**: 使用RocketMQ实现业务解耦
5. **详细注释**: 每个文件都包含详细的中文注释，便于学习和理解

## 学习价值
- 微服务架构设计模式
- Spring Cloud Alibaba组件使用
- 分布式系统设计原则
- 高可用系统构建方法
- 异步处理最佳实践


---


