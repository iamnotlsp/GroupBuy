package cn.bugstack.domain.trade.model.entity;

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
public class MarketPayOrderDetailEntity {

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

    public boolean isPaid() {
        return null != tradeOrderStatus && tradeOrderStatus == 1;
    }

    public boolean isGroupSuccess() {
        return null != teamStatus && teamStatus == 1;
    }

}
