package com.applovin.impl;

import com.applovin.impl.i4;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class x4 extends w4 {
    public x4(com.applovin.impl.sdk.k kVar) {
        super("TaskApiSubmitData", kVar);
    }

    private void b(JSONObject jSONObject) {
        com.applovin.impl.sdk.l lVarB = this.f16225a.B();
        Map mapN = lVarB.n();
        a7.a("platform", "type", mapN);
        a7.a("api_level", TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, mapN);
        JsonUtils.putObject(jSONObject, "device_info", new JSONObject(mapN));
        Map mapD = lVarB.D();
        a7.a(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "applovin_sdk_version", mapD);
        a7.a("ia", "installed_at", mapD);
        JsonUtils.putObject(jSONObject, "app_info", new JSONObject(mapD));
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.d(this.f16226b, "Submitting user data...");
        }
        Map mapC = AbstractC1110n0.c(this.f16225a);
        JSONObject jSONObject = new JSONObject();
        b(jSONObject);
        if (((Boolean) this.f16225a.a(l4.f5)).booleanValue() || ((Boolean) this.f16225a.a(l4.f14438Z4)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) mapC);
            mapC = null;
        }
        a(mapC, jSONObject);
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, JSONObject jSONObject, int i7) {
            x4.this.a(jSONObject);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            AbstractC1110n0.a(i7, this.f16225a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(Z1.a.u("results", jSONObject), 0, new JSONObject());
        this.f16225a.o0().a(l4.f14475f, JsonUtils.getString(jSONObject2, "device_id", ""));
        this.f16225a.o0().a(l4.j, JsonUtils.getString(jSONObject2, "device_token", ""));
        AbstractC1110n0.a(jSONObject2, this.f16225a);
    }

    private void a(Map map, JSONObject jSONObject) {
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f16225a).b(AbstractC1110n0.b("2.0/device", this.f16225a)).a(AbstractC1110n0.a("2.0/device", this.f16225a)).b(map).a(jSONObject).c("POST").b(((Boolean) this.f16225a.a(l4.f14532m5)).booleanValue()).a((Object) new JSONObject()).a(((Integer) this.f16225a.a(l4.R2)).intValue()).a(i4.a.a(((Integer) this.f16225a.a(l4.f14425X4)).intValue())).a(), this.f16225a);
        aVar.c(l4.f14567r0);
        aVar.b(l4.f14575s0);
        this.f16225a.q0().a(aVar);
    }
}
