package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.g;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f12951a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Application f12952b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f12953c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f12954d = "default";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f12955e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static com.apm.insight.nativecrash.b f12956f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile ConcurrentHashMap<Integer, String> f12959i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile String f12962n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ConfigManager f12957g = new ConfigManager();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f12958h = new a();
    private static g j = null;
    private static volatile String k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Object f12960l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile int f12961m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f12963o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f12964p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static boolean f12965q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f12966r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f12967s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f12968t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f12969u = true;

    public static com.apm.insight.nativecrash.b a() {
        if (f12956f == null) {
            f12956f = g.a(f12951a);
        }
        return f12956f;
    }

    public static a b() {
        return f12958h;
    }

    public static g c() {
        if (j == null) {
            synchronized (e.class) {
                j = new g();
            }
        }
        return j;
    }

    public static void d(boolean z3) {
        f12967s = z3;
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
    }

    public static String f() {
        if (k == null) {
            synchronized (f12960l) {
                try {
                    if (k == null) {
                        k = Long.toHexString(new Random().nextLong()) + "U";
                    }
                } finally {
                }
            }
        }
        return k;
    }

    public static Context g() {
        return f12951a;
    }

    public static Application h() {
        return f12952b;
    }

    public static ConfigManager i() {
        return f12957g;
    }

    public static long j() {
        return f12953c;
    }

    public static String k() {
        return f12954d;
    }

    public static void l() {
        f12963o = 1;
    }

    public static int m() {
        return f12963o;
    }

    public static boolean n() {
        return f12955e;
    }

    public static void o() {
        f12955e = true;
    }

    public static ConcurrentHashMap<Integer, String> p() {
        return f12959i;
    }

    public static int q() {
        return f12961m;
    }

    public static String r() {
        return f12962n;
    }

    public static boolean s() {
        return f12964p;
    }

    public static boolean t() {
        return f12965q;
    }

    public static boolean u() {
        return f12966r;
    }

    public static boolean v() {
        return f12967s;
    }

    public static boolean w() {
        return f12969u;
    }

    public static boolean x() {
        return f12968t;
    }

    public static void b(int i7, String str) {
        f12961m = i7;
        f12962n = str;
    }

    public static boolean d() {
        if (!f12957g.isDebugMode()) {
            return false;
        }
        Object obj = a().a().get("channel");
        return (obj == null ? "unknown" : String.valueOf(obj)).contains("local_test");
    }

    public static void e(boolean z3) {
        f12969u = z3;
    }

    public static void a(com.apm.insight.nativecrash.b bVar) {
        f12956f = bVar;
    }

    public static void b(boolean z3) {
        f12965q = z3;
    }

    public static void a(Application application) {
        if (application != null) {
            f12952b = application;
        }
    }

    public static void a(Application application, Context context) {
        if (f12952b == null) {
            f12953c = System.currentTimeMillis();
            f12951a = context;
            f12952b = application;
            k = Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        }
    }

    public static void c(boolean z3) {
        f12966r = z3;
    }

    public static void f(boolean z3) {
        f12968t = z3;
    }

    public static void a(Application application, Context context, ICommonParams iCommonParams) {
        a(application, context);
        f12956f = new com.apm.insight.nativecrash.b(f12951a, iCommonParams, a());
    }

    public static String a(long j9, CrashType crashType, boolean z3, boolean z7) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j9);
        sb2.append("_");
        sb2.append(crashType.getName());
        sb2.append('_');
        sb2.append(f());
        sb2.append('_');
        sb2.append(z3 ? "oom_" : "normal_");
        sb2.append(f12953c);
        sb2.append('_');
        sb2.append(z7 ? "ignore_" : "normal_");
        sb2.append(Long.toHexString(new Random().nextLong()));
        sb2.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        return sb2.toString();
    }

    public static void a(String str) {
        f12954d = str;
    }

    public static void a(int i7, String str) {
        if (f12959i == null) {
            synchronized (e.class) {
                try {
                    if (f12959i == null) {
                        f12959i = new ConcurrentHashMap<>();
                    }
                } finally {
                }
            }
        }
        f12959i.put(Integer.valueOf(i7), str);
    }

    public static void a(boolean z3) {
        f12964p = z3;
    }
}
