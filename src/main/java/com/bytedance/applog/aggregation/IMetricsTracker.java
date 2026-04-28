package com.bytedance.applog.aggregation;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/applog/aggregation/IMetricsTracker;", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lorg/json/JSONObject;", MetricsSQLiteCacheKt.METRICS_PARAMS, "LJ9/A;", "track", "(Ljava/lang/Object;Lorg/json/JSONObject;)V", "aggregation_release"}, k = 1, mv = {1, 4, 0})
public interface IMetricsTracker {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class DefaultImpls {
        public static /* synthetic */ void track$default(IMetricsTracker iMetricsTracker, Object obj, JSONObject jSONObject, int i7, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
            }
            if ((i7 & 2) != 0) {
                jSONObject = null;
            }
            iMetricsTracker.track(obj, jSONObject);
        }
    }

    void track(Object value, JSONObject params);
}
