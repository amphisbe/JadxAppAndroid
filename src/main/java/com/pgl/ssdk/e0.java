package com.pgl.ssdk;

import android.content.Context;
import android.content.res.Configuration;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.ss.texturerender.TextureRenderKeys;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f30636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f30637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f30638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f30639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f30640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f30641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f30642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f30643h;

    public static int a(Context context) {
        try {
            Configuration configuration = context.getResources().getConfiguration();
            if (configuration != null) {
                return configuration.touchscreen;
            }
        } catch (Throwable unused) {
        }
        return 666666;
    }

    private static void b(Context context) {
        if (context == null) {
            return;
        }
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f30641f = (int) displayMetrics.density;
            f30640e = displayMetrics.densityDpi;
        } catch (Throwable unused) {
        }
    }

    private static void c(Context context) {
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f30642g = (int) displayMetrics.xdpi;
            f30643h = (int) displayMetrics.ydpi;
        } catch (Throwable unused) {
        }
    }

    private static void d(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            f30636a = displayMetrics.widthPixels;
            f30637b = displayMetrics.heightPixels;
            Display.Mode mode = defaultDisplay.getMode();
            f30638c = mode.getPhysicalWidth();
            f30639d = mode.getPhysicalHeight();
        } catch (Throwable unused) {
        }
    }

    public static String e(Context context) {
        int i7 = -1;
        if (context != null) {
            try {
                i7 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
            } catch (Throwable unused) {
            }
        }
        return String.valueOf(i7);
    }

    public static String f(Context context) {
        try {
            d(context);
            b(context);
            c(context);
        } catch (Throwable unused) {
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f30640e);
        sb2.append("[<!>]");
        sb2.append(f30636a);
        sb2.append(",");
        sb2.append(f30637b);
        sb2.append("[<!>]");
        sb2.append(f30638c);
        sb2.append(TextureRenderKeys.KEY_IS_X);
        return AbstractC3879d.p(sb2, f30639d, "[<!>]");
    }
}
