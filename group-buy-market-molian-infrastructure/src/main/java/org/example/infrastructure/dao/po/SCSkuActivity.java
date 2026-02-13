package org.example.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import java.time.LocalDate;
import java.util.Date;

/**
 * @author wyh
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SCSkuActivity {

    /*自增*/
    private Long id;
    /*来源*/
    private String source;
    /*渠道*/
    private String channel;
    /* 活动ID */
    private Long activityId;
    /*商品ID*/
    private String goodsId;
    /*创建时间*/
    private LocalDate createTime;
    /*更新时间*/
    private LocalDate updateTime;

}
