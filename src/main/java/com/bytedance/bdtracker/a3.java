package com.bytedance.bdtracker;

import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.q2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a3 implements b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17397a;

    public a3(long j) {
        this.f17397a = j;
    }

    @Override // com.bytedance.bdtracker.q2
    public void a(JSONObject params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        l0.b.a((b3) this, params);
    }

    @Override // com.bytedance.bdtracker.q2
    public String b() {
        return "sdk_init";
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
        return this.f17397a;
    }

    @Override // com.bytedance.bdtracker.p2
    public List<String> a() {
        return l0.b.a();
    }
}
