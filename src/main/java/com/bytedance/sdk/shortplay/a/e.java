package com.bytedance.sdk.shortplay.a;

import android.util.Log;
import com.bytedance.sdk.shortplay.api.PSSDK;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static void a(Object obj) {
        Log.w("PSSDK1600", obj != null ? obj.toString() : "null");
    }

    public static void a(String str, Throwable th) {
        Log.e("PSSDK1600", str, th);
    }

    public static void a(Object... objArr) {
        PSSDK.Config configB = l.b();
        if (configB != null && configB.debug) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb2.append(obj);
                } else {
                    sb2.append("null");
                }
                sb2.append(" ");
            }
            Log.d("PSSDK1600", sb2.toString());
        }
    }
}
