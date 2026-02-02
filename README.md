# BACE 后端基础框架

**BACE = Backend + Access + Chain + Entry**

BACE 以“统一入口 + 可插拔业务合约”为核心，沉淀企业级后端通用能力，并提供面向 WeBASE-Front 的区块链接入底座。

## 项目定位
- 通用后端基础底座 + 区块链合约接入能力
- 单体脚手架，适合企业内部业务快速落地
- 保留统一入口合约模式（Entry + Registry）

## 技术栈
- Spring Boot 2.x + Java 8
- MyBatis-Plus + Flyway + MySQL
- Sa-Token + Hutool
- WeBASE-Front（链上调用）

## 架构说明
### 1) Web 层
- 统一返回：`Result<T>`
- 统一异常处理：`@RestControllerAdvice`
- 参数校验：`javax.validation`

### 2) 应用层
- Controller 只处理参数与返回
- Service 承载业务与事务

### 3) 数据层
- MyBatis-Plus + BaseEntity
- 逻辑删除、自动填充

### 4) 区块链调用层（chain 模块）
- `WebaseFrontClient` 统一调用 WeBASE-Front HTTP 接口
- `EntryContractService` 入口合约调用（写/查）
- `RegistryContractService` 注册表管理（register/get）
- 自动注册支持（dev 环境）

## 功能模块说明
### common
- Result/异常/统一错误码
- 全局异常处理
- MDC traceId + 日志 AOP
- 幂等拦截器（可选）

### system
- 用户、角色、权限
- 登录/登出/当前用户
 - 用户管理 / 角色管理接口

### chain
- WeBASE-Front 调用封装
- Entry/Registry 合约统一调用
- Registry 注册与查询
- 自动注册（可选）

## 目录结构
```
backend
├── pom.xml
├── README.md
├── 案例集成模板.md
├── 开发规范.md
├── contract
│   ├── Entry.sol
│   ├── Registry.sol
│   └── IBizContract.sol
├── src/main/java/com/example/backend
│   ├── BackendApplication.java
│   ├── common
│   ├── config
│   ├── system
│   ├── chain
│   │   ├── config
│   │   ├── controller
│   │   ├── dto
│   │   ├── service
│   │   └── startup
│   └── startup
└── src/main/resources
    ├── application.yml
    ├── application-dev.yml
    ├── application-test.yml
    ├── application-prod.yml
    ├── logback-spring.xml
    ├── contract
    │   ├── Entry.abi
    │   └── Registry.abi
    └── db/migration/V1__init.sql
```

## 快速启动
1. 创建数据库
```
CREATE DATABASE backend DEFAULT CHARACTER SET utf8mb4;
```
2. 修改 `application-dev.yml` 数据库连接
3. 启动
```
mvn -q -DskipTests spring-boot:run
```

## 默认账号
- 仅在 dev 环境自动初始化
- 用户名：`admin`
- 密码：`admin123`
- 关闭初始化：`app.init-data.enabled=false`

## Flyway 迁移
- 脚本位置：`src/main/resources/db/migration`
- 生产环境仅允许 Flyway 管理数据库变更

## Dev 自动同步表结构
- `spring.jpa.hibernate.ddl-auto=update`
- 生产环境 `ddl-auto=none`

## Swagger
- `/swagger-ui/index.html`

## 合约接入
- 通用流程与注意事项详见 `案例集成模板.md`

## 配置说明（链上）
`application-dev.yml`
```
app:
  webase-front:
    base-url: http://<host>:5002/WeBASE-Front
    group-id: 1
    contract-address: <Entry地址>
    user: <调用账户地址>
  contract:
    registry:
      address: <Registry地址>
```

## REST API 规范建议
- 资源路径：`/api/{module}/{resource}`
- 分页：`page`、`size`
- 排序：`sortBy`、`order=asc|desc`
- 过滤：用 query 参数
- 幂等：写接口支持 `Idempotency-Key`

## 开发规范
详见 `开发规范.md`。
