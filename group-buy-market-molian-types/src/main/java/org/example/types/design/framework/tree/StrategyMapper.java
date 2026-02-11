package org.example.types.design.framework.tree;

/**
 * @author wyh
 */
public interface StrategyMapper<T, D, R> {

    StrategyHandler<T, D, R> get(T requestParameter, D dynamicContext);
}
