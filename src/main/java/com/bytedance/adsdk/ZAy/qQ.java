package com.bytedance.adsdk.ZAy;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements CjQ {
    @Override // com.bytedance.adsdk.ZAy.CjQ
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public Boolean ZAy(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return Boolean.FALSE;
        }
        try {
            Double.parseDouble(String.valueOf(objArr[0]));
            return Boolean.TRUE;
        } catch (NumberFormatException unused) {
            return Boolean.FALSE;
        }
    }
}
