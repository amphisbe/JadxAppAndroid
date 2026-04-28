package com.bytedance.bdtracker;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.bdtracker.l0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f17674a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class f17675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f17676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f17677d = a("com.tencent.smtt.sdk.WebView");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f17678e = a("android.support.v7.widget.RecyclerView");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f17679f = a("android.support.v4.view.ViewPager");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f17680g = a("android.support.v4.widget.SwipeRefreshLayout");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f17681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f17682i;
    public static boolean j;

    static {
        a("android.support.v4.app.Fragment");
        a("android.support.v4.app.FragmentActivity");
        a("android.support.v7.app.AlertDialog");
        a("android.support.v7.view.menu.ListMenuItemView");
        f17681h = a("androidx.recyclerview.widget.RecyclerView");
        f17682i = a("androidx.viewpager.widget.ViewPager");
        j = a("androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
        a("androidx.fragment.app.Fragment");
        a("androidx.fragment.app.FragmentActivity");
        a("androidx.appcompat.app.AlertDialog");
        a("androidx.appcompat.view.menu.ListMenuItemView");
    }

    public static Class<?> a(Class<?> cls) {
        while (cls != null && !cls.equals(ViewGroup.class)) {
            try {
                f17676c = cls.getDeclaredMethod("getChildAdapterPosition", View.class);
            } catch (NoSuchMethodException unused) {
            }
            if (f17676c == null) {
                try {
                    f17676c = cls.getDeclaredMethod("getChildPosition", View.class);
                } catch (NoSuchMethodException unused2) {
                }
            }
            if (f17676c != null) {
                return cls;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static boolean b(View view) {
        boolean z3 = f17677d;
        return false;
    }

    public static boolean c(Object obj) {
        return f17679f && l0.b.a(obj, "android.support.v4.view.ViewPager");
    }

    public static boolean a(View view) {
        return (view instanceof WebView) || b(view);
    }

    public static boolean b(Object obj) {
        return f17678e && l0.b.a(obj, "android.support.v7.widget.RecyclerView");
    }

    public static boolean a(Object obj) {
        return f17681h && (obj instanceof RecyclerView);
    }

    public static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
