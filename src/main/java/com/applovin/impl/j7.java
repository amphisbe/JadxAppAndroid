package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f14178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f14179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14180c;

    public enum a {
        UNSPECIFIED,
        STATIC,
        IFRAME,
        HTML
    }

    private j7() {
    }

    public static j7 a(c8 c8Var, j7 j7Var, com.applovin.impl.sdk.k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (j7Var == null) {
            try {
                j7Var = new j7();
            } catch (Throwable th) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().a("VastNonVideoResource", "Error occurred while initializing", th);
                }
                kVar.E().a("VastNonVideoResource", th);
                return null;
            }
        }
        if (j7Var.f14179b == null && !StringUtils.isValidString(j7Var.f14180c)) {
            String strA = a(c8Var, "StaticResource");
            if (URLUtil.isValidUrl(strA)) {
                j7Var.f14179b = Uri.parse(strA);
                j7Var.f14178a = a.STATIC;
                return j7Var;
            }
            String strA2 = a(c8Var, "IFrameResource");
            if (StringUtils.isValidString(strA2)) {
                j7Var.f14178a = a.IFRAME;
                if (URLUtil.isValidUrl(strA2)) {
                    j7Var.f14179b = Uri.parse(strA2);
                } else {
                    j7Var.f14180c = strA2;
                }
                return j7Var;
            }
            String strA3 = a(c8Var, "HTMLResource");
            if (StringUtils.isValidString(strA3)) {
                j7Var.f14178a = a.HTML;
                if (URLUtil.isValidUrl(strA3)) {
                    j7Var.f14179b = Uri.parse(strA3);
                } else {
                    j7Var.f14180c = strA3;
                }
            }
        }
        return j7Var;
    }

    public String b() {
        return this.f14180c;
    }

    public Uri c() {
        return this.f14179b;
    }

    public a d() {
        return this.f14178a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        if (this.f14178a != j7Var.f14178a) {
            return false;
        }
        Uri uri = this.f14179b;
        if (uri == null ? j7Var.f14179b != null : !uri.equals(j7Var.f14179b)) {
            return false;
        }
        String str = this.f14180c;
        String str2 = j7Var.f14180c;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        a aVar = this.f14178a;
        int iHashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        Uri uri = this.f14179b;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        String str = this.f14180c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VastNonVideoResource{type=");
        sb2.append(this.f14178a);
        sb2.append(", resourceUri=");
        sb2.append(this.f14179b);
        sb2.append(", resourceContents='");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f14180c, "'}");
    }

    private static String a(c8 c8Var, String str) {
        c8 c8VarC = c8Var.c(str);
        if (c8VarC != null) {
            return c8VarC.d();
        }
        return null;
    }

    public void a(Uri uri) {
        this.f14179b = uri;
    }

    public void a(String str) {
        this.f14180c = str;
    }

    public static j7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "type", null);
        a aVarValueOf = string == null ? null : a.valueOf(string);
        String string2 = JsonUtils.getString(jSONObject, "resource_uri", null);
        Uri uri = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        j7 j7Var = new j7();
        j7Var.f14178a = aVarValueOf;
        j7Var.f14179b = uri;
        j7Var.f14180c = JsonUtils.getString(jSONObject, "resource_contents", null);
        return j7Var;
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        a aVar = this.f14178a;
        JsonUtils.putString(jSONObject, "type", aVar == null ? null : aVar.toString());
        Uri uri = this.f14179b;
        JsonUtils.putString(jSONObject, "resource_uri", uri != null ? uri.toString() : null);
        JsonUtils.putString(jSONObject, "resource_contents", this.f14180c);
        return jSONObject;
    }
}
