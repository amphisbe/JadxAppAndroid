package com.applovin.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.WindowManager;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.applovin.impl.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1104k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f14203a = new HashMap(2);

    /* JADX INFO: renamed from: com.applovin.impl.k0$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14206c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f14207d;

        /* JADX INFO: renamed from: com.applovin.impl.k0$a$a, reason: collision with other inner class name */
        public static class C0022a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f14208a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f14209b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f14210c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f14211d;

            public C0022a a(int i7) {
                this.f14210c = i7;
                return this;
            }

            public C0022a b(int i7) {
                this.f14211d = i7;
                return this;
            }

            public C0022a c(int i7) {
                this.f14208a = i7;
                return this;
            }

            public C0022a d(int i7) {
                this.f14209b = i7;
                return this;
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("CompatibilityUtils.ScreenCornerRadii.ScreenCornerRadiiBuilder(topLeft=");
                sb2.append(this.f14208a);
                sb2.append(", topRight=");
                sb2.append(this.f14209b);
                sb2.append(", bottomLeft=");
                sb2.append(this.f14210c);
                sb2.append(", bottomRight=");
                return AbstractC3879d.p(sb2, this.f14211d, ")");
            }

            public a a() {
                return new a(this.f14208a, this.f14209b, this.f14210c, this.f14211d);
            }
        }

        public a(int i7, int i9, int i10, int i11) {
            this.f14204a = i7;
            this.f14205b = i9;
            this.f14206c = i10;
            this.f14207d = i11;
        }

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public int b() {
            return this.f14207d;
        }

        public int c() {
            return this.f14204a;
        }

        public int d() {
            return this.f14205b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.a(this) && c() == aVar.c() && d() == aVar.d() && a() == aVar.a() && b() == aVar.b();
        }

        public int hashCode() {
            return b() + ((a() + ((d() + ((c() + 59) * 59)) * 59)) * 59);
        }

        public String toString() {
            return "CompatibilityUtils.ScreenCornerRadii(topLeft=" + c() + ", topRight=" + d() + ", bottomLeft=" + a() + ", bottomRight=" + b() + ")";
        }

        public int a() {
            return this.f14206c;
        }
    }

    public static void a() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        } catch (Throwable unused) {
        }
    }

    public static Point b(Context context) {
        int orientation = AppLovinSdkUtils.getOrientation(context);
        com.applovin.impl.sdk.k kVar = com.applovin.impl.sdk.k.f15684C0;
        boolean z3 = kVar == null || ((Boolean) kVar.a(l4.f14445a6)).booleanValue();
        if (!c(context) || z3) {
            Map map = f14203a;
            if (map.containsKey(Integer.valueOf(orientation))) {
                return (Point) map.get(Integer.valueOf(orientation));
            }
        }
        Point point = new Point();
        point.x = 480;
        point.y = 320;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (b()) {
                Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
                point = new Point(bounds.width(), bounds.height());
            } else {
                defaultDisplay.getRealSize(point);
            }
        }
        StrictMode.setVmPolicy(vmPolicy);
        f14203a.put(Integer.valueOf(orientation), point);
        return point;
    }

    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        return packageManager.hasSystemFeature("android.hardware.type.foldable") || packageManager.hasSystemFeature("android.hardware.sensor.hinge_angle");
    }

    public static boolean d() {
        return true;
    }

    public static boolean e() {
        return true;
    }

    public static boolean f() {
        return true;
    }

    public static boolean g() {
        return true;
    }

    public static boolean h() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean j() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean k() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean c() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public static Point a(Context context) {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        StrictMode.setVmPolicy(vmPolicy);
        return point;
    }

    public static a a(Context context, com.applovin.impl.sdk.k kVar) {
        a aVarA = null;
        if (((Boolean) kVar.a(l4.f14363O3)).booleanValue() && k()) {
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                try {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    aVarA = new a.C0022a().c(a(0, defaultDisplay)).d(a(1, defaultDisplay)).a(a(3, defaultDisplay)).b(a(2, defaultDisplay)).a();
                } catch (Throwable unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        return aVarA;
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 30;
    }

    private static int a(int i7, Display display) {
        RoundedCorner roundedCorner = display.getRoundedCorner(i7);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return -1;
    }

    public static boolean a(String str, Context context) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
