package org.example.domain.activity.service.discount.impl;

import lombok.extern.slf4j.Slf4j;
import org.example.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import org.example.domain.activity.service.discount.AbstractDiscountCalculateService;
import org.example.types.common.Constants;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * @author wyh
 */
@Slf4j
@Service("ZK")
public class ZKCalculateServiceImpl extends AbstractDiscountCalculateService {
    @Override
    protected BigDecimal doCalculate(BigDecimal originPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount) {
        String marketExpr = groupBuyDiscount.getMarketExpr();
        BigDecimal deductionPrice = originPrice.multiply(new BigDecimal(marketExpr));
        if (deductionPrice.compareTo(BigDecimal.ZERO)<=0){
            return new BigDecimal("0.01");
        }
        return deductionPrice;
    }
}
