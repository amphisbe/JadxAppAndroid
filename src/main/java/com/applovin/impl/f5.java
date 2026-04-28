package com.applovin.impl;

import com.applovin.impl.i4;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bytedance.vodsetting.Module;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class f5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final C1120t f13932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f13933h;

    public f5(C1120t c1120t, String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
        this.f13932g = c1120t;
        this.f13933h = kVar.b();
    }

    private Map g() {
        HashMap map = new HashMap(3);
        map.put("AppLovin-Zone-Id", this.f13932g.e());
        if (this.f13932g.f() != null) {
            map.put("AppLovin-Ad-Size", this.f13932g.f().getLabel());
        }
        if (this.f13932g.g() != null) {
            map.put("AppLovin-Ad-Type", this.f13932g.g().getLabel());
        }
        return map;
    }

    public abstract w4 a(JSONObject jSONObject);

    public void a(int i7, String str) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "Unable to fetch " + this.f13932g + " ad: server returned " + i7);
        }
        this.f16225a.g().a(y1.f16336m, this.f13932g, new AppLovinError(i7, str));
    }

    public void b(JSONObject jSONObject) {
        AbstractC1110n0.c(jSONObject, this.f16225a);
        AbstractC1110n0.b(jSONObject, this.f16225a);
        AbstractC1110n0.a(jSONObject, this.f16225a);
        C1120t.a(jSONObject);
        this.f16225a.q0().a(a(jSONObject));
    }

    public abstract String e();

    public abstract String f();

    public Map h() {
        HashMap map = new HashMap(4);
        map.put("zone_id", this.f13932g.e());
        if (this.f13932g.f() != null) {
            map.put("size", this.f13932g.f().getLabel());
        }
        if (this.f13932g.g() != null) {
            map.put("require", this.f13932g.g().getLabel());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4.a aVarA;
        Map map;
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Fetching next ad of zone: " + this.f13932g);
        }
        if (((Boolean) this.f16225a.a(l4.f14333J3)).booleanValue() && a7.j() && com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "User is connected to a VPN");
        }
        a7.a(this.f16225a, this.f16226b);
        this.f16225a.g().a(y1.k, this.f13932g, (AppLovinError) null);
        try {
            JSONObject andResetCustomPostBody = this.f16225a.k().getAndResetCustomPostBody();
            String str = "POST";
            if (((Boolean) this.f16225a.a(l4.Z2)).booleanValue()) {
                aVarA = i4.a.a(((Integer) this.f16225a.a(l4.f14397T4)).intValue());
                JSONObject jSONObject = new JSONObject(this.f16225a.B().a(h(), false, true));
                HashMap map2 = new HashMap();
                if (!((Boolean) this.f16225a.a(l4.f14466d5)).booleanValue() && !((Boolean) this.f16225a.a(l4.f14438Z4)).booleanValue()) {
                    map2.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.f16225a.a(l4.f14346L4)).booleanValue()) {
                    map2.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f16225a.i0());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
                map = map2;
            } else {
                i4.a aVarA2 = i4.a.a(((Integer) this.f16225a.a(l4.f14404U4)).intValue());
                Map mapA = a7.a(this.f16225a.B().a(h(), false, false));
                if (!((Boolean) this.f16225a.a(l4.f14505i6)).booleanValue()) {
                    mapA.remove("video_decoders");
                }
                if (andResetCustomPostBody == null) {
                    str = "GET";
                    andResetCustomPostBody = null;
                }
                aVarA = aVarA2;
                map = mapA;
            }
            if (a7.f(a()) || a7.h(a())) {
                map.putAll(this.f16225a.k().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.f13933h)) {
                map.put("sts", this.f13933h);
            }
            a.C0033a c0033aF = com.applovin.impl.sdk.network.a.a(this.f16225a).b(f()).a(e()).b(map).c(str).a(g()).a((Object) new JSONObject()).a(((Integer) this.f16225a.a(l4.f14362O2)).intValue()).c(((Boolean) this.f16225a.a(l4.f14369P2)).booleanValue()).d(((Boolean) this.f16225a.a(l4.f14376Q2)).booleanValue()).c(((Integer) this.f16225a.a(l4.N2)).intValue()).a(aVarA).f(true);
            if (andResetCustomPostBody != null) {
                c0033aF.a(andResetCustomPostBody);
                c0033aF.b(((Boolean) this.f16225a.a(l4.f14540n5)).booleanValue());
            }
            a aVar = new a(c0033aF.a(), this.f16225a);
            aVar.c(l4.f14551p0);
            aVar.b(l4.f14559q0);
            this.f16225a.q0().a(aVar);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Unable to fetch ad for zone id: " + this.f13932g, th);
            }
            a(0, th.getMessage());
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
                HashMap map = new HashMap(5);
                CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
                CollectionUtils.putStringIfValid(Module.ResponseKey.Code, String.valueOf(i7), map);
                CollectionUtils.putStringIfValid("ad_zone_id", f5.this.f13932g.e(), map);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.f16431l.a()), map);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(this.f16431l.b()), map);
                this.f16225a.g().d(y1.f16335l, map);
                f5.this.b(jSONObject);
                return;
            }
            f5.this.a(i7, MaxAdapterError.NO_FILL.getErrorMessage());
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            f5.this.a(i7, str2);
            this.f16225a.E().a("fetchAd", str, i7, str2);
        }
    }
}
