package com.jiangjiang.order.service.impl;

import com.jiangjiang.order.feignService.StockFeignService;
import com.jiangjiang.order.mapper.OrderMapper;
import com.jiangjiang.order.pojo.Order;
import com.jiangjiang.order.service.OrderService;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 订单服务实现类
 * 
 * 功能说明：
 * 1. 实现订单相关的核心业务逻辑
 * 2. 集成分布式事务处理
 * 3. 与库存服务进行交互
 * 4. 提供订单的增删改查功能
 * 
 * 核心业务流程：
 * 1. 创建订单：保存订单信息并扣减库存
 * 2. 查询订单：支持单条和批量查询
 * 3. 分布式事务：确保订单和库存数据一致性
 * 
 * 技术特点：
 * - 使用Seata进行分布式事务管理
 * - 集成Feign进行服务间调用
 * - 支持熔断降级和超时处理
 *
 */
@Service
public class OrderServiceImpl implements OrderService {

    /**
     * 订单数据访问层
     * 负责订单数据的数据库操作
     */
    @Autowired
    OrderMapper orderMapper;

    /**
     * 库存服务Feign客户端
     * 用于调用库存服务的相关接口
     */
    @Autowired
    StockFeignService stockService;

    /**
     * 创建订单
     * 
     * 功能：
     * 1. 保存订单信息到数据库
     * 2. 调用库存服务扣减库存
     * 3. 使用分布式事务确保数据一致性
     * 4. 模拟业务处理时间
     * 
     * 分布式事务说明：
     * - @GlobalTransactional注解确保订单创建和库存扣减的原子性
     * - 如果任何一步失败，整个事务都会回滚
     * - 确保不会出现订单创建成功但库存未扣减的情况
     * 
     * 业务流程：
     * 1. 插入订单记录到数据库
     * 2. 调用库存服务扣减商品ID为2的库存
     * 3. 模拟5秒的业务处理时间
     * 4. 返回创建的订单对象
     * 
     * 注意：
     * - 包含模拟的耗时操作，用于测试分布式事务
     * - 注释掉的异常代码可用于测试事务回滚
     * 
     * @param order 要创建的订单对象
     * @return 创建成功的订单对象
     */
    @Override
    @GlobalTransactional  // Seata分布式事务注解，确保订单创建和库存扣减的原子性
    public Order create(Order order) {
        // 第一步：插入订单记录到数据库
        // 如果插入失败，会抛出异常，事务回滚
        orderMapper.insert(order);

        // 第二步：调用库存服务扣减库存
        // 调用库存服务的reduct方法，扣减商品ID为2的库存
        // 如果库存不足或服务调用失败，会抛出异常，事务回滚
        stockService.reduct(2);

        // 第三步：模拟业务处理时间
        // 这里模拟了5秒的处理时间，用于测试分布式事务的超时处理
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        
        // 第四步：模拟异常（已注释）
        // 取消注释下面的代码可以测试事务回滚功能
        // int a=1/0;

        // 返回创建的订单对象
        return order;
    }

    /**
     * 获取所有订单列表
     * 
     * 功能：
     * 1. 查询数据库中的所有订单记录
     * 2. 模拟2秒的查询时间
     * 3. 用于测试Sentinel的超时熔断功能
     * 
     * 注意：
     * - 该方法包含模拟的耗时操作
     * - 可用于测试Sentinel的超时熔断和降级功能
     * 
     * @return 所有订单的列表
     * @throws InterruptedException 线程中断异常
     */
    @Override
    public List<Order> all() throws InterruptedException {
        // 模拟查询耗时，用于测试熔断降级
        TimeUnit.SECONDS.sleep(2);
        
        // 查询所有订单记录
        return orderMapper.selectAll();
    }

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
    @Override
    public Order get(Integer id) {
        // 根据主键查询订单信息
        return orderMapper.selectByPrimaryKey(id);
    }
}
