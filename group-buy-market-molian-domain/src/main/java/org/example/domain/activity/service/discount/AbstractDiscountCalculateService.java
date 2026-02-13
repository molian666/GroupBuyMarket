package org.example.domain.activity.service.discount;

import org.example.domain.activity.model.valobj.DiscountTypeEnum;
import org.example.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import java.math.BigDecimal;

/**
 * @author wyh
 */

public abstract class  AbstractDiscountCalculateService implements IDiscountCalculateService {

    @Override
    public BigDecimal calculate(String userId, BigDecimal originPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount){
        if (DiscountTypeEnum.TAG.equals(groupBuyDiscount.getDiscountType())){
            Boolean isCrowdRange = filterTagId(userId, groupBuyDiscount.getTagId());
            if (!isCrowdRange) {
                return originPrice;
            }
        }
        return doCalculate(originPrice, groupBuyDiscount);
    }

    protected Boolean filterTagId(String userId, String tagId){
        return true;
    }

    protected BigDecimal doCalculate(BigDecimal originPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount) {
        return null;
    }
}
