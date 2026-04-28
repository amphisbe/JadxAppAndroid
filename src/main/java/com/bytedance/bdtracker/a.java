package com.bytedance.bdtracker;

import android.content.SharedPreferences;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static StringBuilder a(String str) {
        return AbstractC4428f.b(str);
    }

    public static void a(SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.edit().putString(str, str2).apply();
    }
}
