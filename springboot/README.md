# 教室资源管理系统后端

## 技术栈

- Spring Boot 2.7.18
- MyBatis XML
- MySQL 8
- HikariCP 数据库连接池
- MVC 分层结构

## 启动步骤

1. 在 MySQL 中执行 `sql/schema.sql`。
2. 修改 `src/main/resources/application.yml` 中数据库用户名和密码。
3. 在 IDEA 中导入 Maven 项目。
4. 运行 `ClassroomResourceApplication`。
5. 接口前缀为：`http://localhost:8080/api`

## 测试账号

| 角色 | 用户名 | 密码 |
|---|---|---|
| 管理员 | admin | 123456 |
| 教师 | teacher | 123456 |
| 学生 | student | 123456 |
