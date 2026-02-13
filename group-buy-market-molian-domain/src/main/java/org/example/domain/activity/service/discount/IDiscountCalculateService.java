package org.example.domain.activity.service.discount;

import org.example.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import java.math.BigDecimal;

/**
 * @author wyh
 */
public interface IDiscountCalculateService {
    BigDecimal calculate(String userId, BigDecimal originPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount);
}
