package org.example.domain.activity.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

/**
 * @author wyh
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupBuyActivityDiscountVO {
    /*自增*/
    private Long id;
    /*活动ID*/
    private Long activityId;
    /*活动名称*/
    private String activityName;
    /*来源*/
    private String source;
    /*渠道*/
    private String channel;
    /*商品ID*/
    private Long goodsId;
    /*折扣ID*/
    private String discountId;
    /*拼团方式（0自动成团、1达成目标拼团）*/
    private String groupType;
    /*拼团次数限制*/
    private Long takeLimitCount;
    /*拼团目标*/
    private Integer target;
    /*拼团时长（分钟）*/
    private Integer validTime;
    /*活动状态（0创建、1生效、2过期、3废弃）*/
    private Long status;
    /*活动开始时间*/
    private Date startTime;
    /*活动结束时间*/
    private Date endTime;
    /*人群标签规则标识*/
    private Integer tagId;
    /*人群标签规则范围（多选；1可见限制、2参与限制）*/
    private String tagScope;
    /*团购折扣信息*/
    private GroupBuyDiscount groupBuyDiscount;

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class GroupBuyDiscount {
        /**
         * 折扣标题
         */
        private String discountName;

        /**
         * 折扣描述
         */
        private String discountDesc;

        /**
         * 折扣类型（0:base、1:tag）
         */
        private DiscountTypeEnum discountType;

        /**
         * 营销优惠计划（ZJ:直减、MJ:满减、N元购）
         */
        private String marketPlan;

        /**
         * 营销优惠表达式
         */
        private String marketExpr;

        /**
         * 人群标签，特定优惠限定
         */
        private String tagId;
    }
}
