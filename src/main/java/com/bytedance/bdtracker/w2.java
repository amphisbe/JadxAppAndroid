package com.bytedance.bdtracker;

import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.q2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class w2 implements r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f18043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18044c = 1;

    @Override // com.bytedance.bdtracker.q2
    public void a(JSONObject params) throws JSONException {
        Intrinsics.checkParameterIsNotNull(params, "params");
        params.put("api_name", this.f18042a);
        params.put("api_time", this.f18043b);
    }

    @Override // com.bytedance.bdtracker.q2
    public String b() {
        return "api_call";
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
        return "data_statistics";
    }

    @Override // com.bytedance.bdtracker.p2
    public List<Number> f() {
        return l0.b.d();
    }

    @Override // com.bytedance.bdtracker.q2
    public Object g() {
        return Integer.valueOf(this.f18044c);
    }

    @Override // com.bytedance.bdtracker.p2
    public List<String> a() {
        return l0.b.a();
    }
}
