package com.bytedance.applog.aggregation;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/applog/aggregation/IAggregationFlushCallback;", "", "", "Lcom/bytedance/applog/aggregation/Metrics;", "metrics", "LJ9/A;", "onFinish", "(Ljava/util/List;)V", "aggregation_release"}, k = 1, mv = {1, 4, 0})
public interface IAggregationFlushCallback {
    void onFinish(List<Metrics> metrics);
}
