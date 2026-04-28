package com.bytedance.bdtracker;

import com.bytedance.applog.Level;
import com.bytedance.bdtracker.l0;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends c0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public JSONObject f17390h;

    public a0(e0 e0Var) {
        super(e0Var);
        this.f17389g = 0L;
        this.f17390h = null;
    }

    public synchronized JSONObject a(int i7) {
        boolean z3;
        f3 f3Var;
        JSONObject jSONObjectA;
        e0 e0Var = this.f17427e;
        q1 q1Var = e0Var.f17525e;
        s1 s1Var = e0Var.f17529i;
        if (s1Var.h() != 0 && s1Var.e() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = this.f17390h;
            if (jSONObject != null && jCurrentTimeMillis - this.f17389g < this.f17427e.f17521a) {
                return jSONObject;
            }
            this.f17389g = jCurrentTimeMillis;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("header", s1Var.e());
                jSONObject2.put("magic_tag", "ss_app_log");
                jSONObject2.put("_gen_time", jCurrentTimeMillis);
                o4.a(this.f17428f, jSONObject2);
            } catch (Throwable th) {
                this.f17428f.f17455D.error(2, "Set header failed", th, new Object[0]);
            }
            String strA = this.f17428f.j.a(s1Var.e(), this.f17427e.e().getAbUri(), true, Level.L1);
            o3 o3Var = this.f17428f.k;
            String strA2 = o3.a(strA, o4.f17859b);
            o3Var.f17848b.f17455D.debug(11, "Start to get ab config to uri:{} with request:{}...", strA2, jSONObject2);
            try {
                String strA3 = o3Var.a(jSONObject2, strA2, o3Var.a(), i7);
                o3Var.f17848b.f17455D.debug(11, "Get ab config with response:{}", strA3);
                jSONObjectA = o3Var.a(strA3);
            } finally {
                if (z3) {
                }
            }
            JSONObject jSONObjectOptJSONObject = (jSONObjectA == null || !"success".equals(jSONObjectA.optString(PglCryptUtils.KEY_MESSAGE, ""))) ? null : jSONObjectA.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                this.f17390h = jSONObjectOptJSONObject;
                JSONObject jSONObjectA2 = q1Var.a();
                boolean z7 = !(jSONObjectA2 != null ? jSONObjectA2.toString().equals(jSONObjectOptJSONObject.toString()) : l0.b.b((Object) jSONObjectA2, (Object) jSONObjectOptJSONObject));
                this.f17428f.f17455D.debug(2, "getAbConfig changed:{}", Boolean.valueOf(z7));
                s1Var.a(jSONObjectOptJSONObject);
                e1 e1Var = this.f17428f.f17482y;
                if (e1Var != null) {
                    e1Var.onRemoteAbConfigGet(z7, jSONObjectOptJSONObject);
                }
                return jSONObjectOptJSONObject;
            }
        }
        return null;
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean c() {
        try {
            return a(60000) != null;
        } catch (Throwable th) {
            this.f17428f.f17455D.error(2, "Do fetch config failed", th, new Object[0]);
            return false;
        }
    }

    @Override // com.bytedance.bdtracker.c0
    public String d() {
        return "AbConfigure";
    }

    @Override // com.bytedance.bdtracker.c0
    public long[] e() {
        return h0.f17583h;
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean f() {
        return true;
    }

    @Override // com.bytedance.bdtracker.c0
    public long g() {
        long j = this.f17427e.f17525e.f17884f.getLong("abtest_fetch_interval", 0L);
        return j < TTAdConstant.AD_MAX_EVENT_TIME ? TTAdConstant.AD_MAX_EVENT_TIME : j;
    }
}
