package com.bytedance.bdtracker;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.migrate.MigrateDetectorActivity;

/* JADX INFO: loaded from: classes.dex */
public final class h2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile h2 f17592e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PackageManager f17593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ComponentName f17594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f17596d;

    public h2(Context context) {
        int componentEnabledSetting;
        int i7;
        Context applicationContext = context.getApplicationContext();
        SharedPreferences sharedPreferences = context.getSharedPreferences("bdtracker_dr_migrate_detector", 0);
        this.f17596d = sharedPreferences;
        PackageManager packageManager = applicationContext.getPackageManager();
        this.f17593a = packageManager;
        ComponentName componentName = new ComponentName(context, (Class<?>) MigrateDetectorActivity.class);
        this.f17594b = componentName;
        try {
            componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
            i7 = sharedPreferences.getInt("component_state", 0);
            IAppLogLogger iAppLogLoggerGlobal = LoggerImpl.global();
            StringBuilder sbA = a.a("MigrateDetector#isMigrateInternal cs=");
            sbA.append(a(componentEnabledSetting));
            sbA.append(" ss=");
            sbA.append(a(i7));
            iAppLogLoggerGlobal.debug(sbA.toString(), new Object[0]);
        } catch (Exception unused) {
        }
        boolean z3 = componentEnabledSetting == 0 && i7 == 2;
        this.f17595c = z3;
        IAppLogLogger iAppLogLoggerGlobal2 = LoggerImpl.global();
        StringBuilder sbA2 = a.a("MigrateDetector#constructor migrate=");
        sbA2.append(z3);
        iAppLogLoggerGlobal2.debug(sbA2.toString(), new Object[0]);
    }

    public static h2 a(Context context) {
        if (f17592e == null) {
            synchronized (h2.class) {
                try {
                    if (f17592e == null) {
                        f17592e = new h2(context);
                    }
                } finally {
                }
            }
        }
        return f17592e;
    }

    public static String a(int i7) {
        return i7 != 0 ? i7 != 1 ? i7 != 2 ? "UNKNOWN" : "STATE_DISABLED" : "STATE_ENABLED" : "STATE_DEFAULT";
    }

    public void a() {
        LoggerImpl.global().debug("MigrateDetector#disableComponent", new Object[0]);
        this.f17593a.setComponentEnabledSetting(this.f17594b, 2, 1);
        this.f17596d.edit().putInt("component_state", 2).apply();
    }
}
