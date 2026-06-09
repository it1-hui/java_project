# 教室资源管理系统

本项目根据《面向对象程序设计》课程设计题目 28“教室资源管理系统”生成，包含后端 Spring Boot + MySQL 和前端 Vue + Element Plus + ECharts。

## 项目结构

```text
classroom-resource-system
├─ springboot   后端项目
└─ vue  前端项目
```

## 功能范围

- 登录与角色区分：管理员、教师、学生
- 教室基本信息管理
- 教室设备管理
- 课程安排管理
- 教师上课信息查询
- 教室预约与审核
- 教师课程调整申请与管理员审核
- 教室使用情况浏览
- 组合条件查询
- 学期排课建议：根据人数、时间、设备、教学楼推荐教室
- 教室统计分析：总览、教学楼统计、设备统计、利用率排行榜
- 系统维护：用户管理

## 后端启动

1. 执行：`springboot/sql/schema.sql`
2. 修改：`springboot/src/main/resources/application.yml` 数据库密码
3. IDEA 打开 `springboot`
4. 运行 `ClassroomResourceApplication`

## 前端启动

```bash
cd vue
npm install
npm run dev
```

## 测试账号

| 角色 | 用户名 | 密码 |
|---|---|---|
| 管理员 | admin | 123456 |
| 教师 | teacher | 123456 |
| 学生 | student | 123456 |
```
