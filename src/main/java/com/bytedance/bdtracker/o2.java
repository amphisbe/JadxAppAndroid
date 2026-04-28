package com.bytedance.bdtracker;

import android.text.TextUtils;
import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.q2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class o2 implements b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17843a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17845c;

    public o2(String str, long j) {
        this.f17844b = str;
        this.f17845c = j;
    }

    @Override // com.bytedance.bdtracker.q2
    public void a(JSONObject params) throws JSONException {
        Intrinsics.checkParameterIsNotNull(params, "params");
        params.put("api_name", this.f17844b);
        params.put("api_time", this.f17845c);
    }

    @Override // com.bytedance.bdtracker.q2
    public String b() {
        return "api_usage";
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
        return "sdk_usage";
    }

    @Override // com.bytedance.bdtracker.p2
    public List<Number> f() {
        return l0.b.d();
    }

    @Override // com.bytedance.bdtracker.q2
    public Object g() {
        return Long.valueOf(h());
    }

    public long h() {
        return this.f17843a;
    }

    @Override // com.bytedance.bdtracker.p2
    public List<String> a() {
        return TextUtils.isEmpty(this.f17844b) ? l0.b.a() : K9.p.f0("metrics_category", "metrics_name", "api_name");
    }
}
