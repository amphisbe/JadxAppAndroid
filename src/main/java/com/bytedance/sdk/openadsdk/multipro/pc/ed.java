package com.bytedance.sdk.openadsdk.multipro.pc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.ZAy;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.JEb;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class ed {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> ZAy;

    public static Map<String, ?> JXf(Context context, String str) {
        SharedPreferences sharedPreferencesZAy = ZAy(context, str);
        if (sharedPreferencesZAy == null) {
            return null;
        }
        return sharedPreferencesZAy.getAll();
    }

    public static SharedPreferences ZAy(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(ZAy(str), 0);
        } catch (Throwable th) {
            VN.JXf("SPMultiHelperImpl", "getSharedPreferences error ", th.getMessage());
            return null;
        }
    }

    private static void ed(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = ZAy;
        if (softReference == null || softReference.get() == null || (map = ZAy.get().get(ZAy(str))) == null) {
            return;
        }
        map.clear();
    }

    private static String ZAy(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static Object ZAy(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = ZAy;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(ZAy(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static Object ed(Context context, String str, String str2, String str3) {
        String strZAy = ZAy(str);
        if (!ZAy(context, strZAy, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return ZAy.ZAy(context, strZAy, str2, (String) null);
        }
        if (str3.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(ZAy.ZAy(context, strZAy, str2, false));
        }
        if (str3.equalsIgnoreCase("int")) {
            return Integer.valueOf(ZAy.ZAy(context, strZAy, str2, 0));
        }
        if (str3.equalsIgnoreCase(Constants.LONG)) {
            return Long.valueOf(ZAy.ZAy(context, strZAy, str2, 0L));
        }
        if (str3.equalsIgnoreCase("float")) {
            return Float.valueOf(ZAy.ZAy(context, strZAy, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return ZAy.ZAy(context, strZAy, str2, (String) null);
        }
        return null;
    }

    private static void ZAy(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = ZAy;
        if (softReference == null || softReference.get() == null) {
            ZAy = new SoftReference<>(new ConcurrentHashMap());
        }
        String strZAy = ZAy(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = ZAy.get();
        if (concurrentHashMap.get(strZAy) == null) {
            concurrentHashMap.put(strZAy, new HashMap());
        }
        concurrentHashMap.get(strZAy).put(str2, obj);
    }

    public static synchronized <T> void ZAy(Context context, String str, String str2, T t10) {
        String strZAy = ZAy.ZAy(str, str2);
        if (JEb.qQ(strZAy)) {
            com.bytedance.sdk.component.ZAy ZAy2 = com.bytedance.sdk.component.ZAy.ZAy(context, strZAy);
            if (t10.equals(ZAy(strZAy, str2))) {
                return;
            }
            ZAy.JXf jXfEd = ZAy2.ed();
            ZAy(jXfEd, str2, (Object) t10);
            jXfEd.apply();
            ZAy(strZAy, str2, t10);
            return;
        }
        SharedPreferences sharedPreferencesZAy = ZAy(context, strZAy);
        if (sharedPreferencesZAy == null) {
            return;
        }
        if (t10.equals(ZAy(strZAy, str2))) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesZAy.edit();
        ZAy(editorEdit, str2, t10);
        editorEdit.apply();
        ZAy(strZAy, str2, t10);
    }

    public static void ed(Context context, String str, String str2) {
        try {
            String strZAy = ZAy.ZAy(str, str2);
            if (JEb.qQ(strZAy)) {
                com.bytedance.sdk.component.ZAy.ZAy(context, strZAy).ed().remove(str2).apply();
                return;
            }
            SharedPreferences sharedPreferencesZAy = ZAy(context, strZAy);
            if (sharedPreferencesZAy == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesZAy.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = ZAy;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            Map<String, Object> map = ZAy.get().get(ZAy(strZAy));
            if (map != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void ed(Context context, String str) {
        if (JEb.qQ(str)) {
            com.bytedance.sdk.component.ZAy.ZAy(context, str).ed().clear().apply();
            ed(str);
            return;
        }
        SharedPreferences sharedPreferencesZAy = ZAy(context, str);
        if (sharedPreferencesZAy == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesZAy.edit();
        editorEdit.clear();
        editorEdit.apply();
        ed(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void ZAy(SharedPreferences.Editor editor, String str, T t10) {
        if (t10 instanceof Integer) {
            editor.putInt(str, ((Integer) t10).intValue());
        }
        if (t10 instanceof Long) {
            editor.putLong(str, ((Long) t10).longValue());
        }
        if (t10 instanceof Float) {
            editor.putFloat(str, ((Float) t10).floatValue());
        }
        if (t10 instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t10).booleanValue());
        }
        if (t10 instanceof String) {
            editor.putString(str, (String) t10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void ZAy(ZAy.JXf jXf, String str, T t10) {
        if (t10 instanceof Integer) {
            jXf.putInt(str, ((Integer) t10).intValue());
        }
        if (t10 instanceof Long) {
            jXf.putLong(str, ((Long) t10).longValue());
        }
        if (t10 instanceof Float) {
            jXf.putFloat(str, ((Float) t10).floatValue());
        }
        if (t10 instanceof Boolean) {
            jXf.putBoolean(str, ((Boolean) t10).booleanValue());
        }
        if (t10 instanceof String) {
            jXf.putString(str, (String) t10);
        }
    }

    public static String ZAy(Context context, String str, String str2, String str3) {
        Object objZAy = ZAy(str, str2);
        if (objZAy != null) {
            return String.valueOf(objZAy);
        }
        Object objEd = ed(context, str, str2, str3);
        ZAy(str, str2, objEd);
        return String.valueOf(objEd);
    }

    public static boolean ZAy(Context context, String str, String str2) {
        String strZAy = ZAy.ZAy(str, str2);
        if (JEb.qQ(strZAy)) {
            return com.bytedance.sdk.component.ZAy.ZAy(context, strZAy).ZAy(str2);
        }
        SharedPreferences sharedPreferencesZAy = ZAy(context, strZAy);
        return sharedPreferencesZAy != null && sharedPreferencesZAy.contains(str2);
    }
}
