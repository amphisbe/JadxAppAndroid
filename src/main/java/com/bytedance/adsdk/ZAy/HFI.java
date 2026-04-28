package com.bytedance.adsdk.ZAy;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements CjQ {
    @Override // com.bytedance.adsdk.ZAy.CjQ
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public String ZAy(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        String strValueOf = String.valueOf(objArr[0]);
        if (TextUtils.isEmpty(strValueOf)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strValueOf);
            String strValueOf2 = String.valueOf(objArr[1]);
            if (TextUtils.isEmpty(strValueOf2)) {
                return null;
            }
            Object objZAy = com.bytedance.adsdk.ZAy.ed.ZAy.ZAy(strValueOf2).ZAy(jSONObject2);
            if (!TextUtils.isEmpty(String.valueOf(objZAy))) {
                return String.valueOf(objZAy);
            }
            if (objArr.length >= 3) {
                return String.valueOf(objArr[2]);
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }
}
