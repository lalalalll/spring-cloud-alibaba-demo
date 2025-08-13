/*
 Navicat Premium Data Transfer

 Source Server         : mysql5.5
 Source Server Type    : MySQL
 Source Server Version : 50554
 Source Host           : localhost:3306
 Source Schema         : seata_order

 Target Server Type    : MySQL
 Target Server Version : 50554
 File Encoding         : 65001

 Date: 18/06/2021 20:39:39
*/

-- 设置字符集为utf8mb4，支持完整的UTF-8字符集
SET NAMES utf8mb4;
-- 关闭外键检查，避免创建表时的外键约束问题
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- 订单表结构定义
-- 用于存储订单的基本信息
-- ----------------------------
DROP TABLE IF EXISTS `order_tbl`;
CREATE TABLE `order_tbl`  (
  -- 订单ID，主键，自动递增
  `id` int(11) NOT NULL AUTO_INCREMENT,
  -- 商品ID，关联商品信息，默认值为0
  `product_id` int(11) NULL DEFAULT 0 COMMENT '商品id',
  -- 订单总金额，单位：分，避免浮点数精度问题，默认值为0
  `total_amount` int(11) NULL DEFAULT 0 COMMENT '总金额',
  -- 订单状态，0->待付款；1->待发货，可根据业务需要扩展
  `status` int(255) NULL DEFAULT NULL COMMENT '0->待付款；1->待发货',
  -- 主键约束
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Compact;

-- 重新开启外键检查
SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- Seata分布式事务回滚日志表
-- 只有seata的db模式才需要加入这个表
-- 用于存储分布式事务的回滚信息，确保事务一致性
-- ----------------------------
CREATE TABLE `undo_log` (
  -- 回滚日志ID，主键，自动递增
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  -- 分支事务ID，Seata内部使用
  `branch_id` bigint(20) NOT NULL,
  -- 全局事务ID，用于标识分布式事务
  `xid` varchar(100) NOT NULL,
  -- 事务上下文信息
  `context` varchar(128) NOT NULL,
  -- 回滚信息，存储事务回滚所需的数据
  `rollback_info` longblob NOT NULL,
  -- 日志状态，标识日志的处理状态
  `log_status` int(11) NOT NULL,
  -- 日志创建时间
  `log_created` datetime NOT NULL,
  -- 日志修改时间
  `log_modified` datetime NOT NULL,
  -- 主键约束
  PRIMARY KEY (`id`),
  -- 唯一索引，确保同一事务的同一分支只有一条回滚日志
  UNIQUE KEY `ux_undo_log` (`xid`,`branch_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;