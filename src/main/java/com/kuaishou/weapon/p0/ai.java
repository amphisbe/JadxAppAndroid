package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ai {
    public static JSONObject a(Context context) throws JSONException {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = PerfUtils.NATIVE_SECURITY_SESSION_ID;
            }
            int i7 = Integer.parseInt(property2);
            if (TextUtils.isEmpty(property) || i7 == -1) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("h", property);
            jSONObject.put("p", i7);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
