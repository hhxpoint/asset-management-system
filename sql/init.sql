-- =============================================
-- 固定资产管理系统 - 数据库脚本
-- 数据库名称: asset_management
-- 字符集: UTF-8
-- 创建时间: 2026-04-27
-- =============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS asset_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE asset_management;

-- =============================================
-- 1. 用户表
-- =============================================
DROP TABLE IF EXISTS `asset_record`;
DROP TABLE IF EXISTS `asset`;
DROP TABLE IF EXISTS `asset_category`;
DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码(MD5加密)',
    `real_name` VARCHAR(50) NOT NULL COMMENT '真实姓名',
    `role` VARCHAR(20) NOT NULL DEFAULT 'user' COMMENT '角色: admin-管理员, user-普通用户',
    `department` VARCHAR(100) DEFAULT NULL COMMENT '部门',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `status` INT DEFAULT 1 COMMENT '状态: 1-启用, 0-禁用'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- =============================================
-- 2. 资产分类表
-- =============================================
CREATE TABLE `asset_category` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `name` VARCHAR(100) NOT NULL COMMENT '分类名称',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '分类描述',
    `parent_id` INT DEFAULT 0 COMMENT '父分类ID, 0表示顶级分类',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `status` INT DEFAULT 1 COMMENT '状态: 1-启用, 0-禁用'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资产分类表';

-- =============================================
-- 3. 固定资产表
-- =============================================
CREATE TABLE `asset` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `asset_code` VARCHAR(50) NOT NULL UNIQUE COMMENT '资产编号',
    `name` VARCHAR(200) NOT NULL COMMENT '资产名称',
    `category_id` INT NOT NULL COMMENT '分类ID',
    `specification` VARCHAR(500) DEFAULT NULL COMMENT '规格型号',
    `purchase_date` DATE DEFAULT NULL COMMENT '购入日期',
    `purchase_price` DECIMAL(12,2) DEFAULT 0.00 COMMENT '购入价格',
    `current_value` DECIMAL(12,2) DEFAULT 0.00 COMMENT '当前价值',
    `depreciation_rate` DECIMAL(5,2) DEFAULT 0.00 COMMENT '折旧率(%)',
    `location` VARCHAR(200) DEFAULT NULL COMMENT '存放位置',
    `department` VARCHAR(100) DEFAULT NULL COMMENT '使用部门',
    `responsible_person` VARCHAR(50) DEFAULT NULL COMMENT '负责人',
    `supplier` VARCHAR(200) DEFAULT NULL COMMENT '供应商',
    `warranty_date` DATE DEFAULT NULL COMMENT '质保到期日',
    `image_path` VARCHAR(500) DEFAULT NULL COMMENT '资产图片路径',
    `status` INT DEFAULT 1 COMMENT '状态: 1-在用, 2-闲置, 3-维修, 4-报废, 5-借出',
    `remark` TEXT DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_by` INT DEFAULT NULL COMMENT '创建人ID',
    FOREIGN KEY (`category_id`) REFERENCES `asset_category`(`id`),
    FOREIGN KEY (`create_by`) REFERENCES `user`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='固定资产表';

-- =============================================
-- 4. 资产操作记录表
-- =============================================
CREATE TABLE `asset_record` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `asset_id` INT NOT NULL COMMENT '资产ID',
    `operation_type` VARCHAR(50) NOT NULL COMMENT '操作类型: 入库/领用/归还/调拨/维修/报废/盘点',
    `operator_id` INT NOT NULL COMMENT '操作人ID',
    `operate_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
    `from_location` VARCHAR(200) DEFAULT NULL COMMENT '原位置',
    `to_location` VARCHAR(200) DEFAULT NULL COMMENT '目标位置',
    `from_department` VARCHAR(100) DEFAULT NULL COMMENT '原部门',
    `to_department` VARCHAR(100) DEFAULT NULL COMMENT '目标部门',
    `remark` TEXT DEFAULT NULL COMMENT '备注',
    FOREIGN KEY (`asset_id`) REFERENCES `asset`(`id`),
    FOREIGN KEY (`operator_id`) REFERENCES `user`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资产操作记录表';

-- =============================================
-- 初始数据
-- =============================================

-- 初始管理员用户 (密码: admin123, MD5加密)
-- MD5(admin123) = 0192023a7bbd73250516f069df18b500
INSERT INTO `user` (`username`, `password`, `real_name`, `role`, `department`, `phone`, `email`) VALUES
('admin', '0192023a7bbd73250516f069df18b500', '系统管理员', 'admin', '资产管理部', '13800138000', 'admin@company.com'),
('user1', '0192023a7bbd73250516f069df18b500', '张三', 'user', '技术部', '13800138001', 'zhangsan@company.com'),
('user2', '0192023a7bbd73250516f069df18b500', '李四', 'user', '财务部', '13800138002', 'lisi@company.com'),
('user3', '0192023a7bbd73250516f069df18b500', '王五', 'user', '人事部', '13800138003', 'wangwu@company.com');

-- 初始资产分类
INSERT INTO `asset_category` (`name`, `description`, `parent_id`) VALUES
('电子设备', '各类电子设备及IT设备', 0),
('办公家具', '办公桌椅、文件柜等', 0),
('交通工具', '公司车辆及交通工具', 0),
('房屋建筑', '办公楼及附属设施', 0),
('机械设备', '生产用机械设备', 0),
('电脑', '台式电脑及笔记本电脑', 1),
('打印机', '打印机及复印机', 1),
('服务器', '服务器及网络设备', 1),
('办公桌', '各类办公桌', 2),
('办公椅', '各类办公椅', 2),
('文件柜', '铁皮柜及书柜', 2);

-- 初始资产数据
INSERT INTO `asset` (`asset_code`, `name`, `category_id`, `specification`, `purchase_date`, `purchase_price`, `current_value`, `depreciation_rate`, `location`, `department`, `responsible_person`, `supplier`, `warranty_date`, `status`, `create_by`) VALUES
('ZC-2026-0001', '联想ThinkPad T14笔记本', 6, 'i7-1260P/16GB/512GB SSD', '2026-01-15', 6999.00, 5949.15, 15.00, 'A栋301室', '技术部', '张三', '联想官方旗舰店', '2029-01-15', 1, 1),
('ZC-2026-0002', '戴尔OptiPlex台式机', 6, 'i5-12400/16GB/512GB SSD', '2026-02-20', 4599.00, 4139.10, 10.00, 'A栋302室', '财务部', '李四', '戴尔官方商城', '2029-02-20', 1, 1),
('ZC-2026-0003', '惠普LaserJet Pro打印机', 7, 'M404dn 黑白激光打印机', '2026-01-10', 2399.00, 2159.10, 10.00, 'A栋301室', '技术部', '张三', '惠普官方旗舰店', '2028-01-10', 1, 1),
('ZC-2026-0004', '华为MateBook 14笔记本', 6, 'i5-1240P/16GB/512GB', '2026-03-01', 5499.00, 5224.05, 5.00, 'B栋201室', '人事部', '王五', '华为官方商城', '2029-03-01', 1, 1),
('ZC-2026-0005', '震旦AD289s复印机', 7, 'A3幅面多功能复印机', '2025-06-15', 15800.00, 12640.00, 10.00, 'A栋大厅', '行政部', '赵六', '震旦办公设备', '2028-06-15', 1, 1),
('ZC-2026-0006', '海沃氏办公桌', 9, '1.4米直型办公桌', '2025-09-01', 1200.00, 1020.00, 15.00, 'A栋301室', '技术部', '张三', '海沃氏家具', NULL, 1, 1),
('ZC-2026-0007', '西昊M57人体工学椅', 10, '网面可躺办公椅', '2025-09-01', 899.00, 764.15, 15.00, 'A栋301室', '技术部', '张三', '西昊旗舰店', NULL, 1, 1),
('ZC-2026-0008', 'Dell PowerEdge T150服务器', 8, 'Xeon E-2314/16GB/2TB', '2026-01-20', 12999.00, 11699.10, 10.00, '机房A01', '技术部', '张三', '戴尔官方商城', '2031-01-20', 1, 1),
('ZC-2026-0009', '长城铁皮文件柜', 11, '四层带锁铁皮柜', '2025-05-10', 580.00, 435.00, 25.00, 'A栋302室', '财务部', '李四', '京东自营', NULL, 1, 1),
('ZC-2026-0010', '别克GL8商务车', 3, '2025款 ES陆尊 653T', '2025-08-01', 359900.00, 305915.00, 15.00, '公司地下车库', '行政部', '赵六', '别克4S店', '2028-08-01', 1, 1);

-- 初始资产操作记录
INSERT INTO `asset_record` (`asset_id`, `operation_type`, `operator_id`, `operate_time`, `remark`) VALUES
(1, '入库', 1, '2026-01-15 10:00:00', '新购入联想ThinkPad T14笔记本'),
(2, '入库', 1, '2026-02-20 14:30:00', '新购入戴尔OptiPlex台式机'),
(3, '入库', 1, '2026-01-10 09:00:00', '新购入惠普打印机'),
(4, '入库', 1, '2026-03-01 11:00:00', '新购入华为MateBook 14'),
(1, '领用', 2, '2026-01-16 09:30:00', '技术部张三领用'),
(2, '领用', 3, '2026-02-21 10:00:00', '财务部李四领用'),
(5, '入库', 1, '2025-06-15 15:00:00', '新购入震旦复印机'),
(8, '入库', 1, '2026-01-20 16:00:00', '新购入Dell服务器'),
(10, '入库', 1, '2025-08-01 10:00:00', '新购入别克GL8商务车');
