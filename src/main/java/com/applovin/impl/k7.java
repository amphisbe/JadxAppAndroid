package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14230b;

    private k7() {
    }

    public static k7 a(c8 c8Var, k7 k7Var, com.applovin.impl.sdk.k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (k7Var == null) {
            try {
                k7Var = new k7();
            } catch (Throwable th) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().a("VastSystemInfo", "Error occurred while initializing", th);
                }
                kVar.E().a("VastSystemInfo", th);
                return null;
            }
        }
        if (!StringUtils.isValidString(k7Var.f14229a)) {
            String strD = c8Var.d();
            if (StringUtils.isValidString(strD)) {
                k7Var.f14229a = strD;
            }
        }
        if (!StringUtils.isValidString(k7Var.f14230b)) {
            String str = (String) c8Var.a().get("version");
            if (StringUtils.isValidString(str)) {
                k7Var.f14230b = str;
            }
        }
        return k7Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7)) {
            return false;
        }
        k7 k7Var = (k7) obj;
        String str = this.f14229a;
        if (str == null ? k7Var.f14229a != null : !str.equals(k7Var.f14229a)) {
            return false;
        }
        String str2 = this.f14230b;
        String str3 = k7Var.f14230b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.f14229a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f14230b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VastSystemInfo{name='");
        sb2.append(this.f14229a);
        sb2.append("', version='");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f14230b, "'}");
    }

    public static k7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        k7 k7Var = new k7();
        k7Var.f14229a = JsonUtils.getString(jSONObject, "name", null);
        k7Var.f14230b = JsonUtils.getString(jSONObject, "version", null);
        return k7Var;
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "name", this.f14229a);
        JsonUtils.putString(jSONObject, "version", this.f14230b);
        return jSONObject;
    }
}
