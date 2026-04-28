package com.bytedance.adsdk.ugeno.JXf;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.JXf.ZAy;
import com.bytedance.adsdk.ugeno.ys;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static String ZAy(String str, JSONObject jSONObject) {
        ZAy zAyJXf;
        ZAy.InterfaceC0057ZAy interfaceC0057ZAyZAy;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                return (!str.startsWith("${") || !str.endsWith("}") || (zAyJXf = ys.ZAy().JXf()) == null || (interfaceC0057ZAyZAy = zAyJXf.ZAy(str.substring(2, str.length() + (-1)))) == null) ? str : (String) interfaceC0057ZAyZAy.ZAy(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
