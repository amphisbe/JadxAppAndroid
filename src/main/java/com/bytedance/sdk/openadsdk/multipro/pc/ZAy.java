package com.bytedance.sdk.openadsdk.multipro.pc;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.HFI;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.video.bt.component.e;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static HashSet<String> ZAy = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.pc.ZAy.1
        {
            add(MBridgeConstans.APP_ID);
            add("tt_gdpr");
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    private static Context JXf() {
        return uLe.ZAy();
    }

    public static boolean ZAy() {
        return uLe.ZAy() != null;
    }

    private static HFI ed() {
        try {
            if (ZAy()) {
                return com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String pc() {
        return e.i(new StringBuilder(), com.bytedance.sdk.openadsdk.multipro.pc.ed, "/t_sp/");
    }

    public static synchronized void ZAy(String str, String str2, Boolean bool) {
        if (ZAy()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                    ed.ZAy(JXf(), str, str2, bool);
                    return;
                }
                HFI hfiEd = ed();
                if (hfiEd != null) {
                    Uri uri = Uri.parse(pc() + "boolean/" + str2 + ed(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, bool);
                    hfiEd.ZAy(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static String ed(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=".concat(String.valueOf(str));
    }

    public static String ed(String str, String str2, String str3) {
        if (!ZAy()) {
            return str3;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return ZAy(JXf(), str, str2, str3);
        }
        HFI hfiEd = ed();
        if (hfiEd != null) {
            String strZAy = hfiEd.ZAy(Uri.parse(pc() + "string/" + str2 + ed(str)));
            if (strZAy != null && !strZAy.equals("null")) {
                return strZAy;
            }
        }
        return str3;
    }

    public static void ed(String str, String str2) {
        if (ZAy()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                    ed.ed(JXf(), str, str2);
                    return;
                }
                HFI hfiEd = ed();
                if (hfiEd != null) {
                    hfiEd.ZAy(Uri.parse(pc() + "long/" + str2 + ed(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void ZAy(String str, String str2, String str3) {
        if (ZAy()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                    ed.ZAy(JXf(), str, str2, str3);
                    return;
                }
                HFI hfiEd = ed();
                if (hfiEd != null) {
                    Uri uri = Uri.parse(pc() + "string/" + str2 + ed(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, str3);
                    hfiEd.ZAy(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void ZAy(String str, String str2, Integer num) {
        if (ZAy()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                    ed.ZAy(JXf(), str, str2, num);
                    return;
                }
                HFI hfiEd = ed();
                if (hfiEd != null) {
                    Uri uri = Uri.parse(pc() + "int/" + str2 + ed(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, num);
                    hfiEd.ZAy(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void ZAy(String str, String str2, Long l9) {
        if (ZAy()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                    ed.ZAy(JXf(), str, str2, l9);
                    return;
                }
                HFI hfiEd = ed();
                if (hfiEd != null) {
                    Uri uri = Uri.parse(pc() + "long/" + str2 + ed(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, l9);
                    hfiEd.ZAy(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String ZAy(Context context, String str, String str2, String str3) {
        String strZAy = ZAy(str, str2);
        if (JEb.qQ(strZAy)) {
            return com.bytedance.sdk.component.ZAy.ZAy(context, strZAy).ZAy(str2, str3);
        }
        SharedPreferences sharedPreferencesZAy = ed.ZAy(context, strZAy);
        return sharedPreferencesZAy == null ? str3 : sharedPreferencesZAy.getString(str2, str3);
    }

    public static String ZAy(String str, String str2) {
        return ZAy.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static int ZAy(String str, String str2, int i7) {
        if (!ZAy()) {
            return i7;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return ZAy(JXf(), str, str2, i7);
        }
        HFI hfiEd = ed();
        if (hfiEd != null) {
            String strZAy = hfiEd.ZAy(Uri.parse(pc() + "int/" + str2 + ed(str)));
            if (strZAy != null && !strZAy.equals("null")) {
                return Integer.parseInt(strZAy);
            }
        }
        return i7;
    }

    public static int ZAy(Context context, String str, String str2, int i7) {
        String strZAy = ZAy(str, str2);
        if (JEb.qQ(strZAy)) {
            return com.bytedance.sdk.component.ZAy.ZAy(context, strZAy).ZAy(str2, i7);
        }
        SharedPreferences sharedPreferencesZAy = ed.ZAy(context, strZAy);
        return sharedPreferencesZAy == null ? i7 : sharedPreferencesZAy.getInt(str2, i7);
    }

    public static float ZAy(Context context, String str, String str2, float f5) {
        String strZAy = ZAy(str, str2);
        if (JEb.qQ(strZAy)) {
            return com.bytedance.sdk.component.ZAy.ZAy(context, strZAy).ZAy(str2, f5);
        }
        SharedPreferences sharedPreferencesZAy = ed.ZAy(context, strZAy);
        return sharedPreferencesZAy == null ? f5 : sharedPreferencesZAy.getFloat(str2, f5);
    }

    public static boolean ZAy(String str, String str2, boolean z3) {
        if (!ZAy()) {
            return z3;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return ZAy(JXf(), str, str2, z3);
        }
        HFI hfiEd = ed();
        if (hfiEd != null) {
            String strZAy = hfiEd.ZAy(Uri.parse(pc() + "boolean/" + str2 + ed(str)));
            if (strZAy != null && !strZAy.equals("null")) {
                return Boolean.parseBoolean(strZAy);
            }
        }
        return z3;
    }

    public static boolean ZAy(Context context, String str, String str2, boolean z3) {
        String strZAy = ZAy(str, str2);
        if (JEb.qQ(strZAy)) {
            return com.bytedance.sdk.component.ZAy.ZAy(context, strZAy).ZAy(str2, z3);
        }
        SharedPreferences sharedPreferencesZAy = ed.ZAy(context, strZAy);
        return sharedPreferencesZAy == null ? z3 : sharedPreferencesZAy.getBoolean(str2, z3);
    }

    public static long ZAy(String str, String str2, long j) {
        if (!ZAy()) {
            return j;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return ZAy(JXf(), str, str2, j);
        }
        HFI hfiEd = ed();
        if (hfiEd != null) {
            String strZAy = hfiEd.ZAy(Uri.parse(pc() + "long/" + str2 + ed(str)));
            if (strZAy != null && !strZAy.equals("null")) {
                return Long.parseLong(strZAy);
            }
        }
        return j;
    }

    public static long ZAy(Context context, String str, String str2, long j) {
        String strZAy = ZAy(str, str2);
        if (JEb.qQ(strZAy)) {
            return com.bytedance.sdk.component.ZAy.ZAy(context, strZAy).ZAy(str2, j);
        }
        SharedPreferences sharedPreferencesZAy = ed.ZAy(context, strZAy);
        return sharedPreferencesZAy == null ? j : sharedPreferencesZAy.getLong(str2, j);
    }

    public static void ZAy(String str) {
        if (ZAy()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                    ed.ed(JXf(), str);
                    return;
                }
                HFI hfiEd = ed();
                if (hfiEd != null) {
                    hfiEd.ZAy(Uri.parse(pc() + "clean" + ed(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
