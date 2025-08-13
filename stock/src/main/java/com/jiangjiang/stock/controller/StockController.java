package com.jiangjiang.stock.controller;

import com.jiangjiang.stock.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 库存控制器
 * 
 * 功能说明：
 * 1. 提供库存相关的REST API接口
 * 2. 处理库存查询、扣减等业务请求
 * 3. 与订单服务配合，确保库存数据一致性
 * 4. 支持分布式事务处理
 * 
 * 主要接口：
 * - /stock/reduct: 扣减库存
 * 
 * 业务流程：
 * 1. 接收库存扣减请求
 * 2. 调用库存服务进行业务处理
 * 3. 返回处理结果
 *
 */
@RestController
@RequestMapping("/stock")
public class StockController {
    
    /**
     * 库存服务业务逻辑层
     * 负责库存的核心业务处理
     */
    @Autowired
    StockService stockService;

    /**
     * 扣减库存接口
     * 
     * 功能：
     * 1. 根据商品ID扣减对应商品的库存
     * 2. 确保库存充足的情况下进行扣减
     * 3. 支持分布式事务，保证数据一致性
     * 
     * 业务场景：
     * - 用户下单时调用此接口扣减库存
     * - 确保不会出现超卖情况
     * - 与订单服务配合完成完整的下单流程
     * 
     * @param productId 商品ID，用于标识要扣减库存的商品
     * @return 扣减结果
     * @throws InterruptedException 线程中断异常
     */
    @RequestMapping("/reduct")
    public String reduct(@RequestParam(value="productId") Integer productId ) throws InterruptedException {
        // 调用库存服务进行库存扣减
        stockService.reduct(productId);
        
        // 输出日志，便于调试和监控
        System.out.println("扣减库存");
        
        return "扣减库存";
    }

}
