package com.jiangjiang.stock.service.impl;

import com.jiangjiang.stock.mapper.StockMapper;
import com.jiangjiang.stock.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 库存服务实现类
 * 
 * 功能说明：
 * 1. 实现库存相关的核心业务逻辑
 * 2. 提供库存扣减等关键功能
 * 3. 集成分布式事务处理
 * 4. 与订单服务配合完成业务逻辑
 * 
 * 核心业务流程：
 * 1. 接收库存扣减请求
 * 2. 调用数据访问层执行库存扣减
 * 3. 记录操作日志
 * 4. 返回操作结果
 * 
 * 技术特点：
 * - 使用Seata进行分布式事务管理
 * - 集成MyBatis进行数据访问
 * - 支持事务回滚和补偿
 * - 确保数据一致性
 * 
 * 业务场景：
 * - 用户下单时库存扣减
 * - 库存数据管理
 * - 分布式事务处理
 *
 */
@Service
public class StockServiceImpl implements StockService {

    /**
     * 库存数据访问层
     * 负责库存数据的数据库操作
     */
    @Autowired
    StockMapper stockMapper;

    /**
     * 扣减库存
     * 
     * 功能：
     * 1. 根据商品ID扣减对应商品的库存
     * 2. 记录操作日志
     * 3. 调用数据访问层执行库存扣减
     * 
     * 业务流程：
     * 1. 输出操作日志，便于调试和监控
     * 2. 调用Mapper执行库存扣减SQL
     * 3. 如果扣减失败会抛出异常，触发事务回滚
     * 
     * 分布式事务：
     * - 此方法会被包含在Seata分布式事务中
     * - 如果库存扣减失败，整个订单创建事务会回滚
     * - 确保订单和库存数据的一致性
     * 
     * 注意事项：
     * - 库存扣减操作是原子性的
     * - 需要确保库存充足，避免出现负数
     * - 建议在应用层增加库存检查逻辑
     * 
     * @param productId 商品ID，用于标识要扣减库存的商品
     */
    @Override
    public void reduct(Integer productId) {
        // 输出操作日志，便于调试和监控
        System.out.println("更新商品:"+productId);
        
        // 调用Mapper执行库存扣减操作
        // 如果扣减失败会抛出异常，触发事务回滚
        stockMapper.reduct(productId);
    }
}
