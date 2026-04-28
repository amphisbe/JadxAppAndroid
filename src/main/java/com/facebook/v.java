package com.facebook;

import a5.AbstractC0702b;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.C2997d;
import com.facebook.internal.C3012t;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f19952a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f19953b = AbstractC0702b.u(H.f19427e);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Executor f19954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f19955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f19956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile String f19957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile Boolean f19958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Context f19959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f19960i;
    public static final ReentrantLock j;
    public static final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f19961l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f19962m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f19963n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicBoolean f19964o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile String f19965p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile String f19966q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final B4.b f19967r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f19968s;

    static {
        new AtomicLong(65536L);
        f19960i = 64206;
        j = new ReentrantLock();
        k = "v16.0";
        f19964o = new AtomicBoolean(false);
        f19965p = "instagram.com";
        f19966q = "facebook.com";
        f19967r = new B4.b(11);
    }

    public static final Context a() {
        AbstractC3003j.l();
        Context context = f19959h;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
        throw null;
    }

    public static final String b() {
        AbstractC3003j.l();
        String str = f19955d;
        if (str != null) {
            return str;
        }
        throw new p("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final Executor c() {
        ReentrantLock reentrantLock = j;
        reentrantLock.lock();
        try {
            if (f19954c == null) {
                f19954c = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            reentrantLock.unlock();
            Executor executor = f19954c;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String d() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = k;
        Intrinsics.checkNotNullExpressionValue(String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{str}, 1)), "java.lang.String.format(format, *args)");
        return str;
    }

    public static final String e() {
        Date date = C1135a.f19453l;
        C1135a c1135aU = android.support.v4.media.session.a.u();
        String str = c1135aU != null ? c1135aU.k : null;
        String str2 = f19966q;
        return str == null ? str2 : Intrinsics.areEqual(str, "gaming") ? mb.u.a0(str2, "facebook.com", "fb.gg") : Intrinsics.areEqual(str, "instagram") ? mb.u.a0(str2, "facebook.com", "instagram.com") : str2;
    }

    public static final boolean f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC3003j.l();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final synchronized boolean g() {
        return f19968s;
    }

    public static final void h(H behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        synchronized (f19953b) {
        }
    }

    public static final void i(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "try {\n          context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)\n        } catch (e: PackageManager.NameNotFoundException) {\n          return\n        }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f19955d == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale locale = Locale.ROOT;
                    if (mb.u.g0(AbstractC4549a.j(locale, "ROOT", str, locale, "(this as java.lang.String).toLowerCase(locale)"), "fb", false)) {
                        String strSubstring = str.substring(2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        f19955d = strSubstring;
                    } else {
                        f19955d = str;
                    }
                } else if (obj instanceof Number) {
                    throw new p("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f19956e == null) {
                f19956e = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f19957f == null) {
                f19957f = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f19960i == 64206) {
                f19960i = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f19958g == null) {
                f19958g = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static final synchronized void j(Context context) {
        ActivityInfo activityInfo;
        boolean zA;
        int i7 = 1;
        int i9 = 0;
        byte b8 = 0;
        byte b10 = 0;
        synchronized (v.class) {
            try {
                Intrinsics.checkNotNullParameter(context, "applicationContext");
                if (f19964o.get()) {
                    return;
                }
                Intrinsics.checkNotNullParameter(context, "context");
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    try {
                        activityInfo = packageManager.getActivityInfo(new ComponentName(context, "com.facebook.FacebookActivity"), 1);
                    } catch (PackageManager.NameNotFoundException unused) {
                        activityInfo = null;
                    }
                } else {
                    activityInfo = null;
                }
                if (activityInfo == null) {
                    Log.w("com.facebook.internal.j", "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.");
                }
                Intrinsics.checkNotNullParameter(context, "context");
                if (context.checkCallingOrSelfPermission(com.kuaishou.weapon.p0.g.f21390a) == -1) {
                    Log.w("com.facebook.internal.j", "No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
                }
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext.applicationContext");
                f19959h = applicationContext;
                com.bumptech.glide.d.w(context);
                Context context2 = f19959h;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                    throw null;
                }
                i(context2);
                String str = f19955d;
                if (str == null || str.length() == 0) {
                    throw new p("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
                }
                String str2 = f19957f;
                if (str2 == null || str2.length() == 0) {
                    throw new p("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
                }
                f19964o.set(true);
                L l9 = L.f19444a;
                if (Y4.a.b(L.class)) {
                    zA = false;
                } else {
                    try {
                        L.f19444a.e();
                        zA = L.f19447d.a();
                    } catch (Throwable th) {
                        Y4.a.a(L.class, th);
                        zA = false;
                    }
                }
                if (zA) {
                    f19968s = true;
                }
                Context context3 = f19959h;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                    throw null;
                }
                if ((context3 instanceof Application) && L.c()) {
                    String str3 = O4.d.f6125a;
                    Context context4 = f19959h;
                    if (context4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                        throw null;
                    }
                    O4.d.c((Application) context4, f19955d);
                }
                com.facebook.internal.A.d();
                com.facebook.internal.G.k();
                C2997d c2997d = C2997d.f19680c;
                Context context5 = f19959h;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                    throw null;
                }
                com.facebook.internal.L.t(context5);
                u callable = new u(i9);
                Intrinsics.checkNotNullParameter(callable, "callable");
                Za.J j9 = new Za.J(4, (boolean) (b10 == true ? 1 : 0));
                j9.f8937c = new CountDownLatch(1);
                c().execute(new FutureTask(new com.facebook.internal.D(b8 == true ? 1 : 0, j9, callable)));
                C3012t c3012t = C3012t.f19738a;
                C3012t.a(new com.applovin.impl.A(19), com.facebook.internal.r.Instrument);
                C3012t.a(new com.applovin.impl.A(20), com.facebook.internal.r.AppEvents);
                C3012t.a(new com.applovin.impl.A(21), com.facebook.internal.r.ChromeCustomTabsPrefetching);
                C3012t.a(new com.applovin.impl.A(22), com.facebook.internal.r.IgnoreAppSwitchToLoggedOut);
                C3012t.a(new com.applovin.impl.A(23), com.facebook.internal.r.BypassAppSwitch);
                c().execute(new FutureTask(new u(i7)));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
