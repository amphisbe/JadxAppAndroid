package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1120t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f15971e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f15972f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f15973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppLovinAdSize f15975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppLovinAdType f15976d;

    private C1120t(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z3, boolean z7) {
        String lowerCase;
        if (TextUtils.isEmpty(str) && (appLovinAdType == null || appLovinAdSize == null)) {
            throw new IllegalArgumentException("No zone identifier or type or size specified");
        }
        this.f15975c = appLovinAdSize;
        this.f15976d = appLovinAdType;
        if (StringUtils.isValidString(str)) {
            lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        } else {
            lowerCase = (appLovinAdSize.getLabel() + "_" + appLovinAdType.getLabel()).toLowerCase(Locale.ENGLISH);
        }
        lowerCase = z3 ? AbstractC3879d.m(lowerCase, "_bidding") : lowerCase;
        this.f15974b = z7 ? AbstractC3879d.m(lowerCase, "_direct_sold") : lowerCase;
    }

    public static C1120t a(String str) {
        return a(null, null, str);
    }

    public static C1120t b(String str) {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, str);
    }

    public static C1120t c() {
        return a(AppLovinAdSize.BANNER, AppLovinAdType.REGULAR);
    }

    public static C1120t h() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED);
    }

    public static C1120t j() {
        return a(AppLovinAdSize.LEADER, AppLovinAdType.REGULAR);
    }

    public static C1120t k() {
        return a(AppLovinAdSize.MREC, AppLovinAdType.REGULAR);
    }

    public static C1120t l() {
        return a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE);
    }

    public static C1120t m() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR);
    }

    public MaxAdFormat d() {
        AppLovinAdSize appLovinAdSizeF = f();
        if (appLovinAdSizeF == AppLovinAdSize.BANNER) {
            return MaxAdFormat.BANNER;
        }
        if (appLovinAdSizeF == AppLovinAdSize.LEADER) {
            return MaxAdFormat.LEADER;
        }
        if (appLovinAdSizeF == AppLovinAdSize.MREC) {
            return MaxAdFormat.MREC;
        }
        if (appLovinAdSizeF != AppLovinAdSize.INTERSTITIAL) {
            if (appLovinAdSizeF == AppLovinAdSize.NATIVE) {
                return MaxAdFormat.NATIVE;
            }
            return null;
        }
        if (g() == AppLovinAdType.REGULAR) {
            return MaxAdFormat.INTERSTITIAL;
        }
        if (g() == AppLovinAdType.APP_OPEN) {
            return MaxAdFormat.APP_OPEN;
        }
        if (g() == AppLovinAdType.INCENTIVIZED) {
            return MaxAdFormat.REWARDED;
        }
        return null;
    }

    public String e() {
        return this.f15974b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1120t.class != obj.getClass()) {
            return false;
        }
        return this.f15974b.equalsIgnoreCase(((C1120t) obj).f15974b);
    }

    public AppLovinAdSize f() {
        if (this.f15975c == null && JsonUtils.valueExists(this.f15973a, "ad_size")) {
            this.f15975c = AppLovinAdSize.fromString(JsonUtils.getString(this.f15973a, "ad_size", null));
        }
        return this.f15975c;
    }

    public AppLovinAdType g() {
        if (this.f15976d == null && JsonUtils.valueExists(this.f15973a, "ad_type")) {
            this.f15976d = AppLovinAdType.fromString(JsonUtils.getString(this.f15973a, "ad_type", null));
        }
        return this.f15976d;
    }

    public int hashCode() {
        return this.f15974b.hashCode();
    }

    public boolean i() {
        return a().contains(this);
    }

    public String toString() {
        return "AdZone{id=" + this.f15974b + ", zoneObject=" + this.f15973a + '}';
    }

    public static C1120t a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType) {
        return a(appLovinAdSize, appLovinAdType, null);
    }

    public static C1120t b() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.APP_OPEN);
    }

    public static C1120t a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str) {
        return a(appLovinAdSize, appLovinAdType, str, false, false);
    }

    public static C1120t a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z3, boolean z7) {
        C1120t c1120t = new C1120t(appLovinAdSize, appLovinAdType, str, z3, z7);
        synchronized (f15972f) {
            try {
                String str2 = c1120t.f15974b;
                Map map = f15971e;
                if (map.containsKey(str2)) {
                    c1120t = (C1120t) map.get(str2);
                } else {
                    map.put(str2, c1120t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1120t;
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("ad_size") && jSONObject.has("ad_type")) {
            synchronized (f15972f) {
                try {
                    C1120t c1120t = (C1120t) f15971e.get(JsonUtils.getString(jSONObject, "zone_id", ""));
                    if (c1120t != null) {
                        c1120t.f15975c = AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", ""));
                        c1120t.f15976d = AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", ""));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static Collection a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(7);
        Collections.addAll(linkedHashSet, c(), k(), j(), m(), b(), h(), l());
        return Collections.unmodifiableSet(linkedHashSet);
    }
}
