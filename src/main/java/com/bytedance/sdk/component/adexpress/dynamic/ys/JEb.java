package com.bytedance.sdk.component.adexpress.dynamic.ys;

import java.util.Iterator;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JEb {
    public static void ZAy(String str, JSONObject jSONObject) {
        JSONObject jSONObjectJPh = com.bytedance.sdk.component.adexpress.ed.jPh(str);
        if (jSONObjectJPh == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectJPh.optJSONObject("values");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        ZAy(jSONObjectOptJSONObject, jSONObject);
    }

    public static String ed(String str, String str2) {
        if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
            return ZAy.ZAy(str);
        }
        if (str.indexOf(46) < 0) {
            str = str.concat(".png");
        }
        return AbstractC3879d.n(str2, "static/images/", str);
    }

    public static JSONObject ZAy(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectJPh = com.bytedance.sdk.component.adexpress.ed.jPh(str);
        if (jSONObjectJPh == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return ZAy(jSONObject2, jSONObjectJPh.optJSONObject("themeValues"), jSONObject);
    }

    private static void ZAy(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static JSONObject ZAy(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String ZAy(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectJPh = com.bytedance.sdk.component.adexpress.ed.jPh(str);
        if (jSONObjectJPh == null || (jSONObjectOptJSONObject = jSONObjectJPh.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("data");
    }

    public static String ZAy(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectJPh = com.bytedance.sdk.component.adexpress.ed.jPh(str);
        if (jSONObjectJPh == null || (jSONObjectOptJSONObject = jSONObjectJPh.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(str2);
    }

    public static JSONObject ZAy(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("values");
    }
}
