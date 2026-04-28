package com.ss.ttvideoengine.metrics;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.log.VideoEventOnePlay;

/* JADX INFO: loaded from: classes4.dex */
public final class MetricsFactory {
    private MetricsFactory() {
    }

    @Nullable
    public static IMediaMetrics createMetrics(int i7, VideoEventOnePlay videoEventOnePlay) {
        FirstFrameMetrics firstFrameMetrics = i7 != 0 ? null : new FirstFrameMetrics(i7);
        if (firstFrameMetrics != null) {
            firstFrameMetrics.logMetric(videoEventOnePlay);
        }
        return firstFrameMetrics;
    }
}
