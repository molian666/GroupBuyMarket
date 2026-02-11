package org.example.domain.activity.service.trial.thread;

import org.example.domain.activity.adapter.repository.IActivityRepository;
import org.example.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import javax.annotation.Resource;
import java.util.concurrent.Callable;

/**
 * @author wyh
 */
public class QueryGroupBuyActivityDiscountVOThreadTask implements Callable<GroupBuyActivityDiscountVO> {

    private final IActivityRepository activityRepository;

    private final String source;

    private final String channel;

    public QueryGroupBuyActivityDiscountVOThreadTask(IActivityRepository activityRepository, String source, String channel) {
        this.activityRepository = activityRepository;
        this.source = source;
        this.channel = channel;
    }

    @Override
    public GroupBuyActivityDiscountVO call() throws Exception {
        return activityRepository.queryGroupBuyActivityDiscountVO(source, channel);
    }
}
