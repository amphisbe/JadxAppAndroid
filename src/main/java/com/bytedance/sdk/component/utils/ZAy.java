package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0089ZAy {
        static final Random ZAy = ZAy.JXf();
    }

    public static String JXf(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strZAy = ZAy(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strZAy == null) ? str : com.bytedance.sdk.component.pc.ZAy.ed(str.substring(49), strSubstring, strZAy);
    }

    public static JSONObject ZAy(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : ZAy(jSONObject.toString());
    }

    public static String ed(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strZAy = ZAy();
        String strZAy2 = ZAy(strZAy, 32);
        String strEd = ed();
        return AbstractC4549a.h("3", strZAy, strEd, (strZAy2 == null || strEd == null) ? null : com.bytedance.sdk.component.pc.ZAy.ZAy(str, strEd, strZAy2));
    }

    public static JSONObject ZAy(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String strEd = ed(str);
                if (!TextUtils.isEmpty(strEd)) {
                    jSONObject.put(PglCryptUtils.KEY_MESSAGE, strEd);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable unused) {
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
                jSONObject.put("cypher", 0);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return jSONObject;
    }

    public static Random JXf() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public static String ZAy() {
        String strZAy = ZAy(16);
        if (strZAy == null || strZAy.length() != 32) {
            return null;
        }
        return strZAy;
    }

    public static String ed() {
        String strZAy = ZAy(8);
        if (strZAy == null || strZAy.length() != 16) {
            return null;
        }
        return strZAy;
    }

    public static String ZAy(String str, int i7) {
        if (str == null || str.length() != i7) {
            return null;
        }
        int i9 = i7 / 2;
        return str.substring(i9, i7) + str.substring(0, i9);
    }

    public static String ZAy(int i7) {
        try {
            byte[] bArr = new byte[i7];
            C0089ZAy.ZAy.nextBytes(bArr);
            return ys.ZAy(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
