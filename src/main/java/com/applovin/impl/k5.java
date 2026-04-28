package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.AbstractC1122u;
import com.applovin.impl.C1108m0;
import com.applovin.impl.i4;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C1108m0.e f14227g;

    public k5(C1108m0.e eVar, com.applovin.impl.sdk.k kVar) {
        super("TaskFetchMediationDebuggerInfo", kVar, true);
        this.f14227g = eVar;
    }

    public Map e() {
        HashMap map = new HashMap();
        map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, AppLovinSdk.VERSION);
        if (!((Boolean) this.f16225a.a(l4.f14346L4)).booleanValue()) {
            map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f16225a.i0());
        }
        Map mapD = this.f16225a.B().D();
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, String.valueOf(mapD.get(CampaignEx.JSON_KEY_PACKAGE_NAME)));
        map.put("app_version", String.valueOf(mapD.get("app_version")));
        Map mapL = this.f16225a.B().L();
        map.put("platform", String.valueOf(mapL.get("platform")));
        map.put("os", String.valueOf(mapL.get("os")));
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map mapE = e();
        JSONObject jSONObjectA = a(a());
        if (((Boolean) this.f16225a.a(l4.c5)).booleanValue() || ((Boolean) this.f16225a.a(l4.f14438Z4)).booleanValue()) {
            JsonUtils.putAll(jSONObjectA, (Map<String, ?>) mapE);
            mapE = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f16225a).c("POST").b(b3.i(this.f16225a)).a(b3.h(this.f16225a)).b(mapE).a(jSONObjectA).a((Object) new JSONObject()).c(((Long) this.f16225a.a(g3.f13965Q6)).intValue()).a(i4.a.a(((Integer) this.f16225a.a(l4.f14391S4)).intValue())).a(), this.f16225a, d());
        aVar.c(g3.f13958M6);
        aVar.b(g3.f13960N6);
        this.f16225a.q0().a(aVar);
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z3) {
            super(aVar, kVar, z3);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, JSONObject jSONObject, int i7) {
            k5.this.f14227g.a(str, jSONObject, i7);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            k5.this.f14227g.a(str, i7, str2, jSONObject);
        }
    }

    private JSONObject a(Context context) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid(jSONObject, "installed_mediation_adapters", l3.b(this.f16225a));
        JsonUtils.putBoolean(jSONObject, "is_tablet", AppLovinSdkUtils.isTablet(context));
        AbstractC1122u.a aVarF = this.f16225a.B().f();
        JsonUtils.putStringIfValid(jSONObject, "dnt_code", aVarF.b().b());
        JsonUtils.putStringIfValid(jSONObject, "idfa", aVarF.a());
        Map mapK0 = this.f16225a.k0();
        if (!CollectionUtils.isEmpty(mapK0)) {
            JsonUtils.putJSONObject(jSONObject, "segments", new JSONObject(mapK0));
        }
        return jSONObject;
    }
}
