package com.bytedance.bdtracker;

import androidx.core.app.NotificationCompat;
import com.bytedance.applog.monitor.MonitorSampling;
import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.q2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class u2 implements v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17982a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17985d;

    public u2(long j, String str, long j9) {
        this.f17983b = j;
        this.f17984c = str;
        this.f17985d = j9;
    }

    @Override // com.bytedance.bdtracker.p2
    public List<String> a() {
        return this.f17982a == -1 ? K9.p.f0("metrics_category", "metrics_name", "dims_0", "launch_id", "process_id") : K9.p.f0("metrics_category", "metrics_name", "dims_0", "launch_id", "process_id", "err_code");
    }

    @Override // com.bytedance.bdtracker.q2
    public String b() {
        return "event_process";
    }

    @Override // com.bytedance.bdtracker.p2
    public int c() {
        return 7;
    }

    @Override // com.bytedance.bdtracker.q2
    public JSONObject d() {
        return q2.a.a(this);
    }

    @Override // com.bytedance.bdtracker.q2
    public String e() {
        return NotificationCompat.CATEGORY_EVENT;
    }

    @Override // com.bytedance.bdtracker.p2
    public List<Number> f() {
        return l0.b.d();
    }

    @Override // com.bytedance.bdtracker.q2
    public Object g() {
        return Long.valueOf(this.f17985d);
    }

    @Override // com.bytedance.bdtracker.q2
    public void a(JSONObject params) throws JSONException {
        Intrinsics.checkParameterIsNotNull(params, "params");
        params.put("dims_0", this.f17983b);
        params.put("process_id", this.f17984c);
        params.put("launch_id", MonitorSampling.INSTANCE.getGlobalColdLaunchId$agent_liteGlobalRelease());
        if (this.f17983b == 13) {
            params.put("err_code", this.f17982a);
        }
    }
}
