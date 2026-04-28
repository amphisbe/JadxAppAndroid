package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f15127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f15128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f15130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f15131e;

    public enum a {
        TCF_VENDOR,
        ATP_NETWORK,
        OTHER;

        /* JADX INFO: Access modifiers changed from: private */
        public static a b(int i7) {
            return i7 != 0 ? i7 != 1 ? OTHER : ATP_NETWORK : TCF_VENDOR;
        }
    }

    public n6(JSONObject jSONObject, String str) {
        this.f15130d = str;
        this.f15127a = a.b(JsonUtils.getInt(jSONObject, "type", a.OTHER.ordinal()));
        this.f15128b = JsonUtils.getInteger(jSONObject, "id", null);
        this.f15129c = JsonUtils.getString(jSONObject, "name", null);
    }

    public void a(Boolean bool) {
        this.f15131e = bool;
    }

    public String b() {
        return this.f15130d;
    }

    public String c() {
        return this.f15129c;
    }

    public Integer d() {
        return this.f15128b;
    }

    public String e() {
        Boolean bool = this.f15131e;
        return Z1.a.m(new StringBuilder("\n"), this.f15130d, " - ", bool != null ? String.valueOf(bool) : AbstractC1106l0.b().a(com.applovin.impl.sdk.k.o()));
    }

    public a f() {
        return this.f15127a;
    }

    public Boolean a() {
        return this.f15131e;
    }
}
