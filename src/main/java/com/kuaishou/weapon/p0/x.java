package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class x {
    public JSONArray a(Context context) {
        try {
            JSONArray jSONArray = new JSONArray();
            String strE = bf.e();
            if (!TextUtils.isEmpty(strE) && !strE.startsWith("RISK")) {
                JSONArray jSONArray2 = new JSONArray(strE);
                for (int i7 = 0; i7 < jSONArray2.length(); i7++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("1", jSONArray2.getJSONObject(i7).getString("appName"));
                    jSONObject.put("2", jSONArray2.getJSONObject(i7).getString("pkgName"));
                    jSONObject.put("3", jSONArray2.getJSONObject(i7).getString("appVersion"));
                    jSONObject.put("5", jSONArray2.getJSONObject(i7).getString("system_app"));
                    jSONObject.put("6", jSONArray2.getJSONObject(i7).getString("firstInstallTime"));
                    jSONObject.put("7", jSONArray2.getJSONObject(i7).getString("lastUpdateTime"));
                    jSONArray.put(jSONObject);
                }
                return jSONArray;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
