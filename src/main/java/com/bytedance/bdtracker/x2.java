package com.bytedance.bdtracker;

import com.adjust.sdk.Constants;
import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.q2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class x2 implements b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18063a;

    public x2(long j) {
        this.f18063a = j;
    }

    @Override // com.bytedance.bdtracker.q2
    public void a(JSONObject params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        l0.b.a((b3) this, params);
    }

    @Override // com.bytedance.bdtracker.q2
    public String b() {
        return "db_delay_interval";
    }

    @Override // com.bytedance.bdtracker.p2
    public int c() {
        return 23;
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
    public List<Integer> f() {
        return K9.p.f0(0, 1000, 10000, 60000, 300000, 1200000, Integer.valueOf(Constants.ONE_HOUR), 21600000);
    }

    @Override // com.bytedance.bdtracker.q2
    public Object g() {
        return Long.valueOf(h());
    }

    public long h() {
        return this.f18063a;
    }

    @Override // com.bytedance.bdtracker.p2
    public List<String> a() {
        return l0.b.a();
    }
}
