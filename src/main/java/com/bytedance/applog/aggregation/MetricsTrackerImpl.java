package com.bytedance.applog.aggregation;

import J9.A;
import K9.q;
import K9.t;
import W9.a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b'\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/bytedance/applog/aggregation/MetricsTrackerImpl;", "Lcom/bytedance/applog/aggregation/IMetricsTracker;", "", "metricsName", "", "types", "", "dimensions", "", "interval", "Lcom/bytedance/applog/aggregation/IMetricsCache;", "cache", "Lcom/bytedance/applog/aggregation/IWorker;", "worker", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;Lcom/bytedance/applog/aggregation/IMetricsCache;Lcom/bytedance/applog/aggregation/IWorker;)V", "groupId", "Lorg/json/JSONObject;", MetricsSQLiteCacheKt.METRICS_PARAMS, "metricsInterval", "Lcom/bytedance/applog/aggregation/Metrics;", "getOrCreateMetrics", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)Lcom/bytedance/applog/aggregation/Metrics;", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "calculateMetricsInterval", "(Ljava/lang/Object;Ljava/util/List;)Ljava/lang/String;", "LJ9/A;", "track", "(Ljava/lang/Object;Lorg/json/JSONObject;)V", "Ljava/lang/String;", "getMetricsName", "()Ljava/lang/String;", "I", "getTypes", "()I", "Ljava/util/List;", "getDimensions", "()Ljava/util/List;", "getInterval", "Lcom/bytedance/applog/aggregation/IMetricsCache;", "getCache", "()Lcom/bytedance/applog/aggregation/IMetricsCache;", "Lcom/bytedance/applog/aggregation/IWorker;", "getWorker", "()Lcom/bytedance/applog/aggregation/IWorker;", "aggregation_release"}, k = 1, mv = {1, 4, 0})
public final class MetricsTrackerImpl implements IMetricsTracker {
    private final IMetricsCache cache;
    private final List<String> dimensions;
    private final List<Number> interval;
    private final String metricsName;
    private final int types;
    private final IWorker worker;

    /* JADX WARN: Multi-variable type inference failed */
    public MetricsTrackerImpl(String metricsName, int i7, List<String> list, List<? extends Number> list2, IMetricsCache cache, IWorker worker) {
        Intrinsics.checkParameterIsNotNull(metricsName, "metricsName");
        Intrinsics.checkParameterIsNotNull(cache, "cache");
        Intrinsics.checkParameterIsNotNull(worker, "worker");
        this.metricsName = metricsName;
        this.types = i7;
        this.dimensions = list;
        this.interval = list2;
        this.cache = cache;
        this.worker = worker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String calculateMetricsInterval(Object value, List<? extends Number> interval) {
        String str;
        if ((this.types & 16) <= 0 || interval == null || !(!interval.isEmpty()) || !(value instanceof Number)) {
            return null;
        }
        double dDoubleValue = ((Number) value).doubleValue();
        Iterator<? extends Number> it = interval.iterator();
        String str2 = "";
        while (true) {
            if (!it.hasNext()) {
                str = "+";
                break;
            }
            double dDoubleValue2 = it.next().doubleValue();
            if (dDoubleValue < dDoubleValue2) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
                Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
                break;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str2 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
        }
        return "(" + str2 + ',' + str + ')';
    }

    private final Metrics getOrCreateMetrics(String groupId, JSONObject params, String metricsInterval) {
        Metrics metrics = this.cache.get(groupId);
        if (metrics == null) {
            metrics = new Metrics(this.metricsName, groupId, this.types, System.currentTimeMillis(), params != null ? UtilsKt.copy(params) : null, metricsInterval);
        }
        return metrics;
    }

    public final IMetricsCache getCache() {
        return this.cache;
    }

    public final List<String> getDimensions() {
        return this.dimensions;
    }

    public final List<Number> getInterval() {
        return this.interval;
    }

    public final String getMetricsName() {
        return this.metricsName;
    }

    public final int getTypes() {
        return this.types;
    }

    public final IWorker getWorker() {
        return this.worker;
    }

    @Override // com.bytedance.applog.aggregation.IMetricsTracker
    public void track(final Object value, final JSONObject params) {
        this.worker.post(new a() { // from class: com.bytedance.applog.aggregation.MetricsTrackerImpl.track.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // W9.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m20invoke();
                return A.f4453a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m20invoke() {
                String strJ0;
                MetricsTrackerImpl metricsTrackerImpl = MetricsTrackerImpl.this;
                String strCalculateMetricsInterval = metricsTrackerImpl.calculateMetricsInterval(value, metricsTrackerImpl.getInterval());
                List<String> dimensions = MetricsTrackerImpl.this.getDimensions();
                if (dimensions != null) {
                    List<String> list = dimensions;
                    ArrayList arrayList = new ArrayList(q.k0(list, 10));
                    for (String str : list) {
                        JSONObject jSONObject = params;
                        arrayList.add(jSONObject != null ? jSONObject.opt(str) : null);
                    }
                    strJ0 = t.J0(arrayList, "-", null, null, null, 62);
                } else {
                    strJ0 = null;
                }
                String str2 = MetricsTrackerImpl.this.getMetricsName() + '|' + MetricsTrackerImpl.this.getTypes() + '|' + strCalculateMetricsInterval + '|' + strJ0;
                Metrics metrics = MetricsTrackerImpl.this.getCache().get(str2);
                boolean z3 = metrics == null;
                if (metrics == null) {
                    String metricsName = MetricsTrackerImpl.this.getMetricsName();
                    int types = MetricsTrackerImpl.this.getTypes();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject2 = params;
                    metrics = new Metrics(metricsName, str2, types, jCurrentTimeMillis, jSONObject2 != null ? UtilsKt.copy(jSONObject2) : null, strCalculateMetricsInterval);
                }
                metrics.append(value);
                if (z3) {
                    MetricsTrackerImpl.this.getCache().insert(str2, metrics);
                } else {
                    MetricsTrackerImpl.this.getCache().update(str2, metrics);
                }
            }
        });
    }
}
