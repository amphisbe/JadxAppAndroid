package com.kwai.network.a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f22820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f22821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n6 f22822c = new n6();

    public static final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        gc.a("AdSafeModeManager", "recoverNormalMode");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("safe_mode_crash_count", 0);
            editorEdit.commit();
        }
    }

    public static final void a(Context context, p6 enterSafeModeListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterSafeModeListener, "enterSafeModeListener");
        if (f22820a) {
            return;
        }
        f22820a = true;
        gc.a("AdSafeModeManager", "startSafeModeMonitor");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences != null ? sharedPreferences.getBoolean("safe_mode_safe_flg", false) : false) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("safe_mode_sp", 0);
            int i7 = sharedPreferences2 != null ? sharedPreferences2.getInt("safe_mode_crash_count", 0) : 0;
            StringBuilder sb2 = new StringBuilder("find safe flag.crashCount:");
            int i9 = i7 + 1;
            sb2.append(i9);
            gc.a("AdSafeModeManager", sb2.toString());
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("safe_mode_sp", 0);
            if (sharedPreferences3 != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
                editorEdit.putInt("safe_mode_crash_count", i9);
                editorEdit.commit();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences4 = context.getSharedPreferences("safe_mode_sp", 0);
            if (sharedPreferences4 != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences4.edit();
                editorEdit2.putBoolean("safe_mode_safe_flg", false);
                editorEdit2.commit();
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences5 = context.getSharedPreferences("safe_mode_sp", 0);
        int i10 = sharedPreferences5 != null ? sharedPreferences5.getInt("safe_mode_crash_count", 0) : 0;
        StringBuilder sbQ = AbstractC3879d.q(i10, "needEnterSafeMode,crashCount:", " ,safeModeState:");
        sbQ.append(i10 >= 2);
        gc.a("AdSafeModeManager", sbQ.toString());
        if (i10 >= 2) {
            gc.a("AdSafeModeManager", "onEnterSafeMode");
            enterSafeModeListener.a();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences6 = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences6 != null) {
            SharedPreferences.Editor editorEdit3 = sharedPreferences6.edit();
            editorEdit3.putBoolean("safe_mode_safe_flg", true);
            editorEdit3.commit();
        }
        gc.a("AdSafeModeManager", "startCounting");
        new Handler(Looper.getMainLooper()).postDelayed(new m6(context), 10000L);
        gc.a("AdSafeModeManager", "startAppBackGroundMonitor");
        Context applicationContext = context;
        while (applicationContext != null && !(applicationContext instanceof Application)) {
            applicationContext = applicationContext.getApplicationContext();
        }
        Application application = (Application) applicationContext;
        if (application != null) {
            new Handler(Looper.getMainLooper()).post(new l6(application, context));
        }
    }
}
