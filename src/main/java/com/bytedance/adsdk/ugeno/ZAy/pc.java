package com.bytedance.adsdk.ugeno.ZAy;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ZAy.JXf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static float[] JXf(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray jSONArrayZAy = com.bytedance.adsdk.ugeno.qQ.ed.ZAy(str, (JSONArray) null);
        if (jSONArrayZAy != null && jSONArrayZAy.length() == 2) {
            fArr[0] = (float) jSONArrayZAy.optDouble(0);
            fArr[1] = (float) jSONArrayZAy.optDouble(1);
        }
        return fArr;
    }

    public static int ZAy(int i7) {
        if (i7 < 0) {
            return -1;
        }
        if (i7 == 0) {
            return Integer.MIN_VALUE;
        }
        return i7 - 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.view.animation.Interpolator ed(java.lang.String r3) {
        /*
            int r0 = r3.hashCode()
            r1 = 2
            r2 = 1
            switch(r0) {
                case -1965072618: goto L28;
                case -1102672091: goto L1e;
                case -787702915: goto L14;
                case 1065009829: goto La;
                default: goto L9;
            }
        L9:
            goto L32
        La:
            java.lang.String r0 = "ease_in_out"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L32
            r3 = r2
            goto L33
        L14:
            java.lang.String r0 = "ease_out"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L32
            r3 = r1
            goto L33
        L1e:
            java.lang.String r0 = "linear"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L32
            r3 = 3
            goto L33
        L28:
            java.lang.String r0 = "ease_in"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L32
            r3 = 0
            goto L33
        L32:
            r3 = -1
        L33:
            if (r3 == 0) goto L4b
            if (r3 == r2) goto L45
            if (r3 == r1) goto L3f
            android.view.animation.LinearInterpolator r3 = new android.view.animation.LinearInterpolator
            r3.<init>()
            return r3
        L3f:
            android.view.animation.DecelerateInterpolator r3 = new android.view.animation.DecelerateInterpolator
            r3.<init>()
            return r3
        L45:
            android.view.animation.AccelerateDecelerateInterpolator r3 = new android.view.animation.AccelerateDecelerateInterpolator
            r3.<init>()
            return r3
        L4b:
            android.view.animation.AccelerateInterpolator r3 = new android.view.animation.AccelerateInterpolator
            r3.<init>()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.ZAy.pc.ed(java.lang.String):android.view.animation.Interpolator");
    }

    public static List<JXf> ZAy(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(ZAy(jSONObjectOptJSONObject, jSONObject));
                }
            }
            return arrayList;
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static JXf.ZAy ed(String str, JSONObject jSONObject) {
        JSONArray jSONArrayZAy;
        if (TextUtils.isEmpty(str) || (jSONArrayZAy = com.bytedance.adsdk.ugeno.qQ.ed.ZAy(str, (JSONArray) null)) == null || jSONArrayZAy.length() != 2) {
            return null;
        }
        JXf.ZAy zAy = new JXf.ZAy();
        zAy.ZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONArrayZAy.optString(0), jSONObject);
        zAy.ed = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONArrayZAy.optString(1), jSONObject);
        return zAy;
    }

    public static JXf ZAy(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        JXf jXf = new JXf();
        jXf.ed(com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("delay"), jSONObject2), 0L));
        jXf.JXf(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("name"), jSONObject2));
        jXf.ed(com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("playState"), jSONObject2), 1));
        jXf.ZAy(Math.max(com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("duration"), jSONObject2), 0L), 0L));
        jXf.ZAy(com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("playCount"), jSONObject2), 1));
        jXf.ZAy(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("playDirection"), jSONObject2));
        jXf.ZAy(ed(jSONObject.optString("transformOrigin"), jSONObject2));
        jXf.ed(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("timingFunction", "linear"), jSONObject2));
        jXf.ZAy(jSONObject.optJSONObject("effect"));
        jXf.ZAy(ZAy(jSONObject.optJSONArray("keyframes"), jSONObject2));
        return jXf;
    }

    public static Map<String, TreeMap<Float, String>> ZAy(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("offset");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    TreeMap treeMap = (TreeMap) map.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (map.containsKey(next) && treeMap != null) {
                            treeMap.put(Float.valueOf(fOptDouble), com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectOptJSONObject.optString(next), jSONObject));
                        } else {
                            TreeMap treeMap2 = new TreeMap();
                            treeMap2.put(Float.valueOf(fOptDouble), com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectOptJSONObject.optString(next), jSONObject));
                            map.put(next, treeMap2);
                        }
                    }
                }
            }
        }
        return map;
    }

    public static int ZAy(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1408024454) {
            return str.equals("alternate") ? 2 : 1;
        }
        if (iHashCode != -1039745817) {
            return 1;
        }
        str.equals("normal");
        return 1;
    }

    public static int ZAy(String str, int i7) {
        int i9 = i7 / 2;
        if (TextUtils.isEmpty(str)) {
            return i9;
        }
        str.getClass();
        switch (str) {
            case "bottom":
            case "right":
                return i7;
            case "center":
                return i9;
            case "top":
            case "left":
                return 0;
            default:
                if (str.endsWith("%")) {
                    try {
                        return (int) ((i7 * Float.parseFloat(str.substring(0, str.length() - 1))) / 100.0f);
                    } catch (NumberFormatException unused) {
                        return i9;
                    }
                }
                try {
                    return Integer.parseInt(str);
                } catch (NumberFormatException unused2) {
                    return i9;
                }
        }
    }
}
