# 玩具企业官网与产品展示系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/45475) · [GitHub](https://github.com/ouyangxiaobai/toy-company-freemarker) · [Gitee](https://gitee.com/asdfasdasdfe/toy-company-freemarker)

官网使用 FreeMarker 模板展示企业介绍、产品目录和新闻。后台分别通过 CompanyController、ProductController、PressCenterController 和 LeaveWordController 管理企业资料、商品、资讯与留言。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 官网首页

![官网首页](docs/1.png)

### 企业介绍

![企业介绍](docs/2.png)

### 产品资料维护

![产品资料维护](docs/3.png)

### 管理端概览

![管理端概览](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 14 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE db_toy_factory CHARACTER SET utf8mb4;
USE db_toy_factory;
SOURCE schema.sql;
~~~

## 部署应用

使用 JDK 8 与 Maven，在 [开发配置](src/main/resources/application-dev.properties) 填写数据库连接，创建 local/photo 目录并检查图片存储路径。运行 `mvn spring-boot:run` 或在 IDE 中启动 com.bysj.base.App。默认端口为 9090。

请勿将本机数据库口令提交到仓库。

## 功能检查

先维护一条公司介绍，再新增测试产品并上传自有图片。访问门户核对图片和名称，在留言页面提交一条测试反馈并检查后台列表。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
