package cn.bugstack.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author lsp
 * @description 取消营销支付锁单应答对象
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CancelMarketPayOrderResponseDTO {

    /** 用户ID */
    private String userId;
    /** 拼单组队ID */
    private String teamId;
    /** 外部交易单号 */
    private String outTradeNo;
    /** 取消状态 */
    private Boolean canceled;

}
