/*
 * Copyright 2013-2023 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.alibaba.cloud.integration.consumer;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 消息消费者服务启动类
 * 
 * 功能说明：
 * 1. 消费RocketMQ消息队列中的点赞消息
 * 2. 处理点赞等异步业务场景的后端逻辑
 * 3. 实现异步消息处理，提高系统性能
 * 4. 支持消息重试和容错处理
 * 
 * 技术栈：
 * - Spring Boot 3.2.5
 * - Spring Cloud Stream (消息抽象)
 * - RocketMQ (消息队列)
 * - Nacos Discovery (服务发现)
 * - Nacos Config (配置中心)
 * 
 * 业务流程：
 * 1. 监听RocketMQ中的点赞消息
 * 2. 接收并解析消息内容
 * 3. 调用业务服务处理点赞逻辑
 * 4. 完成异步处理
 * 
 * 异步处理优势：
 * - 提高系统响应速度
 * - 解耦业务逻辑
 * - 支持消息重试和容错
 * - 便于系统扩展和维护
 * - 支持负载均衡和消息去重
 * 
 */
@SpringBootApplication
public class PraiseConsumerApplication {

    /**
     * 应用程序入口方法
     * 
     * 功能：
     * 1. 启动Spring Boot应用程序
     * 2. 自动扫描当前包及其子包下的所有组件
     * 3. 注册到Nacos服务发现中心
     * 4. 初始化Spring Cloud Stream配置
     * 5. 建立与RocketMQ的连接
     * 6. 启动消息消费者监听器
     * 
     * @param args 命令行参数
     */
	public static void main(String[] args) {
		// 启动Spring Boot应用程序
		SpringApplication.run(PraiseConsumerApplication.class, args);
	}

}
