package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f13908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j7 f13909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f13910e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f13911f = new HashMap();

    private e7() {
    }

    public static e7 a(c8 c8Var, e7 e7Var, f7 f7Var, com.applovin.impl.sdk.k kVar) {
        c8 c8VarC;
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (e7Var == null) {
            try {
                e7Var = new e7();
            } catch (Throwable th) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().a("VastCompanionAd", "Error occurred while initializing", th);
                }
                kVar.E().a("VastCompanionAd", th);
                return null;
            }
        }
        if (e7Var.f13906a == 0 && e7Var.f13907b == 0) {
            int i7 = StringUtils.parseInt((String) c8Var.a().get("width"));
            int i9 = StringUtils.parseInt((String) c8Var.a().get("height"));
            if (i7 > 0 && i9 > 0) {
                e7Var.f13906a = i7;
                e7Var.f13907b = i9;
            }
        }
        e7Var.f13909d = j7.a(c8Var, e7Var.f13909d, kVar);
        if (e7Var.f13908c == null && (c8VarC = c8Var.c("CompanionClickThrough")) != null) {
            String strD = c8VarC.d();
            if (StringUtils.isValidString(strD)) {
                e7Var.f13908c = Uri.parse(strD);
            }
        }
        n7.a(c8Var.a("CompanionClickTracking"), e7Var.f13910e, f7Var, kVar);
        n7.a(c8Var, e7Var.f13911f, f7Var, kVar);
        return e7Var;
    }

    public Set b() {
        return this.f13910e;
    }

    public Uri c() {
        return this.f13908c;
    }

    public Map d() {
        return this.f13911f;
    }

    public j7 e() {
        return this.f13909d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7)) {
            return false;
        }
        e7 e7Var = (e7) obj;
        if (this.f13906a != e7Var.f13906a || this.f13907b != e7Var.f13907b) {
            return false;
        }
        Uri uri = this.f13908c;
        if (uri == null ? e7Var.f13908c != null : !uri.equals(e7Var.f13908c)) {
            return false;
        }
        j7 j7Var = this.f13909d;
        if (j7Var == null ? e7Var.f13909d != null : !j7Var.equals(e7Var.f13909d)) {
            return false;
        }
        Set set = this.f13910e;
        if (set == null ? e7Var.f13910e != null : !set.equals(e7Var.f13910e)) {
            return false;
        }
        Map map = this.f13911f;
        Map map2 = e7Var.f13911f;
        return map != null ? map.equals(map2) : map2 == null;
    }

    public int hashCode() {
        int i7 = ((this.f13906a * 31) + this.f13907b) * 31;
        Uri uri = this.f13908c;
        int iHashCode = (i7 + (uri != null ? uri.hashCode() : 0)) * 31;
        j7 j7Var = this.f13909d;
        int iHashCode2 = (iHashCode + (j7Var != null ? j7Var.hashCode() : 0)) * 31;
        Set set = this.f13910e;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.f13911f;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VastCompanionAd{width=" + this.f13906a + ", height=" + this.f13907b + ", destinationUri=" + this.f13908c + ", nonVideoResource=" + this.f13909d + ", clickTrackers=" + this.f13910e + ", eventTrackers=" + this.f13911f + '}';
    }

    public static e7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        int i7 = JsonUtils.getInt(jSONObject, "width", 0);
        int i9 = JsonUtils.getInt(jSONObject, "height", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", null);
        Uri uri = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        j7 j7VarA = j7.a(JsonUtils.getJSONObject(jSONObject, "non_video_resource", (JSONObject) null), kVar);
        JSONArray jSONArrayU = Z1.a.u("click_trackers", jSONObject);
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < jSONArrayU.length(); i10++) {
            l7 l7VarA = l7.a(JsonUtils.getJSONObject(jSONArrayU, i10, (JSONObject) null), kVar);
            if (l7VarA != null) {
                hashSet.add(l7VarA);
            }
        }
        e7 e7Var = new e7();
        e7Var.f13906a = i7;
        e7Var.f13907b = i9;
        e7Var.f13908c = uri;
        e7Var.f13909d = j7VarA;
        e7Var.f13910e.addAll(hashSet);
        return e7Var;
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "width", this.f13906a);
        JsonUtils.putInt(jSONObject, "height", this.f13907b);
        Uri uri = this.f13908c;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        j7 j7Var = this.f13909d;
        JsonUtils.putJSONObject(jSONObject, "non_video_resource", j7Var != null ? j7Var.a() : null);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f13910e.iterator();
        while (it.hasNext()) {
            jSONArray.put(((l7) it.next()).a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        return jSONObject;
    }
}
