package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b7 extends com.applovin.impl.sdk.ad.b implements d4 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f13693m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f13694n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k7 f13695o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f13696p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o7 f13697q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e7 f13698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f13699s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d7 f13700t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final y3 f13701u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Set f13702v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Set f13703w;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f13704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONObject f13705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.applovin.impl.sdk.k f13706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f13707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f13708e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f13709f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private k7 f13710g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private o7 f13711h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private e7 f13712i;
        private d7 j;
        private Set k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Set f13713l;

        public b b(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f13705b = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No full ad response specified.");
        }

        public b b(String str) {
            this.f13708e = str;
            return this;
        }

        public b b(Set set) {
            this.k = set;
            return this;
        }

        public b a(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f13704a = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No ad object specified.");
        }

        public b a(com.applovin.impl.sdk.k kVar) {
            if (kVar != null) {
                this.f13706c = kVar;
                return this;
            }
            throw new IllegalArgumentException("No sdk specified.");
        }

        public b a(String str) {
            this.f13709f = str;
            return this;
        }

        public b a(k7 k7Var) {
            this.f13710g = k7Var;
            return this;
        }

        public b a(o7 o7Var) {
            this.f13711h = o7Var;
            return this;
        }

        public b a(e7 e7Var) {
            this.f13712i = e7Var;
            return this;
        }

        public b a(d7 d7Var) {
            this.j = d7Var;
            return this;
        }

        public b a(Set set) {
            this.f13713l = set;
            return this;
        }

        public b a(long j) {
            this.f13707d = j;
            return this;
        }

        public b7 a() {
            return new b7(this);
        }
    }

    public enum c {
        COMPANION_AD,
        VIDEO
    }

    public enum d {
        IMPRESSION,
        VIDEO_CLICK,
        COMPANION_CLICK,
        VIDEO,
        COMPANION,
        INDUSTRY_ICON_IMPRESSION,
        INDUSTRY_ICON_CLICK,
        ERROR
    }

    private Set p1() {
        e7 e7Var = this.f13698r;
        return e7Var != null ? e7Var.b() : Collections.emptySet();
    }

    private String s1() {
        String stringFromAdObject = getStringFromAdObject("vimp_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List t(v4 v4Var) {
        return a7.a(v4Var.a("vimp_urls", new JSONObject()), getClCode(), null, s1(), T(), Z0(), this.sdk);
    }

    private Set w1() {
        o7 o7Var = this.f13697q;
        return o7Var != null ? o7Var.b() : Collections.emptySet();
    }

    public boolean A1() {
        return getBooleanFromAdObject("vast_immediate_ad_load", Boolean.TRUE);
    }

    public void B1() {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.c("vast_is_streaming");
            return;
        }
        synchronized (this.adObjectLock) {
            this.adObject.remove("vast_is_streaming");
        }
    }

    public boolean C1() {
        return getBooleanFromAdObject("cache_companion_ad", Boolean.TRUE);
    }

    public boolean D1() {
        return getBooleanFromAdObject("cache_video", Boolean.TRUE);
    }

    public boolean E1() {
        return getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", Boolean.FALSE);
    }

    public boolean F1() {
        return getBooleanFromAdObject("iopms", Boolean.FALSE);
    }

    public boolean G1() {
        return getBooleanFromAdObject("iopmsfsr", Boolean.TRUE);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public List J() {
        List listA;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a(new F(this, 0));
        }
        synchronized (this.adObjectLock) {
            listA = a7.a(getJsonObjectFromAdObject("vimp_urls", new JSONObject()), getClCode(), null, s1(), T(), Z0(), this.sdk);
        }
        return listA;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean M0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean P0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE) && m() != null;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean Q0() {
        return getBooleanFromAdObject("vast_is_streaming", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public String S() {
        return this.f13699s;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public void S0() {
    }

    public Set a(d dVar, String str) {
        return a(dVar, new String[]{str});
    }

    public void d(String str) {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("html_template", str);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html_template", str);
        }
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b7) || !super.equals(obj)) {
            return false;
        }
        b7 b7Var = (b7) obj;
        String str = this.f13693m;
        if (str == null ? b7Var.f13693m != null : !str.equals(b7Var.f13693m)) {
            return false;
        }
        String str2 = this.f13694n;
        if (str2 == null ? b7Var.f13694n != null : !str2.equals(b7Var.f13694n)) {
            return false;
        }
        k7 k7Var = this.f13695o;
        if (k7Var == null ? b7Var.f13695o != null : !k7Var.equals(b7Var.f13695o)) {
            return false;
        }
        o7 o7Var = this.f13697q;
        if (o7Var == null ? b7Var.f13697q != null : !o7Var.equals(b7Var.f13697q)) {
            return false;
        }
        e7 e7Var = this.f13698r;
        if (e7Var == null ? b7Var.f13698r != null : !e7Var.equals(b7Var.f13698r)) {
            return false;
        }
        d7 d7Var = this.f13700t;
        if (d7Var == null ? b7Var.f13700t != null : !d7Var.equals(b7Var.f13700t)) {
            return false;
        }
        Set set = this.f13702v;
        if (set == null ? b7Var.f13702v != null : !set.equals(b7Var.f13702v)) {
            return false;
        }
        Set set2 = this.f13703w;
        Set set3 = b7Var.f13703w;
        return set2 != null ? set2.equals(set3) : set3 == null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        return this.f13696p;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        List listG;
        o7 o7Var = this.f13697q;
        return (o7Var == null || (listG = o7Var.g()) == null || listG.size() <= 0) ? false : true;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f13693m;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13694n;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        k7 k7Var = this.f13695o;
        int iHashCode4 = (iHashCode3 + (k7Var != null ? k7Var.hashCode() : 0)) * 31;
        o7 o7Var = this.f13697q;
        int iHashCode5 = (iHashCode4 + (o7Var != null ? o7Var.hashCode() : 0)) * 31;
        e7 e7Var = this.f13698r;
        int iHashCode6 = (iHashCode5 + (e7Var != null ? e7Var.hashCode() : 0)) * 31;
        d7 d7Var = this.f13700t;
        int iHashCode7 = (iHashCode6 + (d7Var != null ? d7Var.hashCode() : 0)) * 31;
        Set set = this.f13702v;
        int iHashCode8 = (iHashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        Set set2 = this.f13703w;
        return iHashCode8 + (set2 != null ? set2.hashCode() : 0);
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.r3
    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject("omsdk_enabled", Boolean.TRUE) && this.f13700t != null;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri m() {
        o7 o7Var = this.f13697q;
        if (o7Var != null) {
            return o7Var.c();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri n0() {
        return m();
    }

    public e7 o1() {
        return this.f13698r;
    }

    public String q1() {
        return getStringFromAdObject("html_template", "");
    }

    public c r1() {
        return "companion_ad".equalsIgnoreCase(getStringFromAdObject("vast_first_caching_operation", "companion_ad")) ? c.COMPANION_AD : c.VIDEO;
    }

    public h7 t1() {
        o7 o7Var = this.f13697q;
        if (o7Var != null) {
            return o7Var.f();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public String toString() {
        return "VastAd{title='" + this.f13693m + "', adDescription='" + this.f13694n + "', systemInfo=" + this.f13695o + ", videoCreative=" + this.f13697q + ", companionAd=" + this.f13698r + ", adVerifications=" + this.f13700t + ", impressionTrackers=" + this.f13702v + ", errorTrackers=" + this.f13703w + '}';
    }

    public long u1() {
        return getLongFromAdObject("real_close_delay", 0L);
    }

    public k7 v1() {
        return this.f13695o;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri w0() {
        p7 p7VarY1 = y1();
        if (p7VarY1 != null) {
            return p7VarY1.e();
        }
        return null;
    }

    public o7 x1() {
        return this.f13697q;
    }

    public p7 y1() {
        Long lF = AbstractC1110n0.f(this.sdk);
        return this.f13697q.a(lF != null ? lF.longValue() : 0L);
    }

    public boolean z1() {
        return t1() != null;
    }

    private b7(b bVar) {
        super(bVar.f13704a, bVar.f13705b, bVar.f13706c);
        this.f13693m = bVar.f13708e;
        this.f13695o = bVar.f13710g;
        this.f13694n = bVar.f13709f;
        this.f13697q = bVar.f13711h;
        this.f13698r = bVar.f13712i;
        this.f13700t = bVar.j;
        this.f13702v = bVar.k;
        this.f13703w = bVar.f13713l;
        this.f13701u = new y3(this);
        Uri uriW0 = w0();
        if (uriW0 != null) {
            this.f13699s = uriW0.toString();
        } else {
            this.f13699s = "";
        }
        this.f13696p = bVar.f13707d;
    }

    public Set a(d dVar, String[] strArr) {
        this.sdk.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.sdk.O().a("VastAd", "Retrieving trackers of type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'...");
        }
        if (dVar == d.IMPRESSION) {
            return this.f13702v;
        }
        if (dVar == d.VIDEO_CLICK) {
            return w1();
        }
        if (dVar == d.COMPANION_CLICK) {
            return p1();
        }
        if (dVar == d.VIDEO) {
            return a(c.VIDEO, strArr);
        }
        if (dVar == d.COMPANION) {
            return a(c.COMPANION_AD, strArr);
        }
        if (dVar == d.INDUSTRY_ICON_CLICK) {
            return t1().b();
        }
        if (dVar == d.INDUSTRY_ICON_IMPRESSION) {
            return t1().f();
        }
        if (dVar == d.ERROR) {
            return this.f13703w;
        }
        this.sdk.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.sdk.O().b("VastAd", "Failed to retrieve trackers of invalid type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'");
        }
        return Collections.emptySet();
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.r3
    public y3 getAdEventTracker() {
        return this.f13701u;
    }

    public d7 n1() {
        return this.f13700t;
    }

    private Set a(c cVar, String[] strArr) {
        Map mapD;
        e7 e7Var;
        o7 o7Var;
        if (strArr != null && strArr.length > 0) {
            if (cVar == c.VIDEO && (o7Var = this.f13697q) != null) {
                mapD = o7Var.e();
            } else {
                mapD = (cVar != c.COMPANION_AD || (e7Var = this.f13698r) == null) ? null : e7Var.d();
            }
            HashSet hashSet = new HashSet();
            if (mapD != null && !mapD.isEmpty()) {
                for (String str : strArr) {
                    if (mapD.containsKey(str)) {
                        hashSet.addAll((Collection) mapD.get(str));
                    }
                }
            }
            return Collections.unmodifiableSet(hashSet);
        }
        return Collections.emptySet();
    }

    public static b7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", (JSONObject) null);
        if (jSONObject2 == null) {
            return null;
        }
        bVar.f13705b = jSONObject2;
        JSONObject jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, new JSONArray()), 0, (JSONObject) null);
        if (jSONObject3 == null) {
            return null;
        }
        bVar.f13704a = jSONObject3;
        bVar.f13706c = kVar;
        bVar.f13707d = JsonUtils.getLong(jSONObject, "created_at_millis", 0L);
        bVar.f13708e = JsonUtils.getString(jSONObject, CampaignEx.JSON_KEY_TITLE, "");
        bVar.f13709f = JsonUtils.getString(jSONObject, "ad_description", "");
        bVar.f13710g = k7.a(JsonUtils.getJSONObject(jSONObject, "system_info", (JSONObject) null), kVar);
        bVar.f13711h = o7.a(JsonUtils.getJSONObject(jSONObject, "video_creative", (JSONObject) null), kVar);
        bVar.f13712i = e7.a(JsonUtils.getJSONObject(jSONObject, "companion_ad", (JSONObject) null), kVar);
        bVar.j = d7.a(JsonUtils.getJSONObject(jSONObject, "ad_verifications", (JSONObject) null), kVar);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "impression_trackers", new JSONArray());
        HashSet hashSet = new HashSet();
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            l7 l7VarA = l7.a(JsonUtils.getJSONObject(jSONArray, i7, (JSONObject) null), kVar);
            if (l7VarA != null) {
                hashSet.add(l7VarA);
            }
        }
        bVar.k = hashSet;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "error_trackers", new JSONArray());
        HashSet hashSet2 = new HashSet();
        for (int i9 = 0; i9 < jSONArray2.length(); i9++) {
            l7 l7VarA2 = l7.a(JsonUtils.getJSONObject(jSONArray2, i9, (JSONObject) null), kVar);
            if (l7VarA2 != null) {
                hashSet2.add(l7VarA2);
            }
        }
        bVar.f13713l = hashSet2;
        b7 b7Var = new b7(bVar);
        JSONArray jSONArrayU = Z1.a.u("cached_ad_html_resources_urls", jSONObject);
        for (int i10 = 0; i10 < jSONArrayU.length(); i10++) {
            Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArrayU, i10, null);
            if (objectAtIndex instanceof String) {
                String str = (String) objectAtIndex;
                if (!TextUtils.isEmpty(str)) {
                    b7Var.a(Uri.parse(str));
                }
            }
        }
        return b7Var;
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "created_at_millis", this.f13696p);
        JsonUtils.putString(jSONObject, CampaignEx.JSON_KEY_TITLE, this.f13693m);
        JsonUtils.putString(jSONObject, "ad_description", this.f13694n);
        k7 k7Var = this.f13695o;
        if (k7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "system_info", k7Var.a());
        }
        o7 o7Var = this.f13697q;
        if (o7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "video_creative", o7Var.a());
        }
        e7 e7Var = this.f13698r;
        if (e7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "companion_ad", e7Var.a());
        }
        d7 d7Var = this.f13700t;
        if (d7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "ad_verifications", d7Var.a());
        }
        if (this.f13702v != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f13702v.iterator();
            while (it.hasNext()) {
                jSONArray.put(((l7) it.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "impression_trackers", jSONArray);
        }
        if (this.f13703w != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.f13703w.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((l7) it2.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_trackers", jSONArray2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it3 = l().iterator();
        while (it3.hasNext()) {
            arrayList.add(((Uri) it3.next()).toString());
        }
        JsonUtils.putJsonArray(jSONObject, "cached_ad_html_resources_urls", new JSONArray((Collection) arrayList));
        v4 v4Var = this.synchronizedFullResponse;
        if (v4Var != null) {
            JsonUtils.putJSONObject(jSONObject, "full_response", v4Var.a());
        } else {
            synchronized (this.fullResponseLock) {
                JsonUtils.putJSONObject(jSONObject, "full_response", this.fullResponse);
            }
        }
        return jSONObject;
    }
}
