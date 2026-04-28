package com.kuaishou.weapon.p0;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21364a = "bGlidmErKw==";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21365b = "WnBvc2VkQnJpZGdlLmphcg==";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f21366c = "bGlienBvc2VkX2FydC5zbw==";

    public static Integer a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.length() <= 0) {
                return null;
            }
            String str = new String(c.a(f21365b.getBytes(), 2));
            byte[] bArrA = c.a(f21366c.getBytes(), 2);
            return (bArrA == null || !a(jSONArray, str, new String(bArrA))) ? null : 1;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Integer b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.length() <= 0) {
                return null;
            }
            String str = new String(c.a(f21364a.getBytes(), 2));
            return (str.length() <= 1 || !a(jSONArray, str)) ? null : 1;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(JSONArray jSONArray, String str) {
        try {
            if (jSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    if (((String) jSONArray.get(i7)).contains(str)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean a(JSONArray jSONArray, String str, String str2) {
        try {
            if (jSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    String str3 = (String) jSONArray.get(i7);
                    if (str3.contains(str) || str3.contains(str2)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
