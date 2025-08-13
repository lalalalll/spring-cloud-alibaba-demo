package com.jiangjiang.order.pojo;

/**
 * 订单实体类
 * 
 * 功能说明：
 * 1. 定义订单的数据结构
 * 2. 对应数据库中的订单表
 * 3. 用于订单数据的传输和存储
 * 4. 支持订单的增删改查操作
 * 
 * 字段说明：
 * - id: 订单唯一标识，主键
 * - productId: 商品ID，关联商品信息
 * - totalAmount: 订单总金额，单位：分
 * - status: 订单状态，0-待处理，1-已处理，2-已取消等
 * 
 * 数据库映射：
 * - 对应数据库中的order表
 * - 通过MyBatis进行ORM映射
 * - 支持自动生成主键
 * 
 * 业务场景：
 * - 用户下单时创建订单对象
 * - 订单查询时返回订单信息
 * - 订单状态更新时修改状态字段
 */
public class Order {
    
    /**
     * 订单ID，主键，自动生成
     */
    private Integer id;

    /**
     * 商品ID，关联商品信息
     * 用于标识订单中包含的商品
     */
    private Integer productId;

    /**
     * 订单总金额
     * 单位：分，避免浮点数精度问题
     */
    private Integer totalAmount;

    /**
     * 订单状态
     * 0: 待处理
     * 1: 已处理
     * 2: 已取消
     * 其他: 根据业务需要扩展
     */
    private Integer status;

    /**
     * 获取订单ID
     * @return 订单ID
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置订单ID
     * @param id 订单ID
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
     * 获取订单总金额
     * @return 订单总金额（分）
     */
    public Integer getTotalAmount() {
        return totalAmount;
    }

    /**
     * 设置订单总金额
     * @param totalAmount 订单总金额（分）
     */
    public void setTotalAmount(Integer totalAmount) {
        this.totalAmount = totalAmount;
    }

    /**
     * 获取订单状态
     * @return 订单状态
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * 设置订单状态
     * @param status 订单状态
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

    /**
     * 重写toString方法，用于调试和日志输出
     * @return 订单对象的字符串表示
     */
    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", productId=" + productId +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                '}';
    }
}