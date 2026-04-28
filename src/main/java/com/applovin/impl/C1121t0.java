package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1121t0 extends C1116q0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f15977c;

    public C1121t0(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        super(jSONObject, kVar);
    }

    public Map d() {
        return this.f15977c;
    }

    public String e() {
        return JsonUtils.getString(this.f15262b, "name", null);
    }

    @Override // com.applovin.impl.C1116q0
    public String toString() {
        return "ConsentFlowState{id=" + b() + ", type=" + c() + ", name=" + e() + "}";
    }
}
