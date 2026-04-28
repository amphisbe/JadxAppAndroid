package com.bytedance.sdk.openadsdk.core.par;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    private final String JXf;
    private final String ZAy;
    private final URL ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final String f18579pc;

    private cMH(String str, String str2, String str3, String str4) throws MalformedURLException {
        this.ZAy = str2;
        this.ed = new URL(str);
        this.JXf = str3;
        this.f18579pc = str4;
    }

    public URL JXf() {
        return this.ed;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public String ed() {
        return this.JXf;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cMH)) {
            return false;
        }
        cMH cmh = (cMH) obj;
        if (ZAy(this.ZAy, cmh.ZAy) && ZAy(this.ed, cmh.ed) && ZAy(this.JXf, cmh.JXf)) {
            return ZAy(this.f18579pc, cmh.f18579pc);
        }
        return false;
    }

    public int hashCode() {
        String str = this.ZAy;
        int iHashCode = (this.ed.hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        String str2 = this.JXf;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f18579pc;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public JSONObject pc() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apiFramework", CampaignEx.KEY_OMID);
            jSONObject.put("javascriptResourceUrl", this.ed.toString());
            if (!TextUtils.isEmpty(this.ZAy)) {
                jSONObject.put("vendorKey", this.ZAy);
            }
            if (!TextUtils.isEmpty(this.JXf)) {
                jSONObject.put("verificationParameters", this.JXf);
            }
            if (!TextUtils.isEmpty(this.f18579pc)) {
                jSONObject.put("verificationNotExecuted", this.f18579pc);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    private boolean ZAy(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static cMH ZAy(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new cMH(str, str2, str3, str4);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static cMH ZAy(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("apiFramework");
            String strOptString2 = jSONObject.optString("javascriptResourceUrl");
            if (CampaignEx.KEY_OMID.equalsIgnoreCase(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                return new cMH(strOptString2, jSONObject.optString("vendorKey"), jSONObject.optString("verificationParameters"), jSONObject.optString("verificationNotExecuted"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static HashSet<cMH> ZAy(JSONArray jSONArray) {
        HashSet<cMH> hashSet = new HashSet<>();
        if (jSONArray == null) {
            return hashSet;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            try {
                hashSet.add(ZAy(jSONArray.getJSONObject(i7)));
            } catch (Throwable unused) {
            }
        }
        return hashSet;
    }
}
