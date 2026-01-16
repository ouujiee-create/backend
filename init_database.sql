-- 创建数据库
CREATE DATABASE IF NOT EXISTS dormitory;

-- 使用创建的数据库
USE dormitory;

-- 1. 创建系统管理员表
CREATE TABLE IF NOT EXISTS admin (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '管理员唯一标识',
    userAccount VARCHAR(256) NOT NULL UNIQUE COMMENT '登录账号',
    userPassword VARCHAR(512) NULL COMMENT '密码（加密存储）',
    initialPassword VARCHAR(512) NOT NULL DEFAULT '123456' COMMENT '初始密码',
    userRole VARCHAR(256) NOT NULL DEFAULT 'admin' COMMENT '权限标识',
    name VARCHAR(20) NOT NULL COMMENT '管理员姓名',
    sex INT NOT NULL COMMENT '性别(0=女,1=男)',
    createTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updateTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    isDelete TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除标识(0=正常,1=已删除)'
) COMMENT='系统管理员表';

-- 2. 创建学生信息表
CREATE TABLE IF NOT EXISTS student (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '学生唯一标识',
    userAccount VARCHAR(256) NOT NULL UNIQUE COMMENT '登录账号(学号)',
    userPassword VARCHAR(512) NULL COMMENT '密码（加密存储）',
    initialPassword VARCHAR(512) NOT NULL DEFAULT '123456' COMMENT '初始密码',
    userRole VARCHAR(256) NOT NULL DEFAULT 'student' COMMENT '权限标识',
    name VARCHAR(20) NOT NULL COMMENT '学生姓名',
    sex INT NOT NULL COMMENT '性别(0=女,1=男)',
    tel VARCHAR(20) NOT NULL UNIQUE COMMENT '联系电话',
    className VARCHAR(20) NOT NULL COMMENT '所属班级',
    collegeName VARCHAR(20) NOT NULL COMMENT '所属学院',
    createTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updateTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    isDelete TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除标识(0=正常,1=已删除)'
) COMMENT='学生信息表';

-- 3. 创建楼栋信息表
CREATE TABLE IF NOT EXISTS dormitory (
    dormitoryId BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '楼栋唯一标识',
    dormitoryName VARCHAR(50) NOT NULL COMMENT '楼栋名称',
    dormitoryHigh INT NOT NULL DEFAULT 0 COMMENT '总楼层数',
    dormitorySex INT NOT NULL COMMENT '性别限制(0=女寝,1=男寝)',
    createTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updateTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    isDelete TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除标识(0=正常,1=已删除)'
) COMMENT='楼栋信息表';

-- 4. 创建寝室信息表
CREATE TABLE IF NOT EXISTS room (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '寝室唯一标识',
    roomNumber INT NOT NULL COMMENT '寝室编号',
    dormitoryId BIGINT NOT NULL COMMENT '关联楼栋表主键',
    bedCount INT NOT NULL COMMENT '总床位数量',
    roomState INT NOT NULL DEFAULT 0 COMMENT '寝室状态(0=正常,1=维修)',
    vacantBeds INT NOT NULL DEFAULT 4 COMMENT '空闲床位数量',
    price INT UNSIGNED NOT NULL COMMENT '寝室费用(元/学期)',
    roomType INT NOT NULL DEFAULT 0 COMMENT '寝室类型(0=四人间,1=双人间)',
    floor TINYINT NOT NULL COMMENT '所在楼层',
    createTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updateTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    isDelete TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除标识(0=正常,1=已删除)',
    CONSTRAINT fk_room_dormitory FOREIGN KEY (dormitoryId) REFERENCES dormitory(dormitoryId) ON DELETE CASCADE,
    INDEX idx_dormitory_id (dormitoryId)
) COMMENT='寝室信息表';

-- 5. 创建床位信息表
CREATE TABLE IF NOT EXISTS bed (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '床位唯一标识',
    bedNumber TINYINT NOT NULL COMMENT '床位编号',
    stuId BIGINT NULL COMMENT '关联学生表主键',
    bedState INT NOT NULL DEFAULT 0 COMMENT '床位状态(0=正常,1=损坏)',
    roomId BIGINT NOT NULL COMMENT '关联寝室表主键',
    dormitoryId BIGINT NOT NULL COMMENT '关联楼栋表主键',
    className VARCHAR(20) NULL COMMENT '所属班级(预分配用)',
    createTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updateTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    isDelete TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除标识(0=正常,1=已删除)',
    CONSTRAINT fk_bed_student FOREIGN KEY (stuId) REFERENCES student(id) ON DELETE SET NULL,
    CONSTRAINT fk_bed_room FOREIGN KEY (roomId) REFERENCES room(id) ON DELETE CASCADE,
    CONSTRAINT fk_bed_dormitory FOREIGN KEY (dormitoryId) REFERENCES dormitory(dormitoryId) ON DELETE CASCADE,
    INDEX idx_room_id (roomId),
    INDEX idx_stu_id (stuId)
) COMMENT='床位信息表';

-- 插入示例数据
-- 插入管理员账号
INSERT INTO admin (userAccount, userPassword, name, sex)
VALUES ('admin', 'e10adc3949ba59abbe56e057f20f883e', '系统管理员', 1);

-- 插入楼栋数据
INSERT INTO dormitory (dormitoryName, dormitoryHigh, dormitorySex)
VALUES ('1号宿舍楼', 6, 1),
       ('2号宿舍楼', 6, 0);

-- 插入寝室数据
INSERT INTO room (roomNumber, dormitoryId, bedCount, price, roomType, floor)
VALUES (301, 1, 4, 1200, 0, 3),
       (302, 1, 4, 1200, 0, 3),
       (401, 2, 4, 1200, 0, 4);

-- 插入床位数据
INSERT INTO bed (bedNumber, roomId, dormitoryId)
VALUES (1, 1, 1),
       (2, 1, 1),
       (3, 1, 1),
       (4, 1, 1),
       (1, 2, 1),
       (2, 2, 1),
       (3, 2, 1),
       (4, 2, 1),
       (1, 3, 2),
       (2, 3, 2),
       (3, 3, 2),
       (4, 3, 2);

-- 插入学生数据
INSERT INTO student (userAccount, name, sex, tel, className, collegeName)
VALUES ('2022001', '张三', 1, '13800138001', '计算机2201', '信息工程学院'),
       ('2022002', '李四', 1, '13800138002', '计算机2201', '信息工程学院'),
       ('2022003', '王五', 1, '13800138003', '计算机2202', '信息工程学院'),
       ('2022004', '赵六', 0, '13800138004', '软件工程2201', '信息工程学院');

-- 退出MySQL
EXIT;