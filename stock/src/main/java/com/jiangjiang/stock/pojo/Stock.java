package com.jiangjiang.stock.pojo;

/**
 * 库存实体类
 * 
 * 功能说明：
 * 1. 定义库存的数据结构
 * 2. 对应数据库中的库存表
 * 3. 用于库存数据的传输和存储
 * 4. 支持库存的增删改查操作
 * 
 * 字段说明：
 * - id: 库存记录唯一标识，主键
 * - productId: 商品ID，关联商品信息
 * - count: 库存数量，表示当前商品的可用库存
 * 
 * 数据库映射：
 * - 对应数据库中的stock_tbl表
 * - 通过MyBatis进行ORM映射
 * - 支持自动生成主键
 * 
 * 业务场景：
 * - 商品库存管理
 * - 下单时库存扣减
 * - 库存查询和统计
 * - 库存预警和补货
 * 
 * 注意事项：
 * - 库存数量不能为负数
 * - 库存扣减需要在分布式事务中进行
 * - 需要防止超卖情况
 */
public class Stock {
    
    /**
     * 库存记录ID，主键，自动生成
     */
    private Integer id;

    /**
     * 商品ID，关联商品信息
     * 用于标识库存对应的具体商品
     */
    private Integer productId;

    /**
     * 库存数量
     * 表示当前商品的可用库存数量
     * 不能为负数
     */
    private Integer count;

    /**
     * 获取库存记录ID
     * @return 库存记录ID
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置库存记录ID
     * @param id 库存记录ID
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取商品ID
     * @return 商品ID
     */
    public Integer getProductId() {
        return productId;
    }

    /**
     * 设置商品ID
     * @param productId 商品ID
     */
    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    /**
     * 获取库存数量
     * @return 库存数量
     */
    public Integer getCount() {
        return count;
    }

    /**
     * 设置库存数量
     * @param count 库存数量
     */
    public void setCount(Integer count) {
        this.count = count;
    }
}