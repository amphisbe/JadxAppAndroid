package com.bytedance.applog.aggregation;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"R\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b0\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b1\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b2\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b5\u0010/¨\u00066"}, d2 = {"Lcom/bytedance/applog/aggregation/Metrics;", "", "", "name", "groupId", "", "aggregationTypes", "", "startTime", "Lorg/json/JSONObject;", MetricsSQLiteCacheKt.METRICS_PARAMS, "interval", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLorg/json/JSONObject;Ljava/lang/String;)V", MetricsSQLiteCacheKt.METRICS_COUNT, "", MetricsSQLiteCacheKt.METRICS_SUM, "endTime", "Lorg/json/JSONArray;", "values", "LJ9/A;", "restore", "(IDJLorg/json/JSONArray;)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPEND, "(Ljava/lang/Object;)V", "toParams", "()Lorg/json/JSONObject;", "<set-?>", "I", "getCount", "()I", "D", "getSum", "()D", "J", "getEndTime", "()J", "setEndTime", "(J)V", "Lorg/json/JSONArray;", "getValues", "()Lorg/json/JSONArray;", "setValues", "(Lorg/json/JSONArray;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getGroupId", "getAggregationTypes", "getStartTime", "Lorg/json/JSONObject;", "getParams", "getInterval", "aggregation_release"}, k = 1, mv = {1, 4, 0})
public final class Metrics {
    private final int aggregationTypes;
    private int count;
    private long endTime;
    private final String groupId;
    private final String interval;
    private final String name;
    private final JSONObject params;
    private final long startTime;
    private double sum;
    private JSONArray values;

    public Metrics(String name, String groupId, int i7, long j, JSONObject jSONObject, String str) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(groupId, "groupId");
        this.name = name;
        this.groupId = groupId;
        this.aggregationTypes = i7;
        this.startTime = j;
        this.params = jSONObject;
        this.interval = str;
        this.endTime = j;
    }

    public final void append(Object value) {
        this.count++;
        if ((this.aggregationTypes & 2) > 0 && (value instanceof Number)) {
            this.sum = ((Number) value).doubleValue() + this.sum;
        }
        if ((this.aggregationTypes & 8) > 0) {
            if (this.values == null) {
                this.values = new JSONArray();
            }
            JSONArray jSONArray = this.values;
            if (jSONArray != null) {
                jSONArray.put(value);
            }
        }
        this.endTime = System.currentTimeMillis();
    }

    public final int getAggregationTypes() {
        return this.aggregationTypes;
    }

    public final int getCount() {
        return this.count;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getInterval() {
        return this.interval;
    }

    public final String getName() {
        return this.name;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final double getSum() {
        return this.sum;
    }

    public final JSONArray getValues() {
        return this.values;
    }

    public final void restore(int count, double sum, long endTime, JSONArray values) {
        this.count = count;
        this.sum = sum;
        this.endTime = endTime;
        this.values = values;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setValues(JSONArray jSONArray) {
        this.values = jSONArray;
    }

    public final JSONObject toParams() throws JSONException {
        JSONObject jSONObjectCopyFrom = UtilsKt.copyFrom(new JSONObject(), this.params);
        jSONObjectCopyFrom.put("metrics_start_ms", this.startTime);
        jSONObjectCopyFrom.put("metrics_end_ms", this.endTime);
        jSONObjectCopyFrom.put("metrics_aggregation", this.aggregationTypes);
        jSONObjectCopyFrom.put("metrics_count", this.count);
        if ((this.aggregationTypes & 2) > 0) {
            jSONObjectCopyFrom.put("metrics_sum", this.sum);
        }
        if ((this.aggregationTypes & 4) > 0) {
            jSONObjectCopyFrom.put("metrics_avg", this.sum / ((double) this.count));
        }
        if ((this.aggregationTypes & 8) > 0) {
            jSONObjectCopyFrom.put("metrics_values", this.values);
        }
        if ((this.aggregationTypes & 16) > 0) {
            jSONObjectCopyFrom.put("metrics_interval", this.interval);
        }
        return jSONObjectCopyFrom;
    }
}
