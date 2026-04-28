package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.utils.StringUtils;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1101j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14115b;

    /* JADX INFO: renamed from: com.applovin.impl.j$a */
    public enum a {
        UNSPECIFIED("UNSPECIFIED"),
        REGULAR("REGULAR"),
        AD_RESPONSE_JSON("AD_RESPONSE_JSON");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14120a;

        a(String str) {
            this.f14120a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f14120a;
        }
    }

    public C1101j(String str, com.applovin.impl.sdk.k kVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Identifier is empty");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f14115b = str;
        this.f14114a = kVar;
    }

    public JSONObject a() {
        if (c() != a.AD_RESPONSE_JSON) {
            return null;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(this.f14115b.substring(d().length()), 0), "UTF-8"));
                this.f14114a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14114a.O().a("AdToken", "Decoded token into ad response: " + jSONObject);
                }
                return jSONObject;
            } catch (JSONException e2) {
                this.f14114a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14114a.O().a("AdToken", "Unable to decode token '" + this.f14115b + "' into JSON", e2);
                }
                this.f14114a.E().a("AdToken", "decodeFullAdResponseStr", e2);
                return null;
            }
        } catch (UnsupportedEncodingException e10) {
            this.f14114a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14114a.O().a("AdToken", com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("Unable to process ad response from token '"), this.f14115b, "'"), e10);
            }
            this.f14114a.E().a("AdToken", "decodeFullAdResponse", e10);
            return null;
        }
    }

    public String b() {
        return this.f14115b;
    }

    public a c() {
        return a(l4.f14620y0) != null ? a.REGULAR : a(l4.f14628z0) != null ? a.AD_RESPONSE_JSON : a.UNSPECIFIED;
    }

    public String d() {
        String strA = a(l4.f14620y0);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strA2 = a(l4.f14628z0);
        if (TextUtils.isEmpty(strA2)) {
            return null;
        }
        return strA2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1101j)) {
            return false;
        }
        String str = this.f14115b;
        String str2 = ((C1101j) obj).f14115b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        String str = this.f14115b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("AdToken{id=", StringUtils.prefixToIndex(32, this.f14115b), ", type=");
        sbK.append(c());
        sbK.append('}');
        return sbK.toString();
    }

    private String a(l4 l4Var) {
        for (String str : this.f14114a.c(l4Var)) {
            if (this.f14115b.startsWith(str)) {
                return str;
            }
        }
        return null;
    }
}
