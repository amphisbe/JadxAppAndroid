package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1107m implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MaxAdFormat f14671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1109n f14672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f14673e;

    public C1107m(JSONObject jSONObject, Map map, com.applovin.impl.sdk.k kVar) {
        this.f14669a = JsonUtils.getString(jSONObject, "name", "");
        this.f14670b = JsonUtils.getString(jSONObject, "display_name", "");
        this.f14671c = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "format", null));
        JSONArray jSONArrayU = Z1.a.u("waterfalls", jSONObject);
        this.f14673e = new ArrayList(jSONArrayU.length());
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null);
            if (jSONObject2 != null) {
                this.f14673e.add(new C1109n(jSONObject2, map, this.f14671c, kVar));
            }
        }
        this.f14672d = this.f14673e.isEmpty() ? null : (C1109n) this.f14673e.get(0);
    }

    public MaxAdFormat a() {
        return this.f14671c;
    }

    public String b() {
        MaxAdFormat maxAdFormat = this.f14671c;
        return maxAdFormat != null ? maxAdFormat.getLabel() : "Unknown";
    }

    public String c() {
        return this.f14669a;
    }

    public String d() {
        return this.f14670b;
    }

    public String e() {
        return "\n---------- " + this.f14670b + " ----------\nIdentifier - " + this.f14669a + "\nFormat     - " + b();
    }

    public C1109n f() {
        return this.f14672d;
    }

    public List g() {
        return this.f14673e;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1107m c1107m) {
        return this.f14670b.compareToIgnoreCase(c1107m.f14670b);
    }
}
