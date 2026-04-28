package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1109n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x7 f15075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f15076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f15077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15078f = false;

    public C1109n(JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.k kVar) {
        this.f15073a = JsonUtils.getString(jSONObject, "name", "");
        this.f15074b = JsonUtils.getString(jSONObject, "experiment", null);
        this.f15075c = a(jSONObject);
        this.f15076d = a("bidders", jSONObject, map, maxAdFormat, kVar);
        this.f15077e = a("waterfall", jSONObject, map, maxAdFormat, kVar);
    }

    public List a() {
        return this.f15076d;
    }

    public String b() {
        return this.f15074b;
    }

    public String c() {
        return this.f15073a;
    }

    public x7 d() {
        return this.f15075c;
    }

    public List e() {
        return this.f15077e;
    }

    public boolean f() {
        return this.f15078f;
    }

    private x7 a(JSONObject jSONObject) {
        return new x7(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    private List a(String str, JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.k kVar) {
        v2 v2Var;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayU = Z1.a.u(str, jSONObject);
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null);
            if (jSONObject2 != null && (v2Var = (v2) map.get(JsonUtils.getString(jSONObject2, "adapter_class", ""))) != null) {
                if (v2Var.D()) {
                    this.f15078f = true;
                }
                arrayList.add(new v7(jSONObject2, maxAdFormat, v2Var, kVar));
            }
        }
        return arrayList;
    }
}
