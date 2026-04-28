package com.bytedance.bdtracker;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f18027a = new k0(null, "@APPLOG_APP_USE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f18028b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f18029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d4 f18030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static d4 f18031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f18032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f18033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Object f18034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f18035i;
    public static final Map<Integer, List<d4>> j;
    public static final List<WeakReference<Object>> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static d4 f18036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashSet<Integer> f18037m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile w f18038n;

    static {
        Arrays.asList("android.arch.lifecycle.ReportFragment", "androidx.lifecycle.ReportFragment");
        Collections.singletonList("com.bumptech.glide.manager.SupportRequestManagerFragment");
        f18029c = 0;
        j = new HashMap();
        k = new ArrayList();
        f18037m = new HashSet<>(8);
        f18038n = null;
    }

    public static d4 a() {
        d4 d4Var = f18030d;
        d4 d4Var2 = f18031e;
        if (d4Var2 != null) {
            return d4Var2;
        }
        if (d4Var != null) {
            return d4Var;
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        f18037m.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        f18037m.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f18027a.a(jCurrentTimeMillis);
        f18028b = false;
        LoggerImpl.global().debug("onActivityPaused:{}", activity != null ? activity.getClass().getName() : "");
        if (f18031e != null) {
            Object obj = f18034h;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            f18035i = jCurrentTimeMillis2;
            a(true, f18031e, jCurrentTimeMillis2);
            f18031e = null;
            f18034h = null;
            if (obj != null) {
                Iterator<WeakReference<Object>> it = k.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    WeakReference<Object> next = it.next();
                    if (next != null && next.get() == obj) {
                        it.remove();
                        break;
                    }
                }
            }
        }
        d4 d4Var = f18030d;
        if (d4Var != null) {
            f18033g = d4Var.f17502u;
            f18032f = jCurrentTimeMillis;
            a(false, d4Var, jCurrentTimeMillis);
            f18030d = null;
            if (activity != null) {
                activity.isChild();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f18027a.c(jCurrentTimeMillis);
        f18028b = true;
        String strC = u4.c(activity);
        LoggerImpl.global().debug("onActivityResumed:{} {}", strC, activity.getClass().getName());
        d4 d4VarA = a(activity.getClass(), false, activity.getClass().getName(), "", strC, u4.b(activity), jCurrentTimeMillis, u4.d(activity));
        f18030d = d4VarA;
        d4VarA.f17495A = !f18037m.remove(Integer.valueOf(activity.hashCode())) ? 1 : 0;
        activity.isChild();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        f18029c++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (f18033g != null) {
            int i7 = f18029c - 1;
            f18029c = i7;
            if (i7 <= 0) {
                f18033g = null;
                f18035i = 0L;
                f18032f = 0L;
                b.a(new c());
            }
        }
    }

    public static d4 a(Class<?> cls, boolean z3, String str, String str2, String str3, String str4, long j9, JSONObject jSONObject) {
        d4 d4Var = new d4();
        d4Var.f17499E = cls;
        if (TextUtils.isEmpty(str2)) {
            d4Var.f17502u = str;
        } else {
            d4Var.f17502u = AbstractC3879d.n(str, ":", str2);
        }
        d4Var.a(j9);
        d4Var.f17507z = j9;
        d4Var.f17500s = -1L;
        d4 d4Var2 = f18036l;
        d4Var.f17501t = d4Var2 != null ? d4Var2.f17502u : "";
        if (str3 == null) {
            str3 = "";
        }
        d4Var.f17503v = str3;
        d4Var.f17504w = d4Var2 != null ? d4Var2.f17503v : "";
        if (str4 == null) {
            str4 = "";
        }
        d4Var.f17505x = str4;
        d4Var.f17506y = d4Var2 != null ? d4Var2.f17505x : "";
        d4Var.f17974o = jSONObject;
        d4Var.f17498D = z3;
        b.a(d4Var, new v(d4Var));
        f18036l = d4Var;
        return d4Var;
    }

    public static synchronized w a(Application application) {
        try {
            if (f18038n == null) {
                f18038n = new w();
                application.registerActivityLifecycleCallbacks(f18038n);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18038n;
    }

    public void a(Activity activity, int i7) {
        d4 d4VarA = a(activity.getClass(), false, activity.getClass().getName(), "", u4.c(activity), u4.b(activity), System.currentTimeMillis(), u4.d(activity));
        f18030d = d4VarA;
        d4VarA.f17495A = !f18037m.remove(Integer.valueOf(i7)) ? 1 : 0;
    }

    public static d4 a(boolean z3, d4 d4Var, long j9) {
        d4 d4Var2 = (d4) d4Var.m21clone();
        d4Var2.a(j9);
        long j10 = j9 - d4Var.f17964c;
        if (j10 <= 0) {
            j10 = 1000;
        }
        d4Var2.f17500s = j10;
        d4Var2.f17498D = z3;
        b.a(d4Var2, new v(d4Var2));
        b.a(new t(d4Var2), new u());
        return d4Var2;
    }
}
