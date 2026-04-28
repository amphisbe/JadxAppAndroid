package com.kuaishou.weapon.p0;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.LocaleList;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kwad.sdk.datacollection.KsSafetyPrivateDataController;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f21083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f21084b;

    public static String a() {
        return null;
    }

    public static double b() {
        try {
            String strC = c(KsSafetyPrivateDataController.getInstance().getLocation());
            if (!TextUtils.isEmpty(strC) && !strC.startsWith("RISK")) {
                return new JSONObject(strC).getDouble("latitude");
            }
            return -1.0d;
        } catch (Throwable unused) {
            return -1.0d;
        }
    }

    public static double c() {
        try {
            String strC = c(KsSafetyPrivateDataController.getInstance().getLocation());
            if (!TextUtils.isEmpty(strC) && !strC.startsWith("RISK")) {
                return new JSONObject(strC).getDouble("longitude");
            }
            return -1.0d;
        } catch (Throwable unused) {
            return -1.0d;
        }
    }

    public static String d() {
        try {
            String strC = c(KsSafetyPrivateDataController.getInstance().getBaseStationInfo());
            if (!TextUtils.isEmpty(strC) && !strC.startsWith("RISK")) {
                JSONObject jSONObject = new JSONObject(strC);
                return jSONObject.getString("cellId") + ", " + jSONObject.getString("lac");
            }
            return strC;
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String e() {
        try {
            String strC = c(KsSafetyPrivateDataController.getInstance().getAppList());
            if (!TextUtils.isEmpty(strC)) {
                strC.startsWith("RISK");
            }
            return strC;
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String f(Context context) {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getAndroidID());
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String g() {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getIp());
        } catch (Throwable unused) {
            return bg.f21097c;
        }
    }

    public static String h() {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getMac());
        } catch (Throwable unused) {
            return bg.f21097c;
        }
    }

    public static String i() {
        try {
            Locale locale = Locale.getDefault();
            return locale.getLanguage() + "-" + locale.getCountry();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String j() {
        Locale locale = LocaleList.getDefault().get(0);
        return locale.getLanguage() + "-" + locale.getCountry();
    }

    public static String k() {
        return "ANDROID_" + Build.VERSION.RELEASE;
    }

    public static String l() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.MANUFACTURER);
        sb2.append("(");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, Build.MODEL, ")");
    }

    public static String m() {
        return "ANDROID_PHONE";
    }

    public static String n(Context context) {
        return bg.f21098d;
    }

    public static String o(Context context) {
        return bg.f21097c;
    }

    public static String p(Context context) {
        return bg.f21095a;
    }

    public static String q(Context context) {
        try {
            if (TextUtils.isEmpty(f21083a)) {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                f21084b = (String) packageInfo.applicationInfo.loadLabel(context.getPackageManager());
                f21083a = packageInfo.versionName;
            }
        } catch (Throwable unused) {
        }
        return f21083a;
    }

    public static String r(Context context) {
        return f21084b;
    }

    public static String s(Context context) {
        try {
            return context.getPackageName();
        } catch (Throwable unused) {
            return "";
        }
    }

    @TargetApi(23)
    public static int t(Context context) {
        try {
            String strC = c(KsSafetyPrivateDataController.getInstance().getSimCardPhoneCount());
            if (!TextUtils.isEmpty(strC) && !strC.startsWith("RISK")) {
                return Integer.parseInt(strC);
            }
            return -1;
        } catch (Throwable unused) {
            return -2;
        }
    }

    @TargetApi(22)
    public static int u(Context context) {
        try {
            String strC = c(KsSafetyPrivateDataController.getInstance().getSimCardActivePhoneCount());
            if (!TextUtils.isEmpty(strC) && !strC.startsWith("RISK")) {
                return Integer.parseInt(strC);
            }
            return -1;
        } catch (Throwable unused) {
            return -2;
        }
    }

    public static String v(Context context) {
        return bg.f21097c;
    }

    public static String w(Context context) {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getOaid());
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String x(Context context) {
        StringBuilder sb2 = new StringBuilder();
        try {
            PackageManager packageManager = context.getPackageManager();
            String[] strArr = {"android.hardware.camera", "android.hardware.camera.autofocus", "android.hardware.camera.flash", "android.hardware.location", "android.hardware.location.gps", "android.hardware.location.network", "android.hardware.microphone", "android.hardware.sensor.compass", "android.hardware.sensor.accelerometer", "android.hardware.sensor.light", "android.hardware.sensor.proximity", "android.hardware.telephony", "android.hardware.telephony.cdma", "android.hardware.telephony.gsm", "android.hardware.touchscreen", "android.hardware.touchscreen.multitouch", "android.hardware.touchscreen.multitouch.distinct", "android.hardware.camera.front", "android.hardware.wifi", "android.hardware.bluetooth", "android.hardware.nfc", "android.hardware.fingerprint", "android.hardware.biometrics.face", "android.hardware.screen.portrait", "android.hardware.screen.landscape", "android.hardware.faketouch", "android.hardware.audio.output"};
            for (int i7 = 0; i7 < 27; i7++) {
                sb2.append(packageManager.hasSystemFeature(strArr[i7]) ? "1" : "0");
            }
        } catch (Exception unused) {
        }
        return sb2.toString();
    }

    public static String y(Context context) {
        Iterator<String> itKeys;
        try {
            StringBuilder sb2 = new StringBuilder();
            JSONObject jSONObjectZ = z(context);
            if (jSONObjectZ != null && (itKeys = jSONObjectZ.keys()) != null) {
                String str = "";
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObjectZ.getString(next);
                    sb2.append(str);
                    sb2.append(next);
                    sb2.append("=");
                    sb2.append(string);
                    str = ";";
                }
                return sb2.toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static JSONObject z(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = WeaponHI.sUserId;
            String strM = m();
            String str2 = WeaponHI.sChannel;
            String strL = l();
            String strK = k();
            String strEncode = "";
            jSONObject.put("userId", TextUtils.isEmpty(str) ? "" : URLEncoder.encode(str, "UTF-8"));
            jSONObject.put("platform", TextUtils.isEmpty(strM) ? "" : URLEncoder.encode(strM, "UTF-8"));
            jSONObject.put("channel", TextUtils.isEmpty(str2) ? "" : URLEncoder.encode(str2, "UTF-8"));
            try {
                if (h.a(context, "re_po_rt").e("a1_p_s_p_s")) {
                    jSONObject.put("mod", TextUtils.isEmpty(strL) ? "" : URLEncoder.encode(strL, "UTF-8"));
                    if (!TextUtils.isEmpty(strK)) {
                        strEncode = URLEncoder.encode(strK, "UTF-8");
                    }
                } else {
                    jSONObject.put("mod", "");
                }
                jSONObject.put("sysver", strEncode);
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    public static String a(AccessibilityServiceInfo accessibilityServiceInfo) {
        String id = accessibilityServiceInfo.getId();
        int iLastIndexOf = id.lastIndexOf("/");
        return iLastIndexOf > 0 ? id.substring(0, iLastIndexOf) : id;
    }

    public static int b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return new JSONObject(str).getBoolean("userSet") ? 1 : 0;
        } catch (Throwable unused) {
            return -2;
        }
    }

    public static String c(Context context) {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getIMEI());
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String d(Context context) {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getIMSI());
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String e(Context context) {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getIccId());
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static JSONArray f() {
        try {
            String strC = c(KsSafetyPrivateDataController.getInstance().getWifiList());
            if (!TextUtils.isEmpty(strC) && !strC.startsWith("RISK")) {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray(strC);
                for (int i7 = 0; i7 < jSONArray2.length(); i7++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("1", jSONArray2.getJSONObject(i7).getString("ssid"));
                    jSONObject.put("2", jSONArray2.getJSONObject(i7).getString("bssid"));
                    jSONArray.put(jSONObject);
                }
                return jSONArray;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean g(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean h(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String i(Context context) {
        try {
            List<InputMethodInfo> inputMethodList = ((InputMethodManager) context.getSystemService("input_method")).getInputMethodList();
            StringBuilder sb2 = new StringBuilder();
            Iterator<InputMethodInfo> it = inputMethodList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getId());
                sb2.append(";");
            }
            if (TextUtils.isEmpty(sb2)) {
                return bg.f21097c;
            }
            String string = sb2.toString();
            return string.endsWith(";") ? string.substring(0, string.length() - 1) : string;
        } catch (Exception unused) {
            return bg.f21098d;
        }
    }

    public static String j(Context context) {
        List<InputMethodInfo> enabledInputMethodList;
        ActivityInfo activityInfo;
        if (context == null) {
            return "";
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
            if (string == null) {
                string = "null";
            }
            String string2 = "1=" + string + ";";
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager != null && (enabledInputMethodList = inputMethodManager.getEnabledInputMethodList()) != null) {
                string2 = string2 + "2=";
                int i7 = -1;
                for (InputMethodInfo inputMethodInfo : enabledInputMethodList) {
                    String packageName = inputMethodInfo.getPackageName();
                    if (packageName == null) {
                        packageName = "null";
                    }
                    String settingsActivity = inputMethodInfo.getSettingsActivity();
                    if (settingsActivity == null) {
                        settingsActivity = "null";
                    }
                    if (packageManager != null) {
                        try {
                            if (!packageName.equals("null") && !settingsActivity.equals("null") && (activityInfo = packageManager.getActivityInfo(new ComponentName(packageName, settingsActivity), 0)) != null) {
                                i7 = activityInfo.launchMode;
                            }
                        } catch (Exception unused) {
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string2);
                    sb2.append(packageName);
                    sb2.append("-");
                    sb2.append(settingsActivity);
                    sb2.append("-");
                    sb2.append(String.format("%d", Integer.valueOf(i7)));
                    sb2.append(";");
                    string2 = sb2.toString();
                }
            }
            return string2;
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String k(Context context) {
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled", 0) != 1) {
                return bg.f21099e;
            }
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            return TextUtils.isEmpty(string) ? bg.f21097c : string;
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String m(Context context) {
        StringBuilder sb2;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        StringBuilder sb3 = null;
        if (accessibilityManager == null) {
            return null;
        }
        try {
            if (!accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1)) == null || enabledAccessibilityServiceList.size() <= 0) {
                sb2 = null;
            } else {
                sb2 = new StringBuilder();
                try {
                    Iterator<AccessibilityServiceInfo> it = enabledAccessibilityServiceList.iterator();
                    while (it.hasNext()) {
                        String strA = a(it.next());
                        if (sb2.indexOf(strA) == -1) {
                            sb2.append(strA);
                            sb2.append("|");
                        }
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
        if (sb2 == null) {
            return null;
        }
        if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == '|') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        sb3 = sb2;
        return sb3.toString();
    }

    public static String a(Context context) {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getIMEI());
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String b(Context context) {
        try {
            return c(KsSafetyPrivateDataController.getInstance().getIMEI());
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(str);
            int i7 = jSONObject.getInt("errorCode");
            return i7 == 0 ? jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.VALUE) : i7 == 3 ? bg.f21097c : i7 == 1 ? bg.f21095a : bg.f21098d;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String a(Context context, int i7) {
        try {
            return i7 == 1 ? c(KsSafetyPrivateDataController.getInstance().getIMEI2()) : c(KsSafetyPrivateDataController.getInstance().getIMEI());
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String b(Context context, int i7) {
        try {
            return i7 == 1 ? c(KsSafetyPrivateDataController.getInstance().getIMEI2()) : c(KsSafetyPrivateDataController.getInstance().getIMEI());
        } catch (Throwable unused) {
            return bg.f21098d;
        }
    }

    public static String a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method b(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        try {
            Method method = cls.getMethod(str, clsArr);
            if (method != null) {
                return method;
            }
        } catch (Throwable unused) {
        }
        while (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException unused2) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchMethodException();
    }

    public static String l(Context context) {
        StringBuilder sb2;
        List<AccessibilityServiceInfo> installedAccessibilityServiceList;
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager == null) {
            return null;
        }
        try {
            installedAccessibilityServiceList = accessibilityManager.getInstalledAccessibilityServiceList();
        } catch (Exception unused) {
        }
        if (installedAccessibilityServiceList == null || installedAccessibilityServiceList.size() <= 0) {
            sb2 = null;
        } else {
            sb2 = new StringBuilder();
            try {
                Iterator<AccessibilityServiceInfo> it = installedAccessibilityServiceList.iterator();
                while (it.hasNext()) {
                    String strA = a(it.next());
                    if (sb2.indexOf(strA) == -1) {
                        sb2.append(strA);
                        sb2.append("|");
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (sb2 == null) {
            return null;
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method methodB = b(cls, str, clsArr);
            try {
                methodB.setAccessible(true);
                return methodB;
            } catch (Throwable unused) {
                return methodB;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void a(final Context context, String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str) || h.a(context, "re_po_rt").c(dd.br, 1) == 0) {
            return;
        }
        try {
            JSONObject jSONObjectA = new ck(str, ci.j).a(context);
            if (map == null || map.size() <= 0) {
                jSONObjectA.put("module_section", new JSONObject());
            } else {
                jSONObjectA.put("module_section", new JSONObject(map));
            }
            final String string = jSONObjectA.toString();
            n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.bf.1
                @Override // java.lang.Runnable
                public void run() {
                    cn.a(context, string);
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static boolean a(Context context, String str) {
        try {
            context.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
