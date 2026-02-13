package org.example.domain.activity.service.trial.thread;

import org.example.domain.activity.adapter.repository.IActivityRepository;
import org.example.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import org.example.domain.activity.model.valobj.SCSkuActivityVO;

import javax.annotation.Resource;
import java.util.concurrent.Callable;

/**
 * @author wyh
 */
public class QueryGroupBuyActivityDiscountVOThreadTask implements Callable<GroupBuyActivityDiscountVO> {

    private final IActivityRepository activityRepository;

    private final String source;

    private final String channel;

    private final String goodsId;

    public QueryGroupBuyActivityDiscountVOThreadTask(IActivityRepository activityRepository, String source, String channel, String goodsId) {
        this.activityRepository = activityRepository;
        this.source = source;
        this.channel = channel;
        this.goodsId = goodsId;
    }

    @Override
    public GroupBuyActivityDiscountVO call() throws Exception {
        SCSkuActivityVO scSkuActivityVO = activityRepository.querySCSkuActivityBySCGoodsId(channel, source, goodsId);
        if (scSkuActivityVO==null) {
            return null;
        }
        return activityRepository.queryGroupBuyActivityDiscountVO(scSkuActivityVO.getActivityId());
    }
}
