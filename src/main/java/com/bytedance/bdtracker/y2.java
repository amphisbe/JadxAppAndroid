package com.bytedance.bdtracker;

import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.q2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class y2 implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f18073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18076e;

    @Override // com.bytedance.bdtracker.q2
    public void a(JSONObject params) throws JSONException {
        Intrinsics.checkParameterIsNotNull(params, "params");
        if (this.f18074c != null) {
            params.put("err_code", 2003);
            params.put("err_message", this.f18074c);
            params.put("err_underlying_code", this.f18073b);
        }
        params.put("dim_success", this.f18072a);
    }

    @Override // com.bytedance.bdtracker.q2
    public String b() {
        String strSubstring = this.f18075d;
        if (strSubstring != null) {
            if (mb.u.F(strSubstring, "?", false)) {
                strSubstring = strSubstring.substring(0, mb.u.P(strSubstring, "?", 0, false, 6));
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
            if (strSubstring != null) {
                return strSubstring;
            }
        }
        return "";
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
        return "network_service";
    }

    @Override // com.bytedance.bdtracker.p2
    public List<Integer> f() {
        return K9.p.f0(0, 500, 1000, 1500, 2000, 2500, 5000);
    }

    @Override // com.bytedance.bdtracker.q2
    public Object g() {
        return Long.valueOf(this.f18076e);
    }

    @Override // com.bytedance.bdtracker.p2
    public List<String> a() {
        return this.f18073b == null ? l0.b.a() : K9.p.f0("metrics_category", "metrics_name", "err_underlying_code");
    }
}
