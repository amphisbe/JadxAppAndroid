package com.bytedance.applog.aggregation;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/bytedance/applog/aggregation/IMetricsCache;", "", "", "groupId", "Lcom/bytedance/applog/aggregation/Metrics;", "get", "(Ljava/lang/String;)Lcom/bytedance/applog/aggregation/Metrics;", "metrics", "LJ9/A;", "insert", "(Ljava/lang/String;Lcom/bytedance/applog/aggregation/Metrics;)V", "update", "", "getAll", "()Ljava/util/List;", "name", "getByMetricsName", "(Ljava/lang/String;)Ljava/util/List;", "clear", "()V", "aggregation_release"}, k = 1, mv = {1, 4, 0})
public interface IMetricsCache {
    void clear();

    Metrics get(String groupId);

    List<Metrics> getAll();

    List<Metrics> getByMetricsName(String name);

    void insert(String groupId, Metrics metrics);

    void update(String groupId, Metrics metrics);
}
