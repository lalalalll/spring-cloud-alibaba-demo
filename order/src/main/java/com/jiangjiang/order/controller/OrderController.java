package com.jiangjiang.order.controller;

import com.jiangjiang.order.feignService.StockFeignService;
import com.jiangjiang.order.pojo.Order;
import com.jiangjiang.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

/**
 * 订单控制器
 * 
 * 功能说明：
 * 1. 提供订单相关的REST API接口
 * 2. 处理订单创建、查询等业务请求
 * 3. 集成Sentinel进行熔断降级控制
 * 4. 支持配置热更新
 * 
 * 主要接口：
 * - /order/add: 创建订单
 * - /order/test: 测试接口（用于Sentinel测试）
 *
 * @Author jiangjiang
 * @Slogan 致敬大师，致敬未来的你
 */
@RestController
@RequestMapping("/order")
@RefreshScope  // 支持配置热更新，当Nacos配置中心配置变更时自动刷新
public class OrderController {

    /**
     * RestTemplate实例，用于HTTP服务调用
     * 已配置负载均衡功能
     */
    @Autowired
    RestTemplate restTemplate;
    
    /**
     * 库存服务Feign客户端
     * 用于调用库存服务的相关接口
     */
    @Autowired
    StockFeignService stockFeignService;

    /**
     * 从配置中心获取的作者信息
     * 支持动态配置更新
     */
    @Value("${author}")
    String author;

    /**
     * 订单服务业务逻辑层
     */
    @Autowired
    OrderService orderService;

    /**
     * 创建订单接口
     * 
     * 功能：
     * 1. 创建新的订单记录
     * 2. 调用订单服务进行业务处理
     * 3. 可能涉及库存扣减等操作
     * 
     * @return 订单创建结果
     */
    @RequestMapping("/add")
    public String add(){
        // 创建订单对象
        Order order=new Order();
        order.setProductId(9);        // 设置商品ID
        order.setStatus(0);           // 设置订单状态（0表示待处理）
        order.setTotalAmount(100);    // 设置订单总金额

        // 调用订单服务创建订单
        orderService.create(order);
        return "下单成功";
    }

    /**
     * 测试接口
     * 
     * 功能：
     * 1. 用于测试Sentinel熔断降级功能
     * 2. 模拟耗时操作，便于测试超时熔断
     * 
     * @return 测试结果
     * @throws InterruptedException 线程中断异常
     */
    @RequestMapping("/test")
    public String test() throws InterruptedException {
        // 模拟耗时操作，用于测试Sentinel的超时熔断功能
        Thread.sleep(1000);
        return "下单成功";
    }
}
