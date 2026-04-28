package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import android.text.TextUtils;
import com.mbridge.msdk.video.bt.component.e;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class lw implements com.bytedance.adsdk.ZAy.ed.ed.ZAy {
    private final String ZAy;

    public lw(String str) {
        this.ZAy = str;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        Object objZAy;
        if (map == null || map.size() <= 0 || (objZAy = ZAy(this.ZAy, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return objZAy;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public String ed() {
        return this.ZAy;
    }

    public String toString() {
        return e.i(new StringBuilder("VariableNode [literals="), this.ZAy, "]");
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public com.bytedance.adsdk.ZAy.ed.pc.ys ZAy() {
        return com.bytedance.adsdk.ZAy.ed.pc.HFI.VARIABLE;
    }

    public Object ZAy(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return ZAy(str.split("\\."), 0, jSONObject);
    }

    private Object ZAy(String[] strArr, int i7, JSONObject jSONObject) {
        Object objOpt;
        if (strArr != null && strArr.length > 0 && i7 < strArr.length && jSONObject != null) {
            String str = strArr[i7];
            int iIndexOf = str.indexOf("[");
            int iIndexOf2 = str.indexOf("]");
            if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf <= iIndexOf2) {
                String strSubstring = str.substring(0, iIndexOf);
                try {
                    int i9 = Integer.parseInt(str.substring(iIndexOf + 1, iIndexOf2));
                    Object objOpt2 = jSONObject.opt(strSubstring);
                    objOpt = objOpt2 instanceof JSONArray ? ((JSONArray) objOpt2).opt(i9) : null;
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else {
                objOpt = jSONObject.opt(str);
            }
            if (i7 == strArr.length - 1) {
                return objOpt;
            }
            if (objOpt instanceof String) {
                try {
                    return ZAy(strArr, i7 + 1, new JSONObject((String) objOpt));
                } catch (JSONException unused2) {
                    return objOpt;
                }
            }
            if (objOpt instanceof JSONObject) {
                return ZAy(strArr, i7 + 1, (JSONObject) objOpt);
            }
        }
        return null;
    }
}
