package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class ct {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f21259a = "appkey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f21260b = "secretkey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f21261c = "pver";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f21262d = "sdkver";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f21263e = "ksid";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f21264f = "timestamp";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f21265g = "sign";

    public static String a(Context context) {
        Map mapD = d(context);
        if (mapD == null || mapD.size() < 1) {
            return null;
        }
        String string = "";
        for (Map.Entry entry : mapD.entrySet()) {
            StringBuilder sbC = AbstractC4428f.c(string, "&");
            sbC.append((String) entry.getKey());
            sbC.append("=");
            sbC.append((String) entry.getValue());
            string = sbC.toString();
        }
        return string.substring(1);
    }

    public static String b(Map map) {
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append(map.get(f21259a));
            sb2.append(map.get(f21260b));
            sb2.append(map.get(f21264f));
            return f.a(sb2.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject c(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("k", br.a(context));
            jSONObject.put("hp", context.getPackageName());
            jSONObject.put("hv", bf.q(context));
            try {
                String strB = h.a(context, "re_po_rt").b(dd.f21348i, bo.f21129e);
                if (TextUtils.isEmpty(strB)) {
                    strB = bo.f21129e;
                }
                jSONObject.put("pver", strB);
            } catch (Exception unused) {
                jSONObject.put("pver", bo.f21129e);
            }
            jSONObject.put("platform", 1);
            jSONObject.put("pk", bo.f21131g);
            jSONObject.put("sdkver", WeaponHI.sKSSdkver);
            jSONObject.put("pluginver", "5.4.0");
            jSONObject.put("device_id", ck.b(context));
            jSONObject.put("iv", "v1");
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    public static Map d(Context context) {
        try {
            String str = WeaponHI.sKSAppkey;
            String str2 = WeaponHI.sKSSecKey;
            HashMap map = new HashMap();
            map.put(f21259a, str);
            map.put(f21260b, str2);
            map.put(f21264f, String.valueOf(System.currentTimeMillis() / 1000));
            map.put(f21265g, b(map));
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject b(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            a(context, jSONObject);
            jSONObject.put("sdkver", WeaponHI.sKSSdkver);
            jSONObject.put("pluginver", "5.4.0");
            jSONObject.put("device_id", ck.b(context));
            jSONObject.put("iv", "v1");
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(Map<String, String> map) {
        String string = "";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            StringBuilder sbC = AbstractC4428f.c(string, "&");
            sbC.append(entry.getKey());
            sbC.append("=");
            sbC.append(entry.getValue());
            string = sbC.toString();
        }
        return string.substring(1);
    }

    public static void a(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put("k", br.a(context));
            jSONObject.put("hp", context.getPackageName());
            jSONObject.put("hv", bf.q(context));
            jSONObject.put("dpver", h.a(context, "re_po_rt").b(dd.f21346g, bo.f21129e));
            jSONObject.put("platform", 1);
            jSONObject.put("pk", bo.f21131g);
        } catch (Exception unused) {
        }
    }
}
