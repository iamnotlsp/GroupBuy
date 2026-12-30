package cn.bugstack.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QueryMarketPayOrderResponseDTO {

    private String userId;
    private String teamId;
    private String orderId;
    private Long activityId;
    private String goodsId;
    private String outTradeNo;
    private BigDecimal originalPrice;
    private BigDecimal deductionPrice;
    private BigDecimal payPrice;
    private Integer tradeOrderStatus;
    private Integer teamStatus;
    private Integer targetCount;
    private Integer completeCount;
    private Integer lockCount;
    private Date validStartTime;
    private Date validEndTime;
    private Boolean paid;
    private Boolean groupSuccess;
    private Boolean quotaGrantable;

}
