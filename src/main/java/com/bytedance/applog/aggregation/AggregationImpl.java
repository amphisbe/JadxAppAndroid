package com.bytedance.applog.aggregation;

import J9.A;
import K9.t;
import W9.a;
import android.os.Handler;
import android.os.Looper;
import com.adjust.sdk.Constants;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#¨\u0006$"}, d2 = {"Lcom/bytedance/applog/aggregation/AggregationImpl;", "Lcom/bytedance/applog/aggregation/IAggregation;", "Lcom/bytedance/applog/aggregation/IWorker;", "Lcom/bytedance/applog/aggregation/IMetricsCache;", "cache", "Landroid/os/Looper;", "looper", "<init>", "(Lcom/bytedance/applog/aggregation/IMetricsCache;Landroid/os/Looper;)V", "", "metricsName", "", "types", "", "dimensions", "", "interval", "Lcom/bytedance/applog/aggregation/IMetricsTracker;", "newMetricsTracker", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;)Lcom/bytedance/applog/aggregation/IMetricsTracker;", "Lcom/bytedance/applog/aggregation/IAggregationFlushCallback;", TextureRenderKeys.KEY_IS_CALLBACK, "LJ9/A;", "flush", "(Lcom/bytedance/applog/aggregation/IAggregationFlushCallback;)V", "Lkotlin/Function0;", "block", "post", "(LW9/a;)V", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Ljava/util/List;", "Lcom/bytedance/applog/aggregation/IMetricsCache;", "aggregation_release"}, k = 1, mv = {1, 4, 0})
public final class AggregationImpl implements IAggregation, IWorker {
    private final IMetricsCache cache;
    private final Handler handler;
    private final List<IMetricsTracker> trackers;

    public AggregationImpl(IMetricsCache cache, Looper looper) {
        Intrinsics.checkParameterIsNotNull(cache, "cache");
        this.cache = cache;
        this.handler = looper != null ? new Handler(looper) : null;
        this.trackers = new ArrayList();
    }

    @Override // com.bytedance.applog.aggregation.IAggregation
    public void flush(final IAggregationFlushCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        post(new a() { // from class: com.bytedance.applog.aggregation.AggregationImpl.flush.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // W9.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m19invoke();
                return A.f4453a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m19invoke() {
                List<Metrics> all = AggregationImpl.this.cache.getAll();
                AggregationImpl.this.cache.clear();
                callback.onFinish(all);
            }
        });
    }

    @Override // com.bytedance.applog.aggregation.IAggregation
    public IMetricsTracker newMetricsTracker(String metricsName, int types, List<String> dimensions, List<? extends Number> interval) {
        Intrinsics.checkParameterIsNotNull(metricsName, "metricsName");
        MetricsTrackerImpl metricsTrackerImpl = new MetricsTrackerImpl(metricsName, types, dimensions != null ? t.X0(dimensions) : null, interval, this.cache, this);
        this.trackers.add(metricsTrackerImpl);
        return metricsTrackerImpl;
    }

    @Override // com.bytedance.applog.aggregation.IWorker
    public void post(final a block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Handler handler = this.handler;
        if (handler == null) {
            block.invoke();
        } else {
            handler.post(new Runnable() { // from class: com.bytedance.applog.aggregation.AggregationImpl.post.1
                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }
}
