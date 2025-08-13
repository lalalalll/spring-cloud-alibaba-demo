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

package com.alibaba.cloud.integration.provider.controller;

import com.alibaba.cloud.integration.provider.message.PraiseMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 点赞消息生产者控制器
 * 
 * 功能说明：
 * 1. 接收点赞请求，生成点赞消息
 * 2. 将点赞消息发送到RocketMQ消息队列
 * 3. 实现异步处理，提高系统响应速度
 * 4. 支持多种消息发送方式（RocketMQ、Sentinel等）
 * 
 * 业务流程：
 * 1. 接收前端点赞请求
 * 2. 构建点赞消息对象
 * 3. 通过StreamBridge发送到消息队列
 * 4. 返回发送结果
 * 
 * 技术特点：
 * - 使用Spring Cloud Stream统一消息抽象
 * - 支持多种消息中间件（RocketMQ、Kafka等）
 * - 异步处理提高系统性能
 * 
 */
@RestController
@RequestMapping("/praise")
public class PraiseController {
	
	/**
	 * 消息绑定名称
	 * 对应RocketMQ中的Topic名称
	 */
	private static final String BINDING_NAME = "praise-output";
	
	/**
	 * Spring Cloud Stream桥接器
	 * 用于发送消息到消息中间件
	 */
	@Autowired
	private StreamBridge streamBridge;

	/**
	 * 点赞接口
	 * 
	 * 功能：
	 * 1. 接收点赞请求，包含商品ID
	 * 2. 构建点赞消息对象
	 * 3. 发送消息到RocketMQ队列
	 * 4. 返回发送结果
	 * 
	 * 接口路径：
	 * - /praise/rocketmq: 发送到RocketMQ
	 * - /praise/sentinel: 发送到Sentinel（用于测试）
	 * 
	 * 异步处理优势：
	 * - 提高系统响应速度
	 * - 解耦业务逻辑
	 * - 支持消息重试和容错
	 * 
	 * @param itemId 商品ID，标识要点赞的商品
	 * @return 消息发送结果，true表示发送成功，false表示发送失败
	 */
	@GetMapping({ "/rocketmq", "/sentinel" })
	public boolean praise(@RequestParam Integer itemId) {
		// 创建点赞消息对象
		PraiseMessage message = new PraiseMessage();
		message.setItemId(itemId);
		
		// 构建Spring消息对象
		Message<PraiseMessage> praiseMessage = MessageBuilder.withPayload(message)
				.build();
		
		// 发送消息到指定的绑定名称（对应RocketMQ Topic）
		return streamBridge.send(BINDING_NAME, praiseMessage);
	}

}
