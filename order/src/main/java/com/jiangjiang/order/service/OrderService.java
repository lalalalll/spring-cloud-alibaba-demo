package com.jiangjiang.order.service;

import com.jiangjiang.order.pojo.Order;

import java.util.List;

/**
 * 订单服务接口
 * 
 * 功能说明：
 * 1. 定义订单相关的核心业务操作
 * 2. 提供订单的创建、查询等基本功能
 * 3. 支持分布式事务处理
 * 4. 与库存服务进行交互
 * 
 * 主要业务场景：
 * - 用户下单：创建订单并扣减库存
 * - 订单查询：根据ID查询订单详情
 * - 订单列表：获取所有订单信息
 * 
 * 技术特点：
 * - 集成Seata分布式事务
 * - 支持Feign服务调用
 * - 异步处理支持
 *
 */
public interface OrderService {

    /**
     * 创建订单
     * 
     * 功能：
     * 1. 创建新的订单记录
     * 2. 调用库存服务扣减库存
     * 3. 使用分布式事务确保数据一致性
     * 4. 处理订单创建过程中的异常情况
     * 
     * 业务流程：
     * 1. 验证订单信息
     * 2. 保存订单到数据库
     * 3. 调用库存服务扣减库存
     * 4. 返回创建的订单信息
     * 
     * @param order 订单对象，包含商品ID、数量、金额等信息
     * @return 创建成功的订单对象，包含订单ID等信息
     */
     Order create(Order order);

    /**
     * 获取所有订单列表
     * 
     * 功能：
     * 1. 查询数据库中的所有订单记录
     * 2. 支持分页查询（可通过参数扩展）
     * 3. 模拟耗时操作，用于测试熔断降级
     * 
     * 注意：
     * - 该方法包含模拟的耗时操作
     * - 可用于测试Sentinel的超时熔断功能
     * 
     * @return 订单列表
     * @throws InterruptedException 线程中断异常
     */
    List<Order> all() throws InterruptedException;

    /**
     * 根据ID查询订单详情
     * 
     * 功能：
     * 1. 根据订单ID查询具体的订单信息
     * 2. 返回订单的完整详情
     * 
     * @param id 订单ID
     * @return 订单对象，如果不存在则返回null
     */
    Order get(Integer id);
}
