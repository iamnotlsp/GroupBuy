# GroupBuy | 爱拼团营销与交易系统

基于小傅哥的 DDD 拼团课程项目进行二次开发，接入 DrawFun 的绘图额度购买流程。支持活动优惠试算、拼团锁单、订单查询与取消、支付结算及成团通知。保留原项目的包名及模块名。

## 本地构建

- 在根目录运行 `mvn -DskipTests package`。依赖版本见根目录 `pom.xml`。
- 开发环境使用 `application-dev.yml`。启动前通过环境变量提供 `MYSQL_PASSWORD`、`RABBITMQ_USERNAME` 和 `RABBITMQ_PASSWORD`。可按需设置 `MYSQL_USERNAME`、`RABBITMQ_HOST`、`REDIS_HOST` 和 `REDIS_PASSWORD`。
- `docs/dev-ops` 下为开发环境示例。Compose 中的管理界面另需 `REDIS_ADMIN_PASSWORD`。示例 SQL 包含建表和删表语句，仅供隔离的空库使用。
- 仓库为当前源码快照，未包含本地凭据、历史订单、旧版本部署存档或上游 Git 历史。不要将密钥写入版本库。

## 原项目说明

# xfg-frame-archetype - DDD 脚手架 - @小傅哥 v2.2

- docker 使用文档：[https://bugstack.cn/md/road-map/docker.html](https://bugstack.cn/md/road-map/docker.html)
- DDD 教程；
  - [DDD 概念理论](https://bugstack.cn/md/road-map/ddd-guide-01.html)
  - [DDD 建模方法](https://bugstack.cn/md/road-map/ddd-guide-02.html)
  - [DDD 工程模型](https://bugstack.cn/md/road-map/ddd-guide-03.html)
  - [DDD 架构设计](https://bugstack.cn/md/road-map/ddd.html)
  - [DDD 建模案例](https://bugstack.cn/md/road-map/ddd-model.html)

