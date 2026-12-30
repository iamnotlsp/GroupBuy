# GroupBuy｜基于 DDD 的拼团营销与交易平台

基于 DDD 领域驱动设计构建的拼团营销与交易系统，支持活动优惠试算、人群筛选、拼团锁单、支付结算及异步回调，重点解决并发场景下的库存控制、交易幂等性及跨系统数据一致性问题。

目前已接入 DrawFun 智能绘图平台，为用户提供拼团购买 AI 绘图额度的能力。

[在线体验](https://drawio.fun) · [自动化测试项目](https://github.com/iamnotlsp/drawio-agent-api-automation) · [Allure 测试报告](https://iamnotlsp.github.io/drawio-agent-api-automation/)

## 技术栈

| 分类 | 技术 |
|---|---|
| 开发框架 | Java 8、Spring Boot、MyBatis |
| 数据存储 | MySQL、Redis |
| 消息中间件 | RabbitMQ |
| 并发控制 | Redisson、FutureTask、ThreadPoolExecutor |
| 架构设计 | DDD、六边形架构、责任链、规则树、策略模式 |
| 部署与测试 | Docker、GitHub Actions、Pytest、Allure |

## 业务流程

```mermaid
flowchart LR
    A[活动试算] --> B[发起或参与拼团]
    B --> C[库存预占]
    C --> D[订单支付]
    D --> E{是否成团}
    E -->|否| F[等待其他用户]
    F --> D
    E -->|是| G[异步通知]
    G --> H[DrawFun 额度发放]
```

## 核心技术

### 1. 领域建模与规则引擎

基于 DDD 与六边形架构划分营销、交易及人群标签等业务领域。通过责任链与规则树实现活动校验及交易规则编排，结合工厂、策略与模板方法模式支持满减、直减、折扣等多种优惠算法。

### 2. 营销试算性能优化

采用 FutureTask 与自定义线程池并行加载活动优惠配置及商品 SKU 信息，减少串行数据库查询产生的等待时间，优化营销试算链路。

### 3. 高并发库存控制

基于 Redis INCR 原子计数与 SETNX 实现拼团名额预占，结合 MySQL 条件更新防止并发超卖，通过库存补偿机制处理锁单失败及订单取消后的名额释放。

### 4. 交易幂等性与最终一致性

采用本地消息表模式，将拼团结算与通知任务写入纳入同一本地事务。支持 HTTP 与 RabbitMQ 双通道异步通知，结合 Redisson 分布式锁、失败重试及定时任务补偿机制，提升跨系统通知可靠性。

## 自动化测试

基于 Pytest、GitHub Actions 与 Docker Compose 搭建自动化回归测试流水线，覆盖拼团交易、订单幂等性及跨系统额度发放等业务场景。

| 测试模块 | 用例数量 | 测试结果 |
|---|---:|---|
| 拼团营销与交易接口 | 27 | ✅ 全部通过 |
| DrawFun 绘图服务接口 | 30 | ✅ 全部通过 |
| 跨系统端到端测试 | 1 | ✅ 全部通过 |
| Agent 效果评测 | 10 | ✅ 全部通过 |
| **合计** | **68** | **100%** |

最近一次联合回归测试耗时 **4 分 16 秒**。

[查看测试源码](https://github.com/iamnotlsp/drawio-agent-api-automation) · [查看在线测试报告](https://iamnotlsp.github.io/drawio-agent-api-automation/)
