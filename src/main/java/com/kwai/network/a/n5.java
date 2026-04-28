package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.system.Os;
import android.system.StructStat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.KwaiCustomController;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class n5 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static long f22790A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static TelephonyManager f22791B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static WifiManager f22792C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static JSONArray f22793D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static SdkConfig f22794E = C3139f.f22037b;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final List<String> f22795F = Arrays.asList("a5f5faddde9e9f02", "8e17f7422b35fbea", "b88c3c236923d9d9", "cb36bf76cca443d0", "5d4e49ed381836c5", "cffa38e9136f93e9", "62bd2daa59ea0173", "b7aad49a2d5bc5d9", "f2138912c5e5dd5c", "330a1e81a2bf9f31", "59c0f432ccbef844", "521376155e535f39", "aa5ec6ce14abd680", "5522a09bb500d82f", "6dfe4a96800edfb4", "ecc9a2dded8cdf72", "399f868043955b11", "34dc327c00dbff94", "d1b4e3862c309f8b", "68bdbf71f863ccac", "01558dd995085a35", "351174200a06da52", "fa0988506c76ff4b", "8eb8ef823312c61a", "a72e81be65c4638b", "416d15a015c8f324", "474086ea2d737519", "befdddf908c8d749", "780ee58a6f57aab6", "cfe86fa07cae3601", "704ff4d1534f0ff4", "9298b9e9bbd7cdea", "7b634c42f236c6e8", "11eacf22b9ceab7d", "2941a4f39eec5864", "87d134dc5ba45550", "fdd2313bb1750eb9", "6560ef232d8424bb", "5d876286e1064482", "f66fefb916f4962d", "7baf82d0ac49f596", "57748921d8d88ed4", "120cd57f1a50b8f5", "e164f9610ddd9fc8", "6256f0e8da6389de", "bcb22df712476416", "714fa9aff63f7adb", "cb8252e4da7cf610", "e18f649aa80e140c", "966790a9db5ea8d8", "e1769e681af901dd", "d23f2574a60964a4", "d717e6298d3c9cb2", "f5ea5e8ba730864e", "a8a0a223d1a42232", "6675a4f231f5c8db", "3edb7c2103e5c75a", "8ce6a9a216b326c4", "af606153eb3be0a7", "7ae255c3d760c920", "e50e94c40048c5fd", "55009bca30f9dc4c", "c37566487909214a", "891b74f7e534d14a", "726e190aae663525", "df473127d30fb669", "bfbcc646d92dfd48", "a4a1954c44751936", "da4a44a3d7c4d8be", "5ff5bca4a775dd30", "14917461e1917c53", "14ce20d0a80955fa", "a56a63de4d3f3d39", "f780246adc7bd556", "3495a541aea0da72", "f7f205ce47fed2a5", "f52db3f434279c3a", "dca17088c97dee5e", "dd53a8b3a2a4ccc0", "52e07629290d45e4", "cda522b0f8f50d9a", "b85a1c8bcd51d82c", "e344a00cd3f5e93a", "fa59d8a66d7bdd88", "68fb1f1393a216e8", "4c30ab1fb10af181", "b1376e0578099143", "88752f72d8d305fd", "fddf20078d27bf3c", "dab2120bffa2be8c", "c7c8dde481793471", "e4b1bdbcabfc284d");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f22796a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f22797b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f22798c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f22799d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f22800e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f22801f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f22802g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f22803h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f22804i = 0;
    public static String j = null;
    public static String k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f22805l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f22806m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f22807n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static long f22808o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f22809p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f22810q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f22811r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f22812s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static float f22813t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static float f22814u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static float f22815v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static float f22816w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static String f22817x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static String f22818y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static String f22819z;

    public static String a(String str) {
        String strValueOf;
        String strValueOf2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int i7 = Build.VERSION.SDK_INT;
        try {
            StructStat structStatStat = Os.stat(str);
            if (structStatStat == null) {
                return "";
            }
            if (i7 < 27) {
                long j9 = structStatStat.st_atime;
                return j9 == 0 ? "" : String.valueOf(j9);
            }
            if (structStatStat.st_atim == null) {
                strValueOf2 = "";
                strValueOf = strValueOf2;
            } else {
                strValueOf = String.valueOf(structStatStat.st_atim.tv_sec);
                strValueOf2 = String.valueOf(structStatStat.st_atim.tv_nsec);
            }
            return strValueOf + "." + strValueOf2;
        } catch (Exception e2) {
            gc.a(e2);
            return "";
        }
    }

    public static boolean b(String str) {
        return TextUtils.isEmpty(str) || str.equals("02:00:00:00:00:00");
    }

    public static boolean c(String str) {
        for (int i7 = 0; i7 < str.length(); i7++) {
            try {
                if (str.charAt(i7) != '0') {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static String d() {
        if (TextUtils.isEmpty(f22811r)) {
            try {
                f22811r = "" + System.getProperty("http.agent");
            } catch (Throwable th) {
                gc.a("SystemUtils", "getUserAgent error", th);
            }
        }
        if (TextUtils.isEmpty(f22811r)) {
            f22811r = "";
        }
        return f22811r;
    }

    public static String e() {
        try {
            return new String(C3139f.d(new String(C3139f.d("Wkdsa2JXUTE="))));
        } catch (Exception unused) {
            return "";
        }
    }

    public static JSONArray f() {
        PackageManager packageManager;
        SdkConfig sdkConfig;
        KwaiCustomController kwaiCustomController;
        try {
            sdkConfig = C3139f.f22037b;
        } catch (Throwable unused) {
        }
        if (((sdkConfig == null || (kwaiCustomController = sdkConfig.mKwaiCustomController) == null) ? false : !kwaiCustomController.canReadInstalledPackages()) || !k5.b() || (packageManager = ServiceManager.getContext().getApplicationContext().getPackageManager()) == null) {
            return null;
        }
        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(0);
        ArrayList arrayList = new ArrayList();
        Iterator<ApplicationInfo> it = installedApplications.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().packageName);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new JSONArray((Collection) arrayList);
    }

    public static void g() {
        try {
            f22812s = m7.a(ServiceManager.getContext().getApplicationContext());
        } catch (Exception unused) {
        }
    }

    public static String a() {
        return f22794E.enableCoppaMode ? "" : TextUtils.isEmpty(c7.f21859a) ? o7.b("ADVERTISE_ID_FILE", "advertise_id", "") : c7.f21859a;
    }

    public static String b() {
        String strA;
        if (f22794E.enableCoppaMode) {
            return "";
        }
        try {
        } catch (Exception e2) {
            gc.b(e2);
        }
        if (!TextUtils.isEmpty(f22801f)) {
            return f22801f;
        }
        String string = null;
        if (ServiceManager.getContext() == null) {
            strA = null;
        } else {
            strA = k7.a("kwaiadsdk_pref", "and_id", null);
            o7.a(strA, "kwaiadsdk_pref", "and_id");
        }
        if (!TextUtils.isEmpty(strA)) {
            String str = "ID_" + strA;
            f22801f = str;
            return str;
        }
        String strA2 = a(ServiceManager.getContext());
        if (!TextUtils.isEmpty(strA2) && !f22795F.contains(strA2.toLowerCase(Locale.US)) && c(strA2)) {
            String strConcat = "ID_".concat(strA2);
            f22801f = strConcat;
            return strConcat;
        }
        try {
            String hexString = Long.toHexString(new Random(System.currentTimeMillis()).nextLong());
            StringBuilder sb2 = new StringBuilder();
            while (sb2.length() + hexString.length() < 16) {
                sb2.append('0');
            }
            sb2.append(hexString);
            string = sb2.toString();
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(string)) {
            f22801f = "ID_" + string;
            if (ServiceManager.getContext() != null && ServiceManager.getContext() != null) {
                o7.a("kwaiadsdk_pref", "and_id", string, true);
            }
            return f22801f;
        }
        return "ID_";
    }

    public static synchronized String c() {
        try {
            if (C3139f.f22041f == null) {
                C3139f.b("");
            }
        } catch (Throwable th) {
            throw th;
        }
        return C3139f.f22041f;
    }

    @SuppressLint({"HardwareIds"})
    public static String a(Context context) {
        KwaiCustomController kwaiCustomController;
        if (f22794E.enableCoppaMode) {
            return "";
        }
        if (!TextUtils.isEmpty(f22800e) || context == null || f22803h) {
            return f22800e;
        }
        if (C3139f.f()) {
            try {
                SdkConfig sdkConfig = C3139f.f22037b;
                return (sdkConfig == null || (kwaiCustomController = sdkConfig.mKwaiCustomController) == null) ? "" : kwaiCustomController.getAndroidId();
            } catch (Throwable unused) {
                return "";
            }
        }
        if (!k5.a()) {
            return f22800e;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            f22800e = string;
            if (!c(string)) {
                f22800e = "";
            }
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(f22800e)) {
            f22803h = true;
        }
        return f22800e;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.view.MotionEvent r8) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            int r0 = r8.getAction()
            java.lang.String r1 = ","
            if (r0 == 0) goto L4d
            r2 = 1
            if (r0 == r2) goto L1e
            r2 = 2
            if (r0 == r2) goto L12
            goto L53
        L12:
            float r0 = r8.getRawX()
            com.kwai.network.a.n5.f22815v = r0
            float r0 = r8.getRawY()
            com.kwai.network.a.n5.f22816w = r0
        L1e:
            float r8 = r8.getRawY()
            com.kwai.network.a.n5.f22814u = r8
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = com.kwai.network.a.n5.f22790A
            long r4 = r2 - r4
            r6 = 300(0x12c, double:1.48E-321)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L4a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            float r0 = com.kwai.network.a.n5.f22813t
            r8.append(r0)
            r8.append(r1)
            float r0 = com.kwai.network.a.n5.f22814u
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.kwai.network.a.n5.f22819z = r8
        L4a:
            com.kwai.network.a.n5.f22790A = r2
            goto L53
        L4d:
            float r8 = r8.getRawX()
            com.kwai.network.a.n5.f22813t = r8
        L53:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            float r0 = com.kwai.network.a.n5.f22813t
            r8.append(r0)
            r8.append(r1)
            float r0 = com.kwai.network.a.n5.f22814u
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.kwai.network.a.n5.f22817x = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            float r0 = com.kwai.network.a.n5.f22815v
            r8.append(r0)
            r8.append(r1)
            float r0 = com.kwai.network.a.n5.f22816w
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.kwai.network.a.n5.f22818y = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.n5.a(android.view.MotionEvent):void");
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public static synchronized String b(@Nullable Context context) {
        SdkConfig sdkConfig;
        KwaiCustomController kwaiCustomController;
        SdkConfig sdkConfig2;
        KwaiCustomController kwaiCustomController2;
        if (f22794E.enableCoppaMode) {
            return "";
        }
        if (!TextUtils.isEmpty(f22796a) || context == null || f22797b) {
            return f22796a;
        }
        try {
            sdkConfig2 = C3139f.f22037b;
        } catch (Throwable unused) {
        }
        boolean z3 = (sdkConfig2 == null || (kwaiCustomController2 = sdkConfig2.mKwaiCustomController) == null) ? false : !kwaiCustomController2.canUseMacAddress();
        if (z3) {
            try {
                sdkConfig = C3139f.f22037b;
            } catch (Throwable unused2) {
            }
            String macAddress = (sdkConfig == null || (kwaiCustomController = sdkConfig.mKwaiCustomController) == null) ? "" : kwaiCustomController.getMacAddress();
            f22796a = macAddress;
            return macAddress;
        }
        if (!k5.f()) {
            return f22796a;
        }
        if (!(context.checkCallingOrSelfPermission(com.kuaishou.weapon.p0.g.f21393d) == 0)) {
            return f22796a;
        }
        try {
            if (f22792C == null) {
                f22792C = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            }
            WifiInfo connectionInfo = f22792C.getConnectionInfo();
            if (connectionInfo != null) {
                f22796a = connectionInfo.getMacAddress();
            }
            if (b(f22796a)) {
                Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    NetworkInterface networkInterface = (NetworkInterface) it.next();
                    if (networkInterface != null && "wlan0".equals(networkInterface.getName())) {
                        byte[] hardwareAddress = networkInterface.getHardwareAddress();
                        if (hardwareAddress != null && hardwareAddress.length != 0) {
                            StringBuilder sb2 = new StringBuilder();
                            for (byte b8 : hardwareAddress) {
                                sb2.append(String.format("%02X:", Byte.valueOf(b8)));
                            }
                            if (sb2.length() > 0) {
                                sb2.deleteCharAt(sb2.length() - 1);
                            }
                            f22796a = sb2.toString();
                        }
                    }
                }
            }
            if (b(f22796a)) {
                f22796a = i7.a(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address ").getInputStream());
            }
            if (!b(f22796a)) {
                f22796a = f22796a.toUpperCase(Locale.US);
            }
        } catch (Exception unused3) {
            f22797b = true;
        }
        f22797b = b(f22796a);
        return f22796a;
    }
}
