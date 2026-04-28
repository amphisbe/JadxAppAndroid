package com.bytedance.bdtracker;

import android.text.TextUtils;
import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.q2;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class z2 implements r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f18085a;

    public z2(Throwable throwable) {
        Intrinsics.checkParameterIsNotNull(throwable, "throwable");
        this.f18085a = throwable;
    }

    @Override // com.bytedance.bdtracker.q2
    public void a(JSONObject params) throws JSONException {
        Intrinsics.checkParameterIsNotNull(params, "params");
        StringWriter stringWriter = new StringWriter();
        this.f18085a.printStackTrace(new PrintWriter(stringWriter));
        String message = this.f18085a.getMessage();
        if (message == null) {
            message = "unknown";
        }
        params.put("err_underlying_code", message);
        params.put("err_message", stringWriter.toString());
    }

    @Override // com.bytedance.bdtracker.q2
    public String b() {
        return "sdk_exception";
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
        return 1;
    }

    @Override // com.bytedance.bdtracker.p2
    public List<String> a() {
        return TextUtils.isEmpty(this.f18085a.getMessage()) ? l0.b.a() : K9.p.f0("metrics_category", "metrics_name", "err_underlying_code");
    }
}
