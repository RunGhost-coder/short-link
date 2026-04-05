# 短链接服务（Short Link Service）

基于 Spring Boot + MyBatis + Redis 的短链接生成与访问统计系统。

## 功能列表

- 生成短链接：将长链接转换为唯一短码
- 重定向访问：通过短码跳转原始长链接
- 点击计数：记录每个短链的访问次数
- 排行榜：按点击量展示热门短链

## 技术栈

- Spring Boot 3.5.13
- MyBatis（注解 + XML）
- MySQL（存储映射关系）
- Redis（缓存、计数器、排行榜）

## 快速开始

### 1. 环境准备

- JDK 17
- MySQL 5.7
- Redis 5.0.14.1

### 2. 数据库初始化

执行以下 SQL：src/main/resources/SQL/init.sql

### 3.配置文件（application.properties）

```properties
spring.application.name=short-link

# Mysql
spring.datasource.driver-class-name=com.mysql.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/shortlink?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=你的密码

# MyBatis
mybatis.mapper-locations=classpath:mapper/*.xml
mybatis.type-aliases-package=com.example.entity

#Redis
spring.data.redis.host=localhost
spring.data.redis.port=6379
```

### 4.运行项目

```bash
mvn spring-boot:run
```

### 5. API测试

| 方法   | 路径                   | 说明          |
|:---- |:-------------------- |:----------- |
| POST | `/shorten?url=xxx`   | 生成短链，返回短码   |
| GET  | `/{shortCode}`       | 重定向到原链接     |
| GET  | `/count/{shortCode}` | 查询点击次数      |
| GET  | `/rank?top=10`       | 获取点击量前10的短码 |

```bash
# 生成短链
curl -X POST "http://localhost:8080/shorten?url=https://www.baidu.com"
# 返回: 7a8b9c

# 访问重定向（浏览器打开）
http://localhost:8080/7a8b9c

# 查看点击次数
curl "http://localhost:8080/count/7a8b9c"

# 排行榜
curl "http://localhost:8080/rank?top=3"
```