package com.ss.ttvideoengine.selector.strategy;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.model.IVideoModel;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface IGearStrategyListener {
    default void onAfterSelect(IVideoModel iVideoModel, Map<String, String> map, int i7, Object obj) {
    }

    default void onBeforeSelect(IVideoModel iVideoModel, Map<String, String> map, int i7, Object obj) {
    }

    @Nullable
    default Map<String, Integer> selectBitrate(IVideoModel iVideoModel, Map<String, String> map, int i7) {
        return null;
    }
}
