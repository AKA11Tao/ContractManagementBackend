-- ========================================
-- 合同管理数据库初始化脚本
-- 数据库已由 application.yml 中 spring.jpa.hibernate.ddl-auto=update 自动建表
-- 此脚本用于手动建表或初始化数据
-- ========================================

CREATE DATABASE IF NOT EXISTS contract_db
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE contract_db;

-- 合同表 (如 JPA 已自动生成则跳过此 DDL)
CREATE TABLE IF NOT EXISTS contract (
    id          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    contract_no VARCHAR(50)  NOT NULL                COMMENT '合同编号',
    company     VARCHAR(200) NOT NULL                COMMENT '甲方公司',
    status      VARCHAR(20)  NOT NULL                COMMENT '合同状态: 未验收/验收中/已验收未回款/已验收已回款',
    manager     VARCHAR(50)  NOT NULL                COMMENT '合同负责人',
    sign_date   DATE         NOT NULL                COMMENT '合同签订时间',
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='合同表';

-- 初始测试数据
INSERT INTO contract (contract_no, company, status, manager, sign_date) VALUES
('HT202601001', '某某科技有限公司',     '已验收已回款', '张三', '2026-01-15'),
('HT202602002', '北京创新股份有限公司', '验收中',       '李四', '2026-02-20'),
('HT202603003', '上海数据服务有限公司', '未验收',       '王五', '2026-03-10'),
('HT202604004', '广州智能系统有限公司', '已验收未回款', '赵六', '2026-04-05');
