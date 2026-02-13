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
@Service("MJ")
public class MJCalculateServiceImpl extends AbstractDiscountCalculateService {
    @Override
    protected BigDecimal doCalculate(BigDecimal originPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount) {
        String marketExpr = groupBuyDiscount.getMarketExpr();
        String[] split = marketExpr.split(Constants.SPLIT);
        BigDecimal x = new BigDecimal(split[0]);
        BigDecimal y = new BigDecimal(split[1]);
        if (originPrice.compareTo(x)<0){
            return originPrice;
        }
        BigDecimal deductionPrice = originPrice.subtract(y);
        if (deductionPrice.compareTo(BigDecimal.ZERO)<=0){
            return new BigDecimal("0.01");
        }
        return deductionPrice;
    }
}
