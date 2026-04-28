package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14113b;

    private i7(String str, String str2) {
        this.f14112a = str;
        this.f14113b = str2;
    }

    public static i7 a(c8 c8Var, com.applovin.impl.sdk.k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            return new i7((String) c8Var.a().get("apiFramework"), c8Var.d());
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastJavaScriptResource", "Error occurred while initializing", th);
            }
            kVar.E().a("VastJavaScriptResource", th);
            return null;
        }
    }

    public String b() {
        return this.f14112a;
    }

    public String c() {
        return this.f14113b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i7 i7Var = (i7) obj;
        String str = this.f14112a;
        if (str == null ? i7Var.f14112a != null : !str.equals(i7Var.f14112a)) {
            return false;
        }
        String str2 = this.f14113b;
        String str3 = i7Var.f14113b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.f14112a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f14113b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VastJavaScriptResource{apiFramework='");
        sb2.append(this.f14112a);
        sb2.append("', javascriptResourceUrl='");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f14113b, "'}");
    }

    public static i7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        return new i7(JsonUtils.getString(jSONObject, "api_framework", null), JsonUtils.getString(jSONObject, "javascript_resource_url", null));
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "api_framework", this.f14112a);
        JsonUtils.putString(jSONObject, "javascript_resource_url", this.f14113b);
        return jSONObject;
    }
}
