package com.bytedance.applog.aggregation;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/bytedance/applog/aggregation/MetricsSQLiteCache;", "Lcom/bytedance/applog/aggregation/IMetricsCache;", "Landroid/content/Context;", "context", "", "dbName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/database/Cursor;", "cursor", "Lcom/bytedance/applog/aggregation/Metrics;", "fillMetrics", "(Landroid/database/Cursor;)Lcom/bytedance/applog/aggregation/Metrics;", "groupId", "get", "(Ljava/lang/String;)Lcom/bytedance/applog/aggregation/Metrics;", "metrics", "LJ9/A;", "insert", "(Ljava/lang/String;Lcom/bytedance/applog/aggregation/Metrics;)V", "update", "", "getAll", "()Ljava/util/List;", "name", "getByMetricsName", "(Ljava/lang/String;)Ljava/util/List;", "clear", "()V", "Lcom/bytedance/applog/aggregation/MetricsSQLiteOpenHelper;", "openHelper", "Lcom/bytedance/applog/aggregation/MetricsSQLiteOpenHelper;", "Lcom/bytedance/applog/aggregation/MetricsMemoryCache;", "memCache", "Lcom/bytedance/applog/aggregation/MetricsMemoryCache;", "aggregation_release"}, k = 1, mv = {1, 4, 0})
public final class MetricsSQLiteCache implements IMetricsCache {
    private final MetricsMemoryCache memCache;
    private final MetricsSQLiteOpenHelper openHelper;

    public MetricsSQLiteCache(Context context, String dbName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(dbName, "dbName");
        this.openHelper = new MetricsSQLiteOpenHelper(context, dbName);
        this.memCache = new MetricsMemoryCache();
    }

    private final Metrics fillMetrics(Cursor cursor) {
        String name = cursor.getString(cursor.getColumnIndex("name"));
        String groupId = cursor.getString(cursor.getColumnIndex(MetricsSQLiteCacheKt.METRICS_GROUP_ID));
        int i7 = cursor.getInt(cursor.getColumnIndex(MetricsSQLiteCacheKt.METRICS_AGG_TYPES));
        long j = cursor.getLong(cursor.getColumnIndex(MetricsSQLiteCacheKt.METRICS_START_TIME));
        String string = cursor.getString(cursor.getColumnIndex(MetricsSQLiteCacheKt.METRICS_PARAMS));
        JSONObject jSONObject = string != null ? UtilsKt.toJSONObject(string) : null;
        String string2 = cursor.getString(cursor.getColumnIndex("interval"));
        int i9 = cursor.getInt(cursor.getColumnIndex(MetricsSQLiteCacheKt.METRICS_COUNT));
        double d9 = cursor.getDouble(cursor.getColumnIndex(MetricsSQLiteCacheKt.METRICS_SUM));
        long j9 = cursor.getLong(cursor.getColumnIndex(MetricsSQLiteCacheKt.METRICS_END_TIME));
        String string3 = cursor.getString(cursor.getColumnIndex(MetricsSQLiteCacheKt.METRICS_VALUE_ARRAY));
        JSONArray jSONArray = string3 != null ? UtilsKt.toJSONArray(string3) : null;
        Intrinsics.checkExpressionValueIsNotNull(name, "name");
        Intrinsics.checkExpressionValueIsNotNull(groupId, "groupId");
        Metrics metrics = new Metrics(name, groupId, i7, j, jSONObject, string2);
        metrics.restore(i9, d9, j9, jSONArray);
        return metrics;
    }

    @Override // com.bytedance.applog.aggregation.IMetricsCache
    public void clear() {
        this.openHelper.getWritableDatabase().delete("metrics", null, null);
        this.memCache.clear();
    }

    @Override // com.bytedance.applog.aggregation.IMetricsCache
    public Metrics get(String groupId) {
        Intrinsics.checkParameterIsNotNull(groupId, "groupId");
        Metrics metrics = this.memCache.get(groupId);
        if (metrics != null) {
            return metrics;
        }
        Cursor cursor = this.openHelper.getReadableDatabase().rawQuery("SELECT * FROM metrics WHERE group_id = ?", new String[]{groupId});
        if (!cursor.moveToNext()) {
            return metrics;
        }
        Intrinsics.checkExpressionValueIsNotNull(cursor, "cursor");
        Metrics metricsFillMetrics = fillMetrics(cursor);
        this.memCache.insert(groupId, metricsFillMetrics);
        return metricsFillMetrics;
    }

    @Override // com.bytedance.applog.aggregation.IMetricsCache
    public List<Metrics> getAll() {
        Cursor cursor = this.openHelper.getReadableDatabase().rawQuery("SELECT * FROM metrics", null);
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            Intrinsics.checkExpressionValueIsNotNull(cursor, "cursor");
            arrayList.add(fillMetrics(cursor));
        }
        return arrayList;
    }

    @Override // com.bytedance.applog.aggregation.IMetricsCache
    public List<Metrics> getByMetricsName(String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Cursor cursor = this.openHelper.getReadableDatabase().rawQuery("SELECT * FROM metrics WHERE name = ?", new String[]{name});
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            Intrinsics.checkExpressionValueIsNotNull(cursor, "cursor");
            arrayList.add(fillMetrics(cursor));
        }
        return arrayList;
    }

    @Override // com.bytedance.applog.aggregation.IMetricsCache
    public void insert(String groupId, Metrics metrics) {
        Intrinsics.checkParameterIsNotNull(groupId, "groupId");
        Intrinsics.checkParameterIsNotNull(metrics, "metrics");
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", metrics.getName());
        contentValues.put(MetricsSQLiteCacheKt.METRICS_GROUP_ID, metrics.getGroupId());
        contentValues.put(MetricsSQLiteCacheKt.METRICS_AGG_TYPES, Integer.valueOf(metrics.getAggregationTypes()));
        contentValues.put(MetricsSQLiteCacheKt.METRICS_START_TIME, Long.valueOf(metrics.getStartTime()));
        JSONObject params = metrics.getParams();
        contentValues.put(MetricsSQLiteCacheKt.METRICS_PARAMS, params != null ? params.toString() : null);
        contentValues.put("interval", metrics.getInterval());
        contentValues.put(MetricsSQLiteCacheKt.METRICS_COUNT, Integer.valueOf(metrics.getCount()));
        contentValues.put(MetricsSQLiteCacheKt.METRICS_SUM, Double.valueOf(metrics.getSum()));
        contentValues.put(MetricsSQLiteCacheKt.METRICS_END_TIME, Long.valueOf(metrics.getEndTime()));
        contentValues.put(MetricsSQLiteCacheKt.METRICS_VALUE_ARRAY, String.valueOf(metrics.getValues()));
        this.openHelper.getWritableDatabase().insert("metrics", null, contentValues);
        this.memCache.insert(groupId, metrics);
    }

    @Override // com.bytedance.applog.aggregation.IMetricsCache
    public void update(String groupId, Metrics metrics) {
        Intrinsics.checkParameterIsNotNull(groupId, "groupId");
        Intrinsics.checkParameterIsNotNull(metrics, "metrics");
        ContentValues contentValues = new ContentValues();
        contentValues.put(MetricsSQLiteCacheKt.METRICS_COUNT, Integer.valueOf(metrics.getCount()));
        contentValues.put(MetricsSQLiteCacheKt.METRICS_SUM, Double.valueOf(metrics.getSum()));
        contentValues.put(MetricsSQLiteCacheKt.METRICS_END_TIME, Long.valueOf(metrics.getEndTime()));
        contentValues.put(MetricsSQLiteCacheKt.METRICS_VALUE_ARRAY, String.valueOf(metrics.getValues()));
        this.openHelper.getWritableDatabase().update("metrics", contentValues, "group_id = ?", new String[]{groupId});
        this.memCache.update(groupId, metrics);
    }
}
