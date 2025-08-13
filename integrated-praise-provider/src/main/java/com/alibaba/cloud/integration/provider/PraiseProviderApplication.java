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

package com.alibaba.cloud.integration.provider;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 消息生产者服务启动类
 * 
 * 功能说明：
 * 1. 接收点赞请求，生成点赞消息
 * 2. 将点赞消息发送到RocketMQ消息队列
 * 3. 实现异步处理，提高系统响应速度
 * 4. 支持多种消息发送方式（RocketMQ、Sentinel等）
 * 
 * 技术栈：
 * - Spring Boot 3.2.5
 * - Spring Cloud Stream (消息抽象)
 * - RocketMQ (消息队列)
 * - Nacos Discovery (服务发现)
 * - Nacos Config (配置中心)
 * 
 * 业务流程：
 * 1. 接收前端点赞请求
 * 2. 构建点赞消息对象
 * 3. 通过StreamBridge发送到消息队列
 * 4. 返回发送结果
 * 
 * 异步处理优势：
 * - 提高系统响应速度
 * - 解耦业务逻辑
 * - 支持消息重试和容错
 * - 便于系统扩展和维护
 * 
 */
@SpringBootApplication
public class PraiseProviderApplication {

    /**
     * 应用程序入口方法
     * 
     * 功能：
     * 1. 启动Spring Boot应用程序
     * 2. 自动扫描当前包及其子包下的所有组件
     * 3. 注册到Nacos服务发现中心
     * 4. 初始化Spring Cloud Stream配置
     * 5. 建立与RocketMQ的连接
     * 
     * @param args 命令行参数
     */
	public static void main(String[] args) {
		// 启动Spring Boot应用程序
		SpringApplication.run(PraiseProviderApplication.class, args);
	}

}
