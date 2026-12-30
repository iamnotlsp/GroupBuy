package cn.bugstack.api.dto;

import lombok.Data;

/**
 * @author lsp
 * @description 取消营销支付锁单请求对象
 */
@Data
public class CancelMarketPayOrderRequestDTO {

    /** 渠道 */
    private String source;
    /** 来源 */
    private String channel;
    /** 用户ID */
    private String userId;
    /** 外部交易单号 */
    private String outTradeNo;

}
