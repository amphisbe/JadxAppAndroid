package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.core.fid.Constants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CjQ {
    private static final AtomicReference<Boolean> ZAy = new AtomicReference<>(null);
    private static final AtomicReference<String> ed = new AtomicReference<>(null);

    private static boolean CjQ(Context context) {
        try {
            Class.forName("com.unity3d.player.UnityPlayerActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libunity.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static PackageInfo HFI(Context context) {
        try {
            return WebView.getCurrentWebViewPackage();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static boolean JEb(Context context) {
        try {
            Class.forName("io.flutter.embedding.android.FlutterActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libflutter.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static String JXf(Context context) {
        try {
            return String.valueOf(context.getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void ZAy(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (ed()) {
                com.bytedance.sdk.openadsdk.core.JXf jXfZAy = com.bytedance.sdk.openadsdk.core.JXf.ZAy();
                jXfZAy.ZAy("w_ver", ys(context));
                jXfZAy.ZAy("bp", ed(context));
                jXfZAy.ZAy("is_fold", qQ(context) ? 1 : 0);
                jXfZAy.ZAy("abi", ZAy());
                jXfZAy.ZAy("t_ver", JXf(context));
                jXfZAy.ZAy(CampaignEx.JSON_KEY_AAB, pc(context));
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean cMH(Context context) {
        try {
            Class.forName("com.facebook.react.ReactActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libreactnativejni.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static int ed(Context context) {
        if (CjQ(context)) {
            return 1;
        }
        if (JEb(context)) {
            return 2;
        }
        return cMH(context) ? 3 : 4;
    }

    private static PackageInfo par(Context context) {
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int pc(Context context) {
        try {
            Class.forName("com.google.android.play.core.splitinstall.SplitInstallManager");
            return 1;
        } catch (ClassNotFoundException unused) {
            return 0;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean qQ(android.content.Context r13) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.CjQ.qQ(android.content.Context):boolean");
    }

    public static String ys(Context context) {
        try {
            AtomicReference<String> atomicReference = ed;
            String str = atomicReference.get();
            if (str != null) {
                return str;
            }
            PackageInfo packageInfoHFI = HFI(context);
            String str2 = packageInfoHFI != null ? packageInfoHFI.versionName : "";
            while (!atomicReference.compareAndSet(null, str2) && atomicReference.get() == null) {
            }
            return str2;
        } catch (Throwable unused) {
            AtomicReference<String> atomicReference2 = ed;
            while (!atomicReference2.compareAndSet(null, "") && atomicReference2.get() == null) {
            }
            return "";
        }
    }

    private static boolean HFI() {
        if (qQ()) {
            return true;
        }
        String[] strArr = {"V2330", "V2178A", "V2229A", "V2303A", "V2337A", "V2256A", "V2266A"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i7 = 0; i7 < 7; i7++) {
                    if (lowerCase.contains(strArr[i7].toLowerCase())) {
                        return true;
                    }
                }
                if (ed()) {
                    String strJXf = JXf();
                    if (TextUtils.isEmpty(strJXf)) {
                        return false;
                    }
                    for (String str : strJXf.split(",")) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean pc() {
        if (par()) {
            return true;
        }
        String[] strArr = {"sm-f9000", "sm-f9160", "sm-f9260", "sm-f9360", "sm-f9460", "sm-f9560", "sm-f7000", "sm-f7070", "sm-f7110", "sm-f7210", "sm-f7310", "sm-f7410"};
        String[] strArr2 = {"winner", "f2q", "q2q", "q4q", "q5q", "q6q", "bloomq", "bloomxq", "b2q", "b4q", "b5q", "b6q"};
        try {
            String lowerCase = Build.DEVICE.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i7 = 0; i7 < 12; i7++) {
                    if (lowerCase.contains(strArr2[i7])) {
                        return true;
                    }
                }
            }
            String lowerCase2 = Build.MODEL.toLowerCase();
            if (TextUtils.isEmpty(lowerCase2)) {
                return false;
            }
            for (int i9 = 0; i9 < 12; i9++) {
                if (lowerCase2.contains(strArr[i9])) {
                    return true;
                }
            }
            if (ed()) {
                String strZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("fold_config", "fold_samung", "");
                if (TextUtils.isEmpty(strZAy)) {
                    return false;
                }
                for (String str : strZAy.split(",")) {
                    if (lowerCase2.contains(str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean CjQ() {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, "persist.sys.muiltdisplay_type", 0)).intValue() == 2;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("BED", "isXiaomiFold return false " + th.getMessage());
            return false;
        }
    }

    private static boolean JEb() {
        if (cMH()) {
            return true;
        }
        String[] strArr = {"CPH2439", "CPH2437", "CPH2499", "CPH2519", "PEUM00", "PGU110", "PGT110", "PHN110", "PHT110"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i7 = 0; i7 < 9; i7++) {
                    if (lowerCase.contains(strArr[i7].toLowerCase())) {
                        return true;
                    }
                }
                if (ed()) {
                    String strJXf = JXf();
                    if (TextUtils.isEmpty(strJXf)) {
                        return false;
                    }
                    for (String str : strJXf.split(",")) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String JXf() {
        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("fold_config", "fold_default", "");
    }

    private static boolean cMH() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object objInvoke = cls.getDeclaredMethod("hasFeature", String.class).invoke(cls.getMethod(Constants.GET_INSTANCE, null).invoke(null, null), "oplus.hardware.type.fold");
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (ClassNotFoundException e2) {
            e = e2;
            com.bytedance.sdk.component.utils.VN.JXf("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (IllegalAccessException e10) {
            e = e10;
            com.bytedance.sdk.component.utils.VN.JXf("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (NoSuchMethodException e11) {
            e = e11;
            com.bytedance.sdk.component.utils.VN.JXf("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (InvocationTargetException e12) {
            e = e12;
            com.bytedance.sdk.component.utils.VN.JXf("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean ed() {
        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("fold_config", "enable", 0) == 1;
    }

    private static boolean par() {
        try {
            Class<?> cls = Class.forName("com.samsung.android.feature.SemFloatingFeature");
            Object objInvoke = cls.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
            Method declaredMethod = cls.getDeclaredMethod("getString", String.class);
            if ("TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD"))) {
                return true;
            }
            return "TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FLIP"));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("PAG_BANNER", "get ss fold device error: " + e2.getMessage());
            return false;
        }
    }

    private static boolean ys() {
        if (CjQ()) {
            return true;
        }
        String[] strArr = {"M2011J18C", "22061218C", "2308CPXD0C", "24072PX77C", "2405CPX3DC", "2405CPX3DG"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i7 = 0; i7 < 6; i7++) {
                    if (lowerCase.contains(strArr[i7])) {
                        return true;
                    }
                }
                if (ed()) {
                    String strJXf = JXf();
                    if (TextUtils.isEmpty(strJXf)) {
                        return false;
                    }
                    for (String str : strJXf.split(",")) {
                        if (lowerCase.contains(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String ZAy() {
        try {
            return Build.SUPPORTED_ABIS[0];
        } catch (Exception unused) {
            return "";
        }
    }

    public static void ZAy(JSONObject jSONObject, Context context) {
        if (context == null) {
            return;
        }
        try {
            if (ed()) {
                com.bytedance.sdk.openadsdk.core.JXf jXfZAy = com.bytedance.sdk.openadsdk.core.JXf.ZAy();
                String strEd = jXfZAy.ed("md", com.bytedance.sdk.openadsdk.core.JEb.ed().qQ());
                if (!TextUtils.isEmpty(strEd)) {
                    jSONObject.put("md", strEd);
                }
                int iEd = jXfZAy.ed("bp", ed(context));
                if (iEd != 4) {
                    jSONObject.put("bp", iEd);
                }
                String strEd2 = jXfZAy.ed("t_ver", JXf(context));
                if (!TextUtils.isEmpty(strEd2)) {
                    jSONObject.put("t_ver", strEd2);
                }
                jSONObject.put("is_fold", jXfZAy.ed("is_fold", qQ(context) ? 1 : 0));
                jSONObject.put(CampaignEx.JSON_KEY_AAB, jXfZAy.ed(CampaignEx.JSON_KEY_AAB, pc(context)));
                String strEd3 = jXfZAy.ed("w_ver", ys(context));
                if (!TextUtils.isEmpty(strEd3)) {
                    jSONObject.put("w_ver", strEd3);
                }
                String strEd4 = jXfZAy.ed("abi", ZAy());
                if (TextUtils.isEmpty(strEd4)) {
                    return;
                }
                jSONObject.put("abi", strEd4);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean qQ() {
        try {
            return "foldable".equals(Class.forName("android.util.FtDeviceInfo").getMethod("getDeviceType", null).invoke(null, null));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("BED", "isVIVOFoldDevice return false " + th.getMessage());
            return false;
        }
    }
}
