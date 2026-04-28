package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public static long a(String str) {
        SharedPreferences sharedPreferencesA = a();
        if (sharedPreferencesA == null) {
            return 0L;
        }
        return sharedPreferencesA.getLong(str, 0L);
    }

    public static void b(String str, String str2) {
        SharedPreferences sharedPreferencesA = a();
        if (sharedPreferencesA != null) {
            sharedPreferencesA.edit().putString(str, str2).apply();
        }
    }

    @Nullable
    public static SharedPreferences a() {
        Context contextA = l.a();
        if (contextA == null) {
            return null;
        }
        return contextA.getSharedPreferences("pssdk", 0);
    }

    public static String a(String str, String str2) {
        SharedPreferences sharedPreferencesA = a();
        return sharedPreferencesA == null ? str2 : sharedPreferencesA.getString(str, str2);
    }
}
