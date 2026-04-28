package com.bytedance.bdtracker;

import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class t implements b.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f17955a;

    public t(d4 d4Var) {
        this.f17955a = d4Var;
    }

    @Override // com.bytedance.bdtracker.b.f
    public t3 a() {
        d4 d4Var = (d4) this.f17955a.m21clone();
        JSONObject jSONObjectOptJSONObject = d4Var.h().optJSONObject(MetricsSQLiteCacheKt.METRICS_PARAMS);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        try {
            jSONObjectOptJSONObject.put("$page_duration", d4Var.f17500s);
        } catch (Throwable th) {
            LoggerImpl.global().error("JSON handle failed", th, new Object[0]);
        }
        a4 a4Var = new a4("$bav2b_page_leave");
        a4Var.a(0L);
        a4Var.f17974o = jSONObjectOptJSONObject;
        return a4Var;
    }
}
