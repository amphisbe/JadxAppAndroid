package com.applovin.impl;

import com.applovin.impl.C1108m0;
import com.applovin.impl.i4;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class e6 extends w4 {
    public e6(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    public abstract void a(JSONObject jSONObject);

    public void a(JSONObject jSONObject, C1108m0.e eVar) {
        Map mapC = AbstractC1110n0.c(this.f16225a);
        if (((Boolean) this.f16225a.a(l4.f14488g5)).booleanValue() || ((Boolean) this.f16225a.a(l4.f14438Z4)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) mapC);
            mapC = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f16225a).b(AbstractC1110n0.b(f(), this.f16225a)).a(AbstractC1110n0.a(f(), this.f16225a)).b(mapC).a(jSONObject).c("POST").b(((Boolean) this.f16225a.a(l4.f14556p5)).booleanValue()).a((Object) new JSONObject()).a(g()).a(i4.a.a(((Integer) this.f16225a.a(l4.f14432Y4)).intValue())).a(), this.f16225a, eVar);
        aVar.c(l4.f14567r0);
        aVar.b(l4.f14575s0);
        this.f16225a.q0().a(aVar);
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        String strE = this.f16225a.w0().e();
        if (((Boolean) this.f16225a.a(l4.f14570r3)).booleanValue() && StringUtils.isValidString(strE)) {
            JsonUtils.putString(jSONObject, "cuid", strE);
        }
        if (((Boolean) this.f16225a.a(l4.f14584t3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.f16225a.v());
        }
        if (((Boolean) this.f16225a.a(l4.f14600v3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.f16225a.h0());
        }
        a(jSONObject);
        return jSONObject;
    }

    public abstract String f();

    public abstract int g();

    public class a extends z5 {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1108m0.e f13904m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, C1108m0.e eVar) {
            super(aVar, kVar);
            this.f13904m = eVar;
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, JSONObject jSONObject, int i7) {
            this.f13904m.a(str, jSONObject, i7);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            this.f13904m.a(str, i7, str2, jSONObject);
        }
    }

    public void a(int i7) {
        AbstractC1110n0.a(i7, this.f16225a);
    }
}
