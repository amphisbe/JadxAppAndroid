package com.applovin.impl;

import android.app.ActivityManager;
import android.net.Uri;
import android.os.SystemClock;
import com.applovin.impl.AbstractC1122u;
import com.applovin.impl.i4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bytedance.vodsetting.Module;
import com.google.android.gms.security.ProviderInstaller;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.vungle.ads.internal.model.Cookie;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h5 extends w4 {
    private static final AtomicBoolean j = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f14072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f14073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f14074i;

    public interface b {
        void a(JSONObject jSONObject);
    }

    public class c extends w4 {
        public c(com.applovin.impl.sdk.k kVar) {
            super("TaskTimeoutFetchBasicSettings", kVar, true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h5.this.f14074i != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "Timing out fetch basic settings...");
                }
                h5.this.a(new JSONObject());
            }
        }
    }

    public h5(int i7, com.applovin.impl.sdk.k kVar, b bVar) {
        super("TaskFetchBasicSettings", kVar, true);
        this.f14073h = new Object();
        this.f14072g = i7;
        this.f14074i = bVar;
    }

    private HashMap b(String str) {
        return a(str, 0L, 0, null, null);
    }

    private String f() {
        return AbstractC1110n0.a((String) this.f16225a.a(l4.f14543o0), "5.0/i", b());
    }

    private String g() {
        return AbstractC1110n0.a((String) this.f16225a.a(l4.f14535n0), "5.0/i", b());
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.applovin.impl.sdk.k kVar = this.f16225a;
            l4 l4Var = l4.f14438Z4;
            if (((Boolean) kVar.a(l4Var)).booleanValue() || ((Boolean) this.f16225a.a(l4Var)).booleanValue()) {
                jSONObject.put("rid", UUID.randomUUID().toString());
            }
            jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, AppLovinSdk.VERSION);
            JsonUtils.putStringIfValid(jSONObject, "ad_review_sdk_version", C1099i.b());
            jSONObject.put("init_count", this.f14072g);
            jSONObject.put("server_installed_at", this.f16225a.a(l4.f14542o));
            if (this.f16225a.C0()) {
                jSONObject.put("first_install", true);
            }
            if (!this.f16225a.z0()) {
                jSONObject.put("first_install_v2", true);
            }
            JsonUtils.putStringIfValid(jSONObject, "process_name", a7.b(a()));
            JsonUtils.putBooleanIfValid(jSONObject, "is_main_process", a7.g(a()));
            JsonUtils.putStringIfValid(jSONObject, "plugin_version", (String) this.f16225a.a(l4.f14272B3));
            JsonUtils.putStringIfValid(jSONObject, "mediation_provider", this.f16225a.V());
            JsonUtils.putStringIfValid(jSONObject, "mediation_provider_v2", this.f16225a.D());
            jSONObject.put("installed_mediation_adapters", l3.b(this.f16225a));
            Map mapD = this.f16225a.B().D();
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, mapD.get(CampaignEx.JSON_KEY_PACKAGE_NAME));
            jSONObject.put("app_version", mapD.get("app_version"));
            jSONObject.put("debug", mapD.get("debug"));
            jSONObject.put("tg", mapD.get("tg"));
            jSONObject.put("target_sdk", mapD.get("target_sdk"));
            jSONObject.put("session_id", mapD.get("session_id"));
            List<String> adUnitIds = this.f16225a.K() != null ? this.f16225a.K().getAdUnitIds() : null;
            if (adUnitIds != null && adUnitIds.size() > 0) {
                List<String> listRemoveTrimmedEmptyStrings = CollectionUtils.removeTrimmedEmptyStrings(adUnitIds);
                jSONObject.put("ad_unit_ids", CollectionUtils.implode(listRemoveTrimmedEmptyStrings, listRemoveTrimmedEmptyStrings.size()));
            }
            jSONObject.put("IABTCF_TCString", mapD.get("IABTCF_TCString"));
            jSONObject.put(Cookie.IABTCF_GDPR_APPLIES, mapD.get(Cookie.IABTCF_GDPR_APPLIES));
            Object obj = mapD.get("IABTCF_AddtlConsent");
            if (obj instanceof String) {
                JsonUtils.putStringIfValid(jSONObject, "IABTCF_AddtlConsent", (String) obj);
            }
            jSONObject.put("consent_flow_info", this.f16225a.y().b());
            Map mapL = this.f16225a.B().L();
            jSONObject.put("platform", mapL.get("platform"));
            jSONObject.put("os", mapL.get("os"));
            jSONObject.put("locale", mapL.get("locale"));
            jSONObject.put("brand", mapL.get("brand"));
            jSONObject.put("brand_name", mapL.get("brand_name"));
            jSONObject.put("hardware", mapL.get("hardware"));
            jSONObject.put("model", mapL.get("model"));
            jSONObject.put("revision", mapL.get("revision"));
            jSONObject.put("is_tablet", mapL.get("is_tablet"));
            jSONObject.put("screen_size_in", mapL.get("screen_size_in"));
            jSONObject.put("supported_abis", mapL.get("supported_abis"));
            Object obj2 = mapL.get("video_decoders");
            if (obj2 != null) {
                jSONObject.put("video_decoders", obj2);
            }
            if (((Boolean) this.f16225a.a(l4.f14352M3)).booleanValue()) {
                jSONObject.put("mtl", this.f16225a.m0().getLastTrimMemoryLevel());
            }
            try {
                ActivityManager activityManager = (ActivityManager) com.applovin.impl.sdk.k.o().getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager != null) {
                    activityManager.getMemoryInfo(memoryInfo);
                    jSONObject.put("fm", memoryInfo.availMem);
                    jSONObject.put("tm", memoryInfo.totalMem);
                    jSONObject.put("lmt", memoryInfo.threshold);
                    jSONObject.put("lm", memoryInfo.lowMemory);
                }
            } catch (Throwable unused) {
            }
            AbstractC1122u.a aVarF = this.f16225a.B().f();
            jSONObject.put("dnt", aVarF.c());
            jSONObject.put("dnt_code", aVarF.b().b());
            Boolean boolB = AbstractC1106l0.c().b(a());
            if (((Boolean) this.f16225a.a(l4.f14608w3)).booleanValue() && StringUtils.isValidString(aVarF.a()) && !Boolean.TRUE.equals(boolB)) {
                jSONObject.put("idfa", aVarF.a());
            }
            l.b bVarE = this.f16225a.B().E();
            if (((Boolean) this.f16225a.a(l4.f14554p3)).booleanValue() && bVarE != null && !Boolean.TRUE.equals(boolB)) {
                jSONObject.put("idfv", bVarE.f15784a);
                jSONObject.put("idfv_scope", bVarE.f15785b);
            }
            if (((Boolean) this.f16225a.a(l4.s3)).booleanValue()) {
                jSONObject.put("compass_random_token", this.f16225a.v());
            }
            if (((Boolean) this.f16225a.a(l4.f14592u3)).booleanValue()) {
                jSONObject.put("applovin_random_token", this.f16225a.h0());
            }
            if (((Boolean) this.f16225a.a(l4.f14623y3)).booleanValue()) {
                JsonUtils.putStringIfValid(jSONObject, "art", this.f16225a.s());
            }
            JsonUtils.putStringIfValid(jSONObject, "eventid", this.f16225a.F());
            if (this.f16225a.s0().c()) {
                jSONObject.put("test_mode", true);
            }
            List listB = this.f16225a.s0().b();
            if (listB != null && !listB.isEmpty()) {
                jSONObject.put("test_mode_networks", listB);
            }
            jSONObject.put("sdk_extra_parameters", new JSONObject(this.f16225a.n0().getExtraParameters()));
            Map mapK0 = this.f16225a.k0();
            if (!CollectionUtils.isEmpty(mapK0)) {
                jSONObject.put("segments", new JSONObject(mapK0));
            }
            if (this.f14072g > 1) {
                ArrayService arrayServiceP = this.f16225a.p();
                if (arrayServiceP.getIsDirectDownloadEnabled() != null) {
                    jSONObject.put("ah_dd_enabled", arrayServiceP.getIsDirectDownloadEnabled());
                }
                jSONObject.put("ah_sdk_version_code", arrayServiceP.getAppHubVersionCode());
                jSONObject.put("ah_random_user_token", StringUtils.emptyIfNull(arrayServiceP.getRandomUserToken()));
                jSONObject.put("ah_sdk_package_name", StringUtils.emptyIfNull(arrayServiceP.getAppHubPackageName()));
            }
        } catch (JSONException e2) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Failed to create JSON body", e2);
            }
            this.f16225a.E().a(this.f16226b, "createJSONBody", e2);
        }
        return jSONObject;
    }

    public Map h() {
        HashMap map = new HashMap();
        if (!((Boolean) this.f16225a.a(l4.f14444a5)).booleanValue() && !((Boolean) this.f16225a.a(l4.f14438Z4)).booleanValue()) {
            map.put("rid", UUID.randomUUID().toString());
        }
        if (!((Boolean) this.f16225a.a(l4.f14346L4)).booleanValue()) {
            map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f16225a.i0());
        }
        CollectionUtils.putStringIfValid("connectEventKey", this.f16225a.r(), map);
        Boolean boolB = AbstractC1106l0.b().b(a());
        if (boolB != null) {
            map.put("huc", boolB.toString());
        }
        Boolean boolB2 = AbstractC1106l0.c().b(a());
        if (boolB2 != null) {
            map.put("aru", boolB2.toString());
        }
        Boolean boolB3 = AbstractC1106l0.a().b(a());
        if (boolB3 != null) {
            map.put("dns", boolB3.toString());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!AbstractC1104k0.i() && j.compareAndSet(false, true)) {
            try {
                ProviderInstaller.installIfNeeded(com.applovin.impl.sdk.k.o());
            } catch (Throwable th) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.a(this.f16226b, "Cannot update security provider", th);
                }
            }
        }
        this.f16225a.v0().d(y1.f16325f, b(g()));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map mapH = h();
        a.C0033a c0033aB = com.applovin.impl.sdk.network.a.a(this.f16225a).b(g()).a(f()).b(mapH).a(e()).b(((Boolean) this.f16225a.a(l4.f14525l5)).booleanValue()).c("POST").a((Object) new JSONObject()).a(((Integer) this.f16225a.a(l4.f14402U2)).intValue()).b(((Integer) this.f16225a.a(l4.f14423X2)).intValue());
        com.applovin.impl.sdk.k kVar = this.f16225a;
        l4 l4Var = l4.f14395T2;
        com.applovin.impl.sdk.network.a aVarA = c0033aB.c(((Integer) kVar.a(l4Var)).intValue()).e(((Boolean) this.f16225a.a(l4.f14486g3)).booleanValue()).a(i4.a.a(((Integer) this.f16225a.a(l4.f14378Q4)).intValue())).f(true).a();
        this.f16225a.q0().a(new c(this.f16225a), r5.b.TIMEOUT, ((long) ((Integer) this.f16225a.a(l4Var)).intValue()) + 250);
        a aVar = new a(aVarA, this.f16225a, d(), jElapsedRealtime);
        aVar.c(l4.f14535n0);
        aVar.b(l4.f14543o0);
        this.f16225a.q0().a(aVar);
    }

    public class a extends z5 {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f14075m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z3, long j) {
            super(aVar, kVar, z3);
            this.f14075m = j;
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, JSONObject jSONObject, int i7) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f14075m;
            h5.this.a(jSONObject);
            this.f16225a.v0().d(y1.f16327g, h5.this.a(str, jElapsedRealtime, i7, jSONObject, null));
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Unable to fetch basic SDK settings: server returned " + i7);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f14075m;
            h5.this.a(jSONObject != null ? jSONObject : new JSONObject());
            this.f16225a.v0().d(y1.f16329h, h5.this.a(str, jElapsedRealtime, i7, jSONObject, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap a(String str, long j9, int i7, JSONObject jSONObject, String str2) {
        Uri uriBuild = Uri.parse(str).buildUpon().clearQuery().build();
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, "domain", uriBuild.getHost());
        if (jSONObject != null) {
            JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "auto_init_adapters", null);
            if (jSONArray != null) {
                JsonUtils.putInt(jSONObject2, "signal_provider_count", jSONArray.length());
            }
            if (jSONArray2 != null) {
                JsonUtils.putInt(jSONObject2, "auto_init_adapter_count", jSONArray2.length());
            }
        }
        HashMap map = new HashMap();
        map.put("attempt_number", Integer.toString(this.f14072g));
        map.put("error_message", str2);
        map.put("url", uriBuild.toString());
        map.put("details", jSONObject2.toString());
        map.put("duration_ms", Long.toString(j9));
        map.put(Module.ResponseKey.Code, Integer.toString(i7));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        b bVar;
        synchronized (this.f14073h) {
            bVar = this.f14074i;
            this.f14074i = null;
        }
        if (bVar != null) {
            bVar.a(jSONObject);
        }
    }
}
