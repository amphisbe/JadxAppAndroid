package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.i3;
import com.applovin.impl.i4;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bytedance.vodsetting.Module;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f14162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MaxAdFormat f14163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f14164i;
    private final Map j;
    private final Map k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final JSONArray f14165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Context f14166m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a.InterfaceC0025a f14167n;

    public j5(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, JSONArray jSONArray, Context context, com.applovin.impl.sdk.k kVar, a.InterfaceC0025a interfaceC0025a) {
        super("TaskFetchMediatedAd", kVar, str);
        this.f14162g = str;
        this.f14163h = maxAdFormat;
        this.f14164i = map;
        this.j = map2;
        this.k = map3;
        this.f14165l = jSONArray;
        this.f14166m = context;
        this.f14167n = interfaceC0025a;
    }

    private void c(JSONObject jSONObject) {
        JSONObject andResetCustomPostBodyData = this.f16225a.X().getAndResetCustomPostBodyData();
        if (andResetCustomPostBodyData == null || !a7.f(com.applovin.impl.sdk.k.o())) {
            return;
        }
        JsonUtils.putAll(jSONObject, andResetCustomPostBodyData);
    }

    private void d(JSONObject jSONObject) {
        if (((Boolean) this.f16225a.a(l4.f14539n4)).booleanValue()) {
            j3 j3VarY = this.f16225a.Y();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            h3 h3Var = h3.f14069c;
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) j3VarY.a(h3Var, i3.a.AD_UNIT_ID));
            JsonUtils.putJSONObject(jSONObject2, "arpau", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            JsonUtils.putAll(jSONObject4, (Map<String, ?>) j3VarY.a(h3Var, i3.a.AD_FORMAT));
            JsonUtils.putJSONObject(jSONObject2, "arpaf", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            JsonUtils.putAll(jSONObject5, (Map<String, ?>) j3VarY.a(h3.f14070d, i3.a.AD));
            JsonUtils.putJSONObject(jSONObject2, "ttdasipa_ms", jSONObject5);
            JsonUtils.putJSONObject(jSONObject, "mediation_stats", jSONObject2);
        }
    }

    private String e() {
        return b3.a(this.f16225a);
    }

    private String f() {
        return b3.b(this.f16225a);
    }

    private JSONObject g() throws JSONException {
        Map mapA = this.f16225a.B().a((Map) null, false, true);
        mapA.putAll(this.k);
        JSONObject jSONObject = new JSONObject(mapA);
        e(jSONObject);
        h(jSONObject);
        f(jSONObject);
        c(jSONObject);
        g(jSONObject);
        d(jSONObject);
        return jSONObject;
    }

    private Map h() {
        HashMap map = new HashMap(2);
        map.put("AppLovin-Ad-Unit-Id", this.f14162g);
        map.put("AppLovin-Ad-Format", this.f14163h.getLabel());
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Attempt", this.j.get("retry_attempt"), map);
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Delay-Sec", this.j.get("retry_delay_sec"), map);
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar = this.f16227c;
            String str = this.f16226b;
            StringBuilder sb2 = new StringBuilder("Fetching next ad for ");
            N.t(this.f14163h, sb2, " ad unit ");
            sb2.append(this.f14162g);
            oVar.a(str, sb2.toString());
        }
        e2.a();
        if (((Boolean) this.f16225a.a(l4.f14333J3)).booleanValue() && a7.j() && com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "User is connected to a VPN");
        }
        this.f16225a.P().a(y1.f16309S, this.f14163h, this.f14162g, (MaxError) null);
        if (((Boolean) this.f16225a.a(l4.f14539n4)).booleanValue()) {
            j3 j3VarY = this.f16225a.Y();
            h3 h3Var = h3.f14069c;
            j3VarY.a(h3Var, i3.a(this.f14162g));
            j3VarY.a(h3Var, i3.a(this.f14163h));
        }
        a7.a(this.f16225a, this.f16226b);
        try {
            JSONObject jSONObjectG = g();
            HashMap map = new HashMap();
            if (!((Boolean) this.f16225a.a(l4.f14451b5)).booleanValue() && !((Boolean) this.f16225a.a(l4.f14438Z4)).booleanValue()) {
                map.put("rid", UUID.randomUUID().toString());
            }
            if (!((Boolean) this.f16225a.a(l4.f14346L4)).booleanValue()) {
                map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f16225a.i0());
            }
            if (this.f16225a.s0().c()) {
                map.put("test_mode", "1");
            }
            List listB = this.f16225a.s0().b();
            String str2 = this.f16225a.n0().getExtraParameters().get("fan");
            if (listB != null && !listB.isEmpty()) {
                String strJoin = String.join(",", listB);
                map.put("filter_ad_network", strJoin);
                if (!this.f16225a.s0().c()) {
                    map.put("fhkZsVqYC7", "1");
                }
                if (this.f16225a.s0().d()) {
                    map.put("force_ad_network", strJoin);
                }
            } else if (StringUtils.isValidString(str2)) {
                map.put("filter_ad_network", str2);
            }
            a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f16225a).c("POST").a(h()).b(f()).a(e()).b(map).a(jSONObjectG).b(((Boolean) this.f16225a.a(g3.R7)).booleanValue()).a((Object) new JSONObject()).c(((Long) this.f16225a.a(g3.f13963P6)).intValue()).a(((Integer) this.f16225a.a(l4.f14362O2)).intValue()).b(((Long) this.f16225a.a(g3.f13962O6)).intValue()).a(i4.a.a(((Integer) this.f16225a.a(l4.f14384R4)).intValue())).f(true).a(), this.f16225a);
            aVar.c(g3.f13958M6);
            aVar.b(g3.f13960N6);
            this.f16225a.q0().a(aVar);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Unable to fetch ad for Ad Unit ID: " + this.f14162g, th);
            }
            a("", 0, th.getMessage());
        }
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, JSONObject jSONObject, int i7) {
            if (i7 == 200) {
                JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.f16431l.a());
                JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.f16431l.b());
                HashMap map = new HashMap(6);
                CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
                CollectionUtils.putStringIfValid(Module.ResponseKey.Code, String.valueOf(i7), map);
                CollectionUtils.putStringIfValid("ad_unit_id", j5.this.f14162g, map);
                CollectionUtils.putStringIfValid("ad_format", j5.this.f14163h.getLabel(), map);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.f16431l.a()), map);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(this.f16431l.b()), map);
                this.f16225a.P().d(y1.f16310T, map);
                j5.this.b(jSONObject);
                return;
            }
            j5.this.a(str, i7, (String) null);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            j5.this.a(str, i7, str2);
            this.f16225a.E().a("fetchMediatedAd", str, i7, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        try {
            AbstractC1110n0.c(jSONObject, this.f16225a);
            AbstractC1110n0.b(jSONObject, this.f16225a);
            AbstractC1110n0.a(jSONObject, this.f16225a);
            b3.f(jSONObject, this.f16225a);
            b3.d(jSONObject, this.f16225a);
            b3.e(jSONObject, this.f16225a);
            b3.g(jSONObject, this.f16225a);
            this.f16225a.m().a();
            MaxAdFormat fromString = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "ad_format", null));
            if (this.f14163h == fromString) {
                a(jSONObject);
                return;
            }
            if (fromString == null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "Mediated ad response is missing the ad format field for ad unit " + this.f14162g);
                }
                if (jSONObject.has(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS)) {
                    HashMap map = new HashMap(3);
                    CollectionUtils.putStringIfValid("details", "Missing ad format field", map);
                    CollectionUtils.putStringIfValid("ad_unit_id", this.f14162g, map);
                    CollectionUtils.putStringIfValid("mcode", JsonUtils.getString(jSONObject, "mcode", ""), map);
                    this.f16225a.E().a(y1.f16295E0, this.f16226b, map);
                }
                this.f14167n.onAdLoadFailed(this.f14162g, MaxAdapterError.NO_FILL);
                return;
            }
            String label = fromString.getLabel();
            String label2 = this.f14163h.getLabel();
            String str = "Incorrect format (" + label + ") loaded for (" + label2 + ") ad. Please verify if the ad unit ID (" + this.f14162g + ") is assigned to the correct ad format.";
            if (a7.a(this.f14163h, fromString)) {
                com.applovin.impl.sdk.o.j(this.f16226b, str);
                a(jSONObject);
                return;
            }
            g1.a(str, new Object[0]);
            com.applovin.impl.sdk.o.h(this.f16226b, str);
            this.f14167n.onAdLoadFailed(this.f14162g, new MaxAdapterError(MaxAdapterError.INVALID_CONFIGURATION, 0, str));
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("ad_unit_id", this.f14162g);
            CollectionUtils.putStringIfValid("name", label2, mapHashMap);
            CollectionUtils.putStringIfValid("details", label, mapHashMap);
            this.f16225a.E().a(y1.f16357w0, "incompatible_ad_format", mapHashMap);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Unable to process mediated ad response for ad unit " + this.f14162g, th);
            }
            throw new RuntimeException("Unable to process ad: " + th);
        }
    }

    private void e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_unit_id", this.f14162g);
        jSONObject2.put("ad_format", this.f14163h.getLabel());
        Map map = CollectionUtils.map(this.j);
        com.applovin.impl.sdk.p pVarA0 = this.f16225a.a0();
        CollectionUtils.putStringIfValid("previous_request_id", pVarA0.b(this.f14162g), map);
        CollectionUtils.putStringIfValid("previous_loaded_request_id", pVarA0.a(this.f14162g), map);
        p.a aVarC = pVarA0.c(this.f14162g);
        if (aVarC != null) {
            if (Boolean.parseBoolean(this.f16225a.n0().getExtraParameters().get("esc"))) {
                map.put("previous_winning_network", "APPLOVIN_NETWORK");
                map.put("previous_winning_network_name", "AppLovin");
            } else {
                map.put("previous_winning_network", aVarC.a());
                map.put("previous_winning_network_name", aVarC.c());
            }
            if (this.f16225a.R() != null) {
                Queue<q2> queueC = this.f16225a.R().c(this.f14162g);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (q2 q2Var : queueC) {
                    arrayList.add(q2Var.c());
                    arrayList2.add(q2Var.getNetworkName());
                }
                CollectionUtils.putStringIfValid("queued_ad_networks", String.join(",", arrayList), map);
                CollectionUtils.putStringIfValid("queued_ad_network_names", String.join(",", arrayList2), map);
            }
        }
        jSONObject2.put("extra_parameters", CollectionUtils.toJson(map));
        jSONObject.put("ad_info", jSONObject2);
    }

    private void f(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("disabled", new JSONArray(this.f16225a.T().a()));
            jSONObject2.put("installed", l3.b(this.f16225a));
            jSONObject2.put("initialized", this.f16225a.S().b());
            jSONObject2.put("initialized_classnames", new JSONArray((Collection) this.f16225a.S().a()));
            jSONObject2.put("loaded_classnames", new JSONArray(this.f16225a.T().c()));
            jSONObject2.put("failed_classnames", new JSONArray(this.f16225a.T().b()));
            jSONObject.put("adapters_info", jSONObject2);
        } catch (Exception e2) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Failed to populate adapter classNames", e2);
            }
            throw new RuntimeException("Failed to populate classNames: " + e2);
        }
    }

    private void a(JSONObject jSONObject) {
        t5 t5Var = new t5(this.f14162g, this.f14163h, this.f14164i, jSONObject, this.f14166m, this.f16225a, this.f14167n);
        long j = JsonUtils.getLong(jSONObject, "process_waterfall_delay_ms", -1L);
        if (j > 0) {
            this.f16225a.q0().a(t5Var, r5.b.MEDIATION, j, true);
        } else {
            this.f16225a.q0().a(t5Var);
        }
    }

    private void h(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = this.f14165l;
        if (jSONArray != null) {
            jSONObject.put("signal_data", jSONArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i7, String str2) {
        MaxErrorImpl maxErrorImpl;
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "Unable to fetch ad for ad unit " + this.f14162g + ": server returned " + i7);
        }
        if (i7 == -1009) {
            maxErrorImpl = new MaxErrorImpl(-1009, str2);
        } else if (i7 == -1001) {
            maxErrorImpl = new MaxErrorImpl(-1001, str2);
        } else if (StringUtils.isValidString(str2)) {
            maxErrorImpl = new MaxErrorImpl(-1000, str2);
        } else {
            maxErrorImpl = new MaxErrorImpl(-1);
        }
        HashMap map = new HashMap(5);
        CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
        CollectionUtils.putStringIfValid(Module.ResponseKey.Code, String.valueOf(i7), map);
        CollectionUtils.putStringIfValid("error_message", str2, map);
        CollectionUtils.putStringIfValid("ad_unit_id", this.f14162g, map);
        CollectionUtils.putStringIfValid("ad_format", this.f14163h.getLabel(), map);
        this.f16225a.P().d(y1.f16311U, map);
        l2.a(this.f14167n, this.f14162g, maxErrorImpl);
    }

    private void g(JSONObject jSONObject) {
        JsonUtils.putObject(jSONObject, "sdk_extra_parameters", new JSONObject(this.f16225a.n0().getExtraParameters()));
    }
}
