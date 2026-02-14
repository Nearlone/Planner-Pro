-- 创建数据库
CREATE DATABASE IF NOT EXISTS page_planner DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE page_planner;

-- ==========================================
-- 1. 用户表 (Users) - 核心身份体系
-- ==========================================
CREATE TABLE `users` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '登录账号',
  `password_hash` VARCHAR(255) NOT NULL COMMENT '加密后的密码',
  `nickname` VARCHAR(50) NOT NULL COMMENT '显示昵称',
  `role` VARCHAR(20) NOT NULL DEFAULT 'USER' COMMENT '角色: OWNER(博主本人), USER(普通体验用户)',
  `is_public` TINYINT(1) DEFAULT 0 COMMENT '是否允许访客查看(0:私密, 1:公开)',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX `idx_username` (`username`)
) ENGINE=InnoDB COMMENT='用户信息表';

-- ==========================================
-- 2. 长期计划表 (Long Term Plans)
-- ==========================================
CREATE TABLE `long_term_plans` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '计划ID',
  `user_id` BIGINT NOT NULL COMMENT '归属用户ID',
  `title` VARCHAR(100) NOT NULL COMMENT '计划标题',
  `description` VARCHAR(500) COMMENT '计划描述',
  `category` VARCHAR(20) NOT NULL DEFAULT 'other' COMMENT '分类: study, work, life, other',
  `progress` TINYINT NOT NULL DEFAULT 0 COMMENT '当前进度(0-100)',
  `status` VARCHAR(20) NOT NULL DEFAULT 'active' COMMENT '状态: active, completed, archived',
  `due_date` DATE COMMENT '目标截止日期',
  `completed_at` DATE COMMENT '实际完成日期',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB COMMENT='长期计划表';

-- ==========================================
-- 3. 每日任务表 (Daily Tasks)
-- ==========================================
CREATE TABLE `daily_tasks` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '任务ID',
  `user_id` BIGINT NOT NULL COMMENT '归属用户ID',
  `plan_id` BIGINT COMMENT '关联的长期计划ID (可为空)',
  `content` VARCHAR(255) NOT NULL COMMENT '任务内容',
  `priority` VARCHAR(10) NOT NULL DEFAULT 'P2' COMMENT '优先级: P0, P1, P2, P3',
  `is_completed` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否完成(0:未完成, 1:已完成)',
  `record_date` DATE NOT NULL COMMENT '任务所属的日期(用于按天查询)',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX `idx_user_date` (`user_id`, `record_date`),
  INDEX `idx_plan_id` (`plan_id`)
) ENGINE=InnoDB COMMENT='每日任务表';

-- ==========================================
-- 4. 专注时长记录表 (Focus Time Records) - 供热力图读取
-- ==========================================
CREATE TABLE `focus_records` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '记录ID',
  `user_id` BIGINT NOT NULL COMMENT '归属用户ID',
  `duration_minutes` INT NOT NULL COMMENT '专注时长(分钟)',
  `record_date` DATE NOT NULL COMMENT '记录日期',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX `idx_user_date` (`user_id`, `record_date`)
) ENGINE=InnoDB COMMENT='番茄钟专注记录表';

-- ==========================================
-- 5. 每日复盘表 (Daily Reflections)
-- ==========================================
CREATE TABLE `daily_reflections` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '归属用户ID',
  `record_date` DATE NOT NULL COMMENT '复盘日期',
  `goals_text` TEXT COMMENT '今日目标文本',
  `reflection_text` TEXT COMMENT '今日反思文本',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  UNIQUE KEY `uk_user_date` (`user_id`, `record_date`) COMMENT '保证用户每天只有一条复盘记录'
) ENGINE=InnoDB COMMENT='每日目标与复盘表';