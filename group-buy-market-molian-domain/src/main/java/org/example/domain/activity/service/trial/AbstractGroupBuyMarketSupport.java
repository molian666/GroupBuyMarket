package org.example.domain.activity.service.trial;

import org.example.domain.activity.adapter.repository.IActivityRepository;
import org.example.types.design.framework.tree.AbstractMultiThreadStrategyRouter;
import org.example.types.design.framework.tree.AbstractStrategyRouter;

import javax.annotation.Resource;

/**
 * @author wyh
 */
public abstract class AbstractGroupBuyMarketSupport<MarketProductEntity, DynamicContext, TrialBalanceEntity>
        extends AbstractMultiThreadStrategyRouter<MarketProductEntity, DynamicContext, TrialBalanceEntity> {

    @Resource
    protected IActivityRepository repository;

    protected final int timeOut = 500;

    /**
     * 避免其他类进行重复实现
     */
    @Override
    protected void multiThread(MarketProductEntity requestParameter, DynamicContext dynamicContext) throws Exception {

    }
}