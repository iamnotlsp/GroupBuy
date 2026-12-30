/**
 * 定义http、rpc接口，调用外部。在 adapter 中调用这部分内容。
 *
 * Domain 层           Adapter/Port        Gateway DTO           第三方系统
 * (业务逻辑) ----------> (适配器) --------> (请求/响应DTO) -------> (支付/消息/其他API)
 *
 * 留着调用第三方接口
 */
package cn.bugstack.infrastructure.gateway;