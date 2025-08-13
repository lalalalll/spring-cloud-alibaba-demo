package com.jiangjiang.order.feignService;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 库存服务Feign客户端接口
 * 
 * 功能说明：
 * 1. 定义与库存服务交互的接口方法
 * 2. 使用Feign进行声明式HTTP客户端调用
 * 3. 简化微服务间的通信
 * 4. 支持负载均衡和服务发现
 * 
 * 技术特点：
 * - 使用@FeignClient注解声明Feign客户端
 * - 自动集成Ribbon负载均衡
 * - 支持服务发现和动态路由
 * - 简化HTTP调用，无需手动构建请求
 * 
 * 配置说明：
 * - name="stock-server": 指定要调用的服务名称
 * - path="/stock": 指定服务的基础路径
 * 
 * 使用场景：
 * - 订单服务需要调用库存服务进行库存扣减
 * - 确保订单创建和库存扣减的原子性
 * - 支持分布式事务处理
 */
@FeignClient(name="stock-server",path ="/stock")
public interface StockFeignService {

    /**
     * 扣减库存接口
     * 
     * 功能：
     * 1. 调用库存服务的扣减库存接口
     * 2. 根据商品ID扣减对应商品的库存
     * 3. 返回扣减结果
     * 
     * 业务流程：
     * 1. 订单服务调用此接口
     * 2. Feign自动发现库存服务实例
     * 3. 发送HTTP请求到库存服务
     * 4. 返回库存扣减结果
     * 
     * 分布式事务：
     * - 此调用会被包含在Seata分布式事务中
     * - 如果库存扣减失败，整个订单创建事务会回滚
     * - 确保订单和库存数据的一致性
     * 
     * @param productId 商品ID，标识要扣减库存的商品
     * @return 扣减结果字符串
     */
    // 声明需要调用的rest接口对应的方法
    @RequestMapping("/reduct")
    public String reduct(@RequestParam(value="productId") Integer productId);
}