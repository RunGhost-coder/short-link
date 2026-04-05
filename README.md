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