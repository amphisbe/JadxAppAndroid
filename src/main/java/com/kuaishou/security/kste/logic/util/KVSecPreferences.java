package com.kuaishou.security.kste.logic.util;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public class KVSecPreferences {
    public static final String CONFIG_NAME = "kste_sp_config";
    public final SharedPreferences.Editor mEditor;
    public final SharedPreferences mPref;

    public KVSecPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(CONFIG_NAME, 0);
        this.mPref = sharedPreferences;
        this.mEditor = sharedPreferences.edit();
    }

    public boolean decodeBool(String str, boolean z3) {
        return this.mPref.getBoolean(str, z3);
    }

    public int decodeInt(String str, int i7) {
        return this.mPref.getInt(str, i7);
    }

    public String decodeString(String str, String str2) {
        return this.mPref.getString(str, str2);
    }

    public void encode(String str, int i7) {
        this.mEditor.putInt(str, i7);
        this.mEditor.commit();
    }

    public void encode(String str, String str2) {
        this.mEditor.putString(str, str2);
        this.mEditor.commit();
    }

    public void encode(String str, boolean z3) {
        this.mEditor.putBoolean(str, z3);
        this.mEditor.commit();
    }
}
