package com.ss.ttvideoengine.strategy;

import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.strategy.source.StrategySource;

/* JADX INFO: loaded from: classes4.dex */
public interface EngineStrategyListener {
    default TTVideoEngine createPreRenderEngine(StrategySource strategySource) {
        return null;
    }

    default void onPreRenderEngineCreated(TTVideoEngine tTVideoEngine) {
    }

    default void onPreRenderEngineCreated(TTVideoEngine tTVideoEngine, StrategySource strategySource) {
        onPreRenderEngineCreated(tTVideoEngine);
    }
}
