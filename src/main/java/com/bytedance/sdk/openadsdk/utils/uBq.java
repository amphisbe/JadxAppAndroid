package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class uBq {
    private static final Map<String, uBq> ZAy = new HashMap();
    private SharedPreferences ed;

    private uBq(String str, Context context) {
        if (context != null) {
            this.ed = context.getSharedPreferences(str, 0);
        }
    }

    public static uBq ZAy(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, uBq> map = ZAy;
        uBq ubq = map.get(str);
        if (ubq == null) {
            synchronized (uBq.class) {
                if (ubq == null) {
                    try {
                        ubq = new uBq(str, com.bytedance.sdk.openadsdk.core.uLe.ZAy());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                map.put(str, ubq);
            }
        }
        return ubq;
    }

    public String ZAy(String str, String str2) {
        try {
            return this.ed.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void ZAy(String str) {
        try {
            this.ed.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
