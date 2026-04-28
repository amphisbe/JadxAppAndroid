package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15193b;

    public p3(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        this.f15192a = JsonUtils.getString(jSONObject, "id", "");
        this.f15193b = JsonUtils.getString(jSONObject, "price", null);
    }

    public String a() {
        return this.f15192a;
    }

    public String b() {
        return this.f15193b;
    }
}
