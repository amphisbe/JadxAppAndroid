package com.bytedance.adsdk.ZAy;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements CjQ {
    @Override // com.bytedance.adsdk.ZAy.CjQ
    public Object ZAy(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length != 2) {
            return null;
        }
        String strValueOf = String.valueOf(objArr[0]);
        JSONArray jSONArray = new JSONArray();
        try {
            JSONArray jSONArray2 = new JSONArray(strValueOf);
            int i7 = Integer.parseInt(String.valueOf(objArr[1]));
            for (int i9 = 0; i9 < jSONArray2.length(); i9 += i7) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray3 = new JSONArray();
                for (int i10 = 0; i10 < i7; i10++) {
                    int i11 = i9 + i10;
                    if (i11 >= jSONArray2.length()) {
                        break;
                    }
                    jSONArray3.put(jSONArray2.optJSONObject(i11));
                }
                jSONObject2.put("$chunk", jSONArray3);
                jSONArray.put(jSONObject2);
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }
}
