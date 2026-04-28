package com.mbridge.msdk.foundation.tools;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.N;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import java.lang.reflect.Constructor;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class l0 extends u {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static int f25915A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static String f25916B = "";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static Object f25917C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static int f25918D = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static int f25919E = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static long f25920F = -1;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static long f25921G = -1;
    private static String H = "";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static String f25922I = "";
    private static String j = "";
    private static String k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f25923l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f25924m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f25925n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f25926o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f25927p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f25928q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f25929r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f25930s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile int f25931t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f25932u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String f25933v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f25934w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f25935x = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static String f25936y = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f25937z = -1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25938a;

        public a(Context context) {
            this.f25938a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.tools.f.c(this.f25938a);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25939a;

        public b(Context context) {
            this.f25939a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            String defaultUserAgent;
            try {
                defaultUserAgent = WebSettings.getDefaultUserAgent(this.f25939a);
            } catch (Throwable unused) {
                defaultUserAgent = null;
            }
            try {
                if (TextUtils.isEmpty(defaultUserAgent) || defaultUserAgent.equals(l0.f25936y)) {
                    return;
                }
                String unused2 = l0.f25936y = defaultUserAgent;
                l0.G(this.f25939a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25940a;

        public c(Context context) {
            this.f25940a = context;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"MissingPermission"})
        public void run() {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f25940a.getSystemService("connectivity");
                if (connectivityManager != null && com.mbridge.msdk.foundation.same.a.f25498z) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null) {
                        int unused = l0.f25931t = 0;
                        return;
                    }
                    if (activeNetworkInfo.getType() == 1) {
                        int unused2 = l0.f25931t = 9;
                        return;
                    }
                    TelephonyManager telephonyManager = (TelephonyManager) this.f25940a.getSystemService("phone");
                    if (telephonyManager == null) {
                        int unused3 = l0.f25931t = 0;
                    } else {
                        int unused4 = l0.f25931t = l0.c(telephonyManager.getNetworkType());
                    }
                }
            } catch (Exception unused5) {
                int unused6 = l0.f25931t = 0;
            }
        }
    }

    public class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = l0.f25935x = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class e implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.util.c.a();
            } catch (Exception e2) {
                p0.b("SameDiTool", e2.getMessage());
            }
        }
    }

    public class f implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            if (contextD != null) {
                ActivityManager activityManager = (ActivityManager) contextD.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                long unused = l0.f25921G = memoryInfo.totalMem;
                long unused2 = l0.f25920F = memoryInfo.availMem;
            }
        }
    }

    public static int A() {
        return f25937z;
    }

    public static int B() {
        if (f25918D == 0) {
            f25918D = u0.e();
        }
        return f25918D;
    }

    public static void C(Context context) {
        try {
            u.e(context);
            o();
            q();
            t(context);
            B(context);
            A(context);
            F(context);
            n();
            s();
            p(context);
            w();
            com.mbridge.msdk.foundation.same.a.f25453B = false;
            com.mbridge.msdk.foundation.same.a.f25498z = u0.b(com.kuaishou.weapon.p0.g.f21391b, context);
            w(context);
            l();
            com.mbridge.msdk.foundation.tools.f.b();
            g();
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage());
        }
    }

    public static int D(Context context) {
        if (f25923l == -1) {
            f25923l = u0.c(context, "com.tencent.mm") ? 1 : 0;
        }
        return f25923l;
    }

    private static void E() {
        String str = Build.VERSION.RELEASE;
        String strN = n();
        String str2 = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strN)) {
            f25936y = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
            return;
        }
        StringBuilder sbQ = Z1.a.q("Mozilla/5.0 (Linux; Android ", str, "; ", strN, " Build/");
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        f25936y = com.mbridge.msdk.video.bt.component.e.i(sbQ, str2, ") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
    }

    public static int F(Context context) {
        Configuration configuration;
        return (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null || configuration.orientation != 2) ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Context context) {
        try {
            x0.b(context, "mbridge_ua", f25936y);
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage(), th);
        }
    }

    public static int c(int i7) {
        switch (i7) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return 3;
            case 13:
            case 18:
            case 19:
                return 4;
            case 20:
                return 5;
            default:
                return 0;
        }
    }

    public static Object d(String str) {
        if (f25917C == null) {
            f25917C = u0.g(str);
        }
        return f25917C;
    }

    public static int e(String str) {
        if (f25919E == 0) {
            f25919E = u0.f(str);
        }
        return f25919E;
    }

    public static void g(Context context) {
        try {
            c cVar = new c(context);
            if (com.mbridge.msdk.foundation.same.threadpool.a.d().getActiveCount() < 1) {
                com.mbridge.msdk.foundation.same.threadpool.a.d().execute(cVar);
            }
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage());
        }
    }

    public static void h(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.mbridge.msdk.foundation.tools.f.c(context);
            } else {
                new Handler(context.getMainLooper()).post(new a(context));
            }
        } catch (Exception e2) {
            p0.b("SameDiTool", "", e2);
        }
    }

    public static String i() {
        if (TextUtils.isEmpty(f25936y)) {
            l(com.mbridge.msdk.foundation.controller.c.m().d());
        }
        return f25936y;
    }

    public static String j() {
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA);
        return "";
    }

    public static void k() {
        try {
            Object objA = x0.a(com.mbridge.msdk.foundation.controller.c.m().d(), MBridgeConstans.SP_GA_ID, "");
            Object objA2 = x0.a(com.mbridge.msdk.foundation.controller.c.m().d(), MBridgeConstans.SP_GA_ID_LIMIT, 0);
            if (objA instanceof String) {
                String str = (String) objA;
                if (!TextUtils.isEmpty(str)) {
                    com.mbridge.msdk.foundation.tools.f.a(str);
                }
                if (objA2 instanceof Integer) {
                    com.mbridge.msdk.foundation.tools.f.a(((Integer) objA2).intValue());
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("SameDiTool", e2.getMessage());
            }
        }
    }

    public static String l(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return null;
        }
        i(context);
        try {
            if (Looper.myLooper() != Looper.getMainLooper() || MBridgeConstans.DNT_GUA_ON_UI) {
                if (TextUtils.isEmpty(f25936y)) {
                    E();
                }
                z(context);
            } else if (TextUtils.isEmpty(f25936y)) {
                try {
                    f25936y = WebSettings.getDefaultUserAgent(context);
                } catch (Throwable unused) {
                }
                if (TextUtils.isEmpty(f25936y)) {
                    try {
                        Constructor declaredConstructor = WebSettings.class.getDeclaredConstructor(Context.class, WebView.class);
                        declaredConstructor.setAccessible(true);
                        f25936y = ((WebSettings) declaredConstructor.newInstance(context, null)).getUserAgentString();
                        declaredConstructor.setAccessible(false);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (TextUtils.isEmpty(f25936y)) {
                        try {
                            f25936y = new WebView(context).getSettings().getUserAgentString();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    if (TextUtils.isEmpty(f25936y)) {
                        E();
                    }
                }
            } else {
                z(context);
            }
        } catch (Throwable th3) {
            p0.b("SameDiTool", th3.getMessage(), th3);
        }
        G(context);
        return f25936y;
    }

    public static int m(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap mapV = v(context);
            return mapV.get("height") == null ? displayMetrics.heightPixels : ((Integer) mapV.get("height")).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String n() {
        return !com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MODEL;
    }

    private static void o() {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new f());
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage());
        }
    }

    public static String p() {
        return !com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MANUFACTURER;
    }

    public static String q(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                f25929r = "";
            } else if (TextUtils.isEmpty(f25929r)) {
                if (context == null) {
                    f25929r = "";
                    return "";
                }
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                if (u0.j(simOperator)) {
                    f25929r = simOperator.substring(0, Math.min(3, simOperator.length()));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            f25929r = "";
        }
        return f25929r;
    }

    public static String r(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                f25930s = "";
            } else if (TextUtils.isEmpty(f25930s)) {
                if (context == null) {
                    f25930s = "";
                    return f25929r;
                }
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                if (u0.j(simOperator)) {
                    f25930s = simOperator.substring(Math.min(3, simOperator.length()));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            f25930s = "";
        }
        return f25930s;
    }

    @SuppressLint({"MissingPermission"})
    public static int s(Context context) {
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                return f25931t;
            }
            if (contextD == null) {
                return f25931t;
            }
            if (f25931t != -1) {
                g(contextD);
                return f25931t;
            }
            f25931t = 0;
            return f25931t;
        } catch (Exception e2) {
            p0.b("SameDiTool", e2.getMessage(), e2);
            f25931t = 0;
            return f25931t;
        }
    }

    public static String t(Context context) {
        if (context == null) {
            return f25933v;
        }
        try {
            if (!TextUtils.isEmpty(f25933v)) {
                return f25933v;
            }
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            f25933v = str;
            return str;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String u() {
        try {
            if (TextUtils.isEmpty(f25922I)) {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                long jA = k0.a();
                String strJ = j(contextD);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("1", strJ);
                    jSONObject.put("2", String.valueOf(f25921G));
                    jSONObject.put("3", String.valueOf(jA));
                    jSONObject.put("4", "");
                    jSONObject.put("5", "");
                } catch (Exception e2) {
                    p0.b("SameDiTool", e2.getMessage());
                }
                String strB = com.mbridge.msdk.foundation.tools.a.b(jSONObject.toString());
                f25922I = strB;
                if (strB == null) {
                    f25922I = "";
                }
            }
        } catch (Exception e10) {
            p0.b("SameDiTool", e10.getMessage());
        }
        return f25922I;
    }

    public static HashMap v(Context context) {
        HashMap map = new HashMap();
        if (context == null) {
            return map;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            map.put("height", Integer.valueOf(displayMetrics.heightPixels));
            map.put("width", Integer.valueOf(displayMetrics.widthPixels));
        } catch (Exception e2) {
            p0.b("SameDiTool", e2.getMessage(), e2);
        }
        return map;
    }

    public static String w() {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                return "";
            }
            if (TextUtils.isEmpty(f25935x)) {
                new Thread(new d()).start();
                return f25935x;
            }
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage(), th);
        }
        return f25935x;
    }

    public static String x(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        try {
            return Settings.System.getString(context.getContentResolver(), "time_12_24");
        } catch (Exception e2) {
            p0.b("SameDiTool", e2.getMessage(), e2);
            return "";
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    public static String y(Context context) {
        return (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) && context != null) ? String.valueOf(f25921G) : "";
    }

    private static void z(Context context) {
        try {
            new Thread(new b(context)).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int A(Context context) {
        if (context == null) {
            return f25915A;
        }
        int i7 = f25915A;
        if (i7 != 0) {
            return i7;
        }
        try {
            int i9 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            f25915A = i9;
            return i9;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static String a(Context context, int i7) {
        TelephonyManager telephonyManager;
        if (i7 == 0 || i7 == 9) {
            return "";
        }
        try {
            return (!com.mbridge.msdk.foundation.same.a.f25498z || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : String.valueOf(telephonyManager.getNetworkType());
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    public static String j(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(k)) {
                    k = ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
                }
            } else {
                k = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            k = "";
        }
        return k;
    }

    public static float o(Context context) {
        Resources resources;
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) && context != null && (resources = context.getResources()) != null) {
                return resources.getConfiguration().fontScale;
            }
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage());
        }
        return -1.0f;
    }

    public static int y() {
        try {
            if (!r0.a().a("v_a_d_p", false)) {
                return 0;
            }
            if (u0.i()) {
                f25926o = 1;
            } else if (u0.j()) {
                f25926o = 2;
            } else {
                f25926o = 0;
            }
        } catch (Exception e2) {
            f25926o = 0;
            p0.b("SameDiTool", e2.getMessage());
        }
        return f25926o;
    }

    public static String B(Context context) {
        if (context == null) {
            return f25916B;
        }
        try {
            if (TextUtils.isEmpty(f25916B)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                f25916B = str;
                return str;
            }
            return f25916B;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static int D() {
        if (f25925n == -1) {
            f25925n = u0.g() ? 1 : 0;
        }
        return f25925n;
    }

    public static void d(int i7) {
        f25928q = i7;
    }

    private static void i(Context context) {
        if (TextUtils.isEmpty(f25936y)) {
            try {
                f25936y = x0.a(context, "mbridge_ua", "").toString();
            } catch (Throwable th) {
                p0.b("SameDiTool", th.getMessage(), th);
            }
        }
    }

    public static int n(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap mapV = v(context);
            return mapV.get("width") == null ? displayMetrics.widthPixels : ((Integer) mapV.get("width")).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String p(Context context) {
        Locale locale;
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f25927p)) {
            if (context == null) {
                return "en-US";
            }
            try {
                if (context.getResources() == null || context.getResources().getConfiguration() == null || (locale = context.getResources().getConfiguration().locale) == null) {
                    return "en-US";
                }
                String languageTag = locale.toLanguageTag();
                f25927p = languageTag;
                return languageTag;
            } catch (Throwable th) {
                p0.a("SameDiTool", th.getMessage());
                f25927p = "en-US";
            }
        }
        return f25927p;
    }

    public static int z() {
        try {
            if (u0.i()) {
                return 1;
            }
            return u0.j() ? 2 : 0;
        } catch (Exception e2) {
            p0.b("SameDiTool", e2.getMessage());
            return 0;
        }
    }

    public static void g() {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new e());
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage());
        }
    }

    public static int h() {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                return 0;
            }
            long j9 = f25920F;
            if (j9 > 0) {
                return Long.valueOf((j9 / 1000) / 1000).intValue();
            }
            return -1;
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage(), th);
            return -1;
        }
    }

    public static int m() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return Build.VERSION.SDK_INT;
        }
        return -1;
    }

    public static String x() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(H)) {
            long j9 = f25921G;
            if (j9 > 0) {
                H = Math.ceil(Float.valueOf(j9 / 1.07374182E9f).doubleValue()) + "GB";
            }
        }
        return H;
    }

    public static String a(String str, Context context) {
        try {
        } catch (Exception e2) {
            p0.b("SameDiTool", e2.getMessage(), e2);
        }
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        if (!TextUtils.isEmpty(str) && context != null) {
            j = context.getPackageManager().getInstallerPackageName(str);
            p0.a("SameDiTool", "PKGSource:" + j);
        }
        return j;
    }

    public static String t() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static int v() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return 0;
        }
        long j9 = f25921G;
        if (j9 > 0) {
            return Long.valueOf((j9 / 1000) / 1000).intValue();
        }
        return -1;
    }

    public static int w(Context context) {
        if (context == null) {
            return f25934w;
        }
        if (f25934w == 0) {
            try {
                f25934w = context.getApplicationInfo().targetSdkVersion;
            } catch (Exception e2) {
                p0.b("SameDiTool", e2.getMessage());
            }
        }
        return f25934w;
    }

    public static String k(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) || context == null) {
                return PerfUtils.NATIVE_SECURITY_SESSION_ID;
            }
            AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
            String str = new DecimalFormat("0.0").format((audioManager != null ? audioManager.getStreamVolume(3) : -1) / (audioManager != null ? audioManager.getStreamMaxVolume(3) : -1));
            return TextUtils.isEmpty(str) ? PerfUtils.NATIVE_SECURITY_SESSION_ID : str;
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage());
            return PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
    }

    public static String q() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f25932u)) {
            f25932u = N.i(r(), "");
        }
        return f25932u;
    }

    public static int r() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String s() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.BRAND;
    }

    public static int u(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) && context != null) {
                return ((PowerManager) context.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
            }
            return -1;
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage());
            return -1;
        }
    }

    public static int C() {
        return f25928q;
    }

    public static boolean E(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static String l() {
        String str;
        if (!TextUtils.isEmpty(f25924m)) {
            return f25924m;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            str = (String) cls.getMethod("getOsBrand", null).invoke(cls, null);
        } catch (Throwable th) {
            p0.b("SameDiTool", th.getMessage());
            str = null;
        }
        try {
            if (!TextUtils.isEmpty(str) && str.equals("harmony")) {
                jSONObject.put("osType", str);
                try {
                    Class<?> cls2 = Class.forName("ohos.system.version.SystemVersion");
                    jSONObject.put("version", (String) cls2.getMethod(MobileAdsBridge.versionMethodName, null).invoke(cls2, null));
                } catch (Throwable th2) {
                    p0.b("SameDiTool", th2.getMessage());
                }
                try {
                    jSONObject.put("pure_state", Settings.Secure.getInt(com.mbridge.msdk.foundation.controller.c.m().d().getContentResolver(), "pure_mode_state", -1));
                } catch (Throwable th3) {
                    p0.b("SameDiTool", th3.getMessage());
                }
                String string = jSONObject.toString();
                if (!TextUtils.isEmpty(string)) {
                    string = j0.b(string);
                }
                f25924m = string;
            } else {
                f25924m = "android";
            }
        } catch (Throwable th4) {
            p0.b("SameDiTool", th4.getMessage());
        }
        return f25924m;
    }
}
