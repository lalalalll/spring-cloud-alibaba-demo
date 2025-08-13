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

package com.alibaba.cloud.integration.consumer.message;

/**
 * 点赞消息实体类（消费者端）
 * 
 * 功能说明：
 * 1. 定义点赞消息的数据结构
 * 2. 用于接收消息队列中的点赞信息
 * 3. 支持异步处理点赞业务逻辑
 * 4. 提高系统响应速度和并发处理能力
 * 
 * 消息流程：
 * 1. 用户点击点赞按钮
 * 2. 前端发送点赞请求到消息生产者
 * 3. 消息生产者创建PraiseMessage对象
 * 4. 将消息发送到RocketMQ队列
 * 5. 消息消费者接收并处理点赞逻辑
 * 
 * 技术特点：
 * - 使用Spring Cloud Stream统一消息抽象
 * - 支持多种消息中间件（RocketMQ、Kafka等）
 * - 异步处理，提高系统性能
 * - 解耦业务逻辑，便于扩展
 * 
 * 字段说明：
 * - itemId: 商品ID，标识要点赞的商品
 * 
 * 注意事项：
 * - 与生产者端的PraiseMessage类结构保持一致
 * - 支持JSON序列化和反序列化
 * - 确保消息的完整性和一致性
 * 
 */
public class PraiseMessage {

    /**
     * 商品ID
     * 用于标识要点赞的具体商品
     */
	private Integer itemId;

    /**
     * 获取商品ID
     * @return 商品ID
     */
	public Integer getItemId() {
		return itemId;
	}

    /**
     * 设置商品ID
     * @param itemId 商品ID
     */
	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}

    /**
     * 重写toString方法，用于调试和日志输出
     * @return 点赞消息对象的字符串表示
     */
	@Override
	public String toString() {
		return "PraiseMessage{" + "itemId=" + itemId + '}';
	}

}
