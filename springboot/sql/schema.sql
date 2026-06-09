CREATE DATABASE IF NOT EXISTS classroom_resource DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE classroom_resource;

DROP TABLE IF EXISTS course_adjust_apply;
DROP TABLE IF EXISTS classroom_reservation;
DROP TABLE IF EXISTS course_schedule;
DROP TABLE IF EXISTS classroom_device;
DROP TABLE IF EXISTS classroom;
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
  password VARCHAR(100) NOT NULL COMMENT '密码，课设版本使用明文，正式项目应加密',
  real_name VARCHAR(50) NOT NULL COMMENT '真实姓名',
  role VARCHAR(20) NOT NULL COMMENT 'ADMIN/TEACHER/STUDENT',
  phone VARCHAR(30),
  status TINYINT DEFAULT 1 COMMENT '1启用 0禁用',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT='系统用户表';

CREATE TABLE classroom (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  room_no VARCHAR(50) NOT NULL UNIQUE COMMENT '教室编号',
  building_name VARCHAR(100) NOT NULL COMMENT '教学楼名称',
  location VARCHAR(200) COMMENT '位置',
  floor INT COMMENT '楼层',
  capacity INT NOT NULL COMMENT '座位数',
  orientation VARCHAR(20) COMMENT '朝向',
  status VARCHAR(20) DEFAULT '正常' COMMENT '正常/维修/停用',
  remark VARCHAR(255),
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT='教室基本信息表';

CREATE TABLE classroom_device (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  classroom_id BIGINT NOT NULL UNIQUE COMMENT '教室ID',
  has_blackboard TINYINT(1) DEFAULT 1 COMMENT '是否有黑板',
  has_multimedia TINYINT(1) DEFAULT 0 COMMENT '是否有多媒体',
  has_desk_chair TINYINT(1) DEFAULT 1 COMMENT '是否有桌椅',
  has_projector TINYINT(1) DEFAULT 0 COMMENT '是否有投影',
  has_air_conditioner TINYINT(1) DEFAULT 0 COMMENT '是否有空调',
  device_desc VARCHAR(255) COMMENT '设备说明',
  status VARCHAR(20) DEFAULT '正常' COMMENT '设备状态',
  CONSTRAINT fk_device_classroom FOREIGN KEY (classroom_id) REFERENCES classroom(id) ON DELETE CASCADE
) COMMENT='教室设备表';

CREATE TABLE course_schedule (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  semester VARCHAR(30) NOT NULL COMMENT '学期',
  course_no VARCHAR(50) NOT NULL COMMENT '课程编号',
  course_name VARCHAR(100) NOT NULL COMMENT '课程名称',
  teacher_name VARCHAR(50) NOT NULL COMMENT '授课教师',
  class_no VARCHAR(50) NOT NULL COMMENT '班级编号',
  classroom_id BIGINT NOT NULL COMMENT '教室ID',
  weekday INT NOT NULL COMMENT '星期，1-7',
  start_section INT NOT NULL COMMENT '开始节次',
  end_section INT NOT NULL COMMENT '结束节次',
  student_count INT DEFAULT 0 COMMENT '上课人数',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_schedule_time(semester, weekday, start_section, end_section),
  CONSTRAINT fk_schedule_classroom FOREIGN KEY (classroom_id) REFERENCES classroom(id)
) COMMENT='课程安排表';

CREATE TABLE classroom_reservation (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  reservation_no VARCHAR(50) NOT NULL UNIQUE COMMENT '预约编号',
  user_id BIGINT NOT NULL COMMENT '预约人ID',
  user_name VARCHAR(50) NOT NULL COMMENT '预约人姓名',
  user_role VARCHAR(20) NOT NULL COMMENT '预约人角色',
  classroom_id BIGINT NOT NULL COMMENT '教室ID',
  reserve_date DATE NOT NULL COMMENT '预约日期',
  weekday INT NOT NULL COMMENT '星期，1-7',
  start_section INT NOT NULL COMMENT '开始节次',
  end_section INT NOT NULL COMMENT '结束节次',
  purpose VARCHAR(255) NOT NULL COMMENT '预约用途',
  people_count INT DEFAULT 1 COMMENT '预约人数',
  status VARCHAR(20) DEFAULT '待审核' COMMENT '待审核/已通过/已拒绝/已取消',
  audit_opinion VARCHAR(255) COMMENT '审核意见',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_reservation_time(classroom_id, reserve_date, start_section, end_section),
  CONSTRAINT fk_reservation_classroom FOREIGN KEY (classroom_id) REFERENCES classroom(id),
  CONSTRAINT fk_reservation_user FOREIGN KEY (user_id) REFERENCES sys_user(id)
) COMMENT='教室预约表';

CREATE TABLE course_adjust_apply (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  schedule_id BIGINT NOT NULL COMMENT '原课程安排ID',
  teacher_name VARCHAR(50) NOT NULL COMMENT '申请教师',
  new_classroom_id BIGINT NOT NULL COMMENT '新教室ID',
  new_weekday INT NOT NULL COMMENT '新星期',
  new_start_section INT NOT NULL COMMENT '新开始节次',
  new_end_section INT NOT NULL COMMENT '新结束节次',
  reason VARCHAR(255) NOT NULL COMMENT '调整原因',
  status VARCHAR(20) DEFAULT '待审核' COMMENT '待审核/已通过/已拒绝',
  audit_opinion VARCHAR(255) COMMENT '审核意见',
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_adjust_schedule FOREIGN KEY (schedule_id) REFERENCES course_schedule(id),
  CONSTRAINT fk_adjust_new_classroom FOREIGN KEY (new_classroom_id) REFERENCES classroom(id)
) COMMENT='课程调整申请表';

INSERT INTO sys_user(username, password, real_name, role, phone, status) VALUES
('admin', '123456', '系统管理员', 'ADMIN', '13800000001', 1),
('teacher', '123456', '张老师', 'TEACHER', '13800000002', 1),
('student', '123456', '李同学', 'STUDENT', '13800000003', 1);

INSERT INTO classroom(room_no, building_name, location, floor, capacity, orientation, status, remark) VALUES
('A101', '综合楼', '综合楼东侧', 1, 80, '南', '正常', '普通多媒体教室'),
('A201', '综合楼', '综合楼东侧', 2, 120, '南', '正常', '大班课教室'),
('A301', '综合楼', '综合楼西侧', 3, 60, '北', '正常', '小班教室'),
('B102', '实验楼', '实验楼一层', 1, 50, '南', '正常', '实验讨论教室'),
('B205', '实验楼', '实验楼二层', 2, 90, '东', '维修', '多媒体维修中'),
('C401', '主教学楼', '主教学楼四层', 4, 150, '南', '正常', '阶梯教室');

INSERT INTO classroom_device(classroom_id, has_blackboard, has_multimedia, has_desk_chair, has_projector, has_air_conditioner, device_desc, status) VALUES
(1, 1, 1, 1, 1, 1, '黑板、桌椅、多媒体、投影、空调', '正常'),
(2, 1, 1, 1, 1, 1, '大屏多媒体教室', '正常'),
(3, 1, 0, 1, 0, 1, '普通黑板教室', '正常'),
(4, 1, 1, 1, 1, 0, '实验楼多媒体教室', '正常'),
(5, 1, 0, 1, 0, 0, '多媒体维修中', '维修'),
(6, 1, 1, 1, 1, 1, '阶梯多媒体教室', '正常');

INSERT INTO course_schedule(semester, course_no, course_name, teacher_name, class_no, classroom_id, weekday, start_section, end_section, student_count) VALUES
('2025-2026-1', 'JAVA001', 'Java程序设计', '张老师', '计科2401', 1, 1, 1, 2, 75),
('2025-2026-1', 'DB001', '数据库原理', '王老师', '计科2402', 2, 1, 3, 4, 110),
('2025-2026-1', 'WEB001', 'Web前端开发', '李老师', '软件2401', 4, 3, 5, 6, 45),
('2025-2026-1', 'CPP001', '面向对象程序设计', '张老师', '计科2401', 6, 4, 1, 2, 120);
