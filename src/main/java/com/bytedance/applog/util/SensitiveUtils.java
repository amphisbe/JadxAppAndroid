package com.bytedance.applog.util;

import android.content.Context;
import com.bytedance.applog.Level;
import com.bytedance.bdtracker.q3;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SensitiveUtils {
    public static final String CHANNEL_APP_KEY = "";

    public static void addSensitiveParamsForUrlQuery(q3 q3Var, StringBuilder sb2, JSONObject jSONObject) {
    }

    public static void appendSensitiveParams(q3 q3Var, JSONObject jSONObject, Map<String, String> map, boolean z3, Level level) {
    }

    public static String getMacAddress(Context context) {
        return "02:00:00:00:00:00";
    }

    public static String getMacAddressFromSystem(Context context) {
        return "02:00:00:00:00:00";
    }

    public static JSONArray getMultiImeiFallback(Context context) {
        return new JSONArray();
    }

    public static JSONArray getMultiImeiFromSystem(Context context) {
        return new JSONArray();
    }

    public static String getSerialNumber(Context context) {
        return null;
    }

    public static String[] getSimSerialNumbers(Context context) {
        return null;
    }

    public static boolean validMultiImei(String str) {
        return false;
    }

    public static boolean validMultiImei(JSONArray jSONArray) {
        return false;
    }
}
