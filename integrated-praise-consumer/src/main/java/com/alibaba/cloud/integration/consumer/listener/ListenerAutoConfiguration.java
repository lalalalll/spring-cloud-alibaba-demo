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

package com.alibaba.cloud.integration.consumer.listener;

import java.util.function.Consumer;

import com.alibaba.cloud.integration.consumer.message.PraiseMessage;
import com.alibaba.cloud.integration.consumer.service.PraiseService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;

/**
 * 消息消费者监听器自动配置类
 * 
 * 功能说明：
 * 1. 配置消息消费者监听器
 * 2. 定义消息处理逻辑
 * 3. 集成Spring Cloud Stream消息处理机制
 * 4. 实现异步消息消费
 * 
 * 工作原理：
 * 1. Spring Cloud Stream自动扫描Consumer类型的Bean
 * 2. 根据配置的绑定名称订阅对应的消息队列
 * 3. 接收到消息后自动调用Consumer的accept方法
 * 4. 在accept方法中执行业务逻辑
 * 
 * 技术特点：
 * - 使用函数式编程模型
 * - 支持多种消息中间件
 * - 自动配置和绑定
 * - 异步非阻塞处理
 */
@Configuration
public class ListenerAutoConfiguration {
	
	/**
	 * 配置消息消费者
	 * 
	 * 功能：
	 * 1. 定义消息消费逻辑
	 * 2. 接收RocketMQ中的点赞消息
	 * 3. 调用业务服务处理点赞逻辑
	 * 4. 实现异步消息处理
	 * 
	 * 消息处理流程：
	 * 1. 从消息队列接收PraiseMessage消息
	 * 2. 提取消息中的商品ID
	 * 3. 调用PraiseService处理点赞业务逻辑
	 * 4. 完成异步处理
	 * 
	 * 配置说明：
	 * - 方法名consumer对应Spring Cloud Stream的默认绑定名称
	 * - 参数类型Message<PraiseMessage>表示接收的消息类型
	 * - 返回类型Consumer<Message<PraiseMessage>>表示消息消费者
	 * 
	 * @param praiseService 点赞业务服务，用于处理具体的点赞逻辑
	 * @return 消息消费者函数，用于处理接收到的消息
	 */
	@Bean
	public Consumer<Message<PraiseMessage>> consumer(PraiseService praiseService) {
		// 返回一个Consumer函数，用于处理接收到的消息
		return msg -> {
			// 从消息中提取商品ID
			Integer itemId = msg.getPayload().getItemId();
			
			// 调用业务服务处理点赞逻辑
			praiseService.praiseItem(itemId);
		};
	}
}
