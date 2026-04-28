package com.bytedance.bdtracker;

import android.view.View;
import com.bytedance.applog.log.LoggerImpl;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f17509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f17510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Class f17511d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f17508a = Collections.singletonList("WindowHelper");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f17512e = false;

    public static void a() {
        if (f17512e) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            f17509b = cls.getDeclaredField("mViews");
            Field declaredField = cls.getDeclaredField("sDefaultWindowManager");
            f17509b.setAccessible(true);
            if (f17509b.getType() != ArrayList.class) {
                f17509b.getType();
            }
            declaredField.setAccessible(true);
            declaredField.get(null);
        } catch (Throwable th) {
            LoggerImpl.global().error(f17508a, "Get window manager views failed", th, new Object[0]);
        }
        try {
            try {
                f17510c = Class.forName("com.android.internal.policy.PhoneWindow$DecorView");
            } catch (ClassNotFoundException unused) {
                f17510c = Class.forName("com.android.internal.policy.DecorView");
            }
        } catch (Throwable th2) {
            LoggerImpl.global().error(f17508a, "Get DecorView failed", th2, new Object[0]);
        }
        try {
            f17511d = Class.forName("android.widget.PopupWindow$PopupDecorView");
        } catch (Throwable th3) {
            LoggerImpl.global().error(f17508a, "Get popup view failed", th3, new Object[0]);
        }
        f17512e = true;
    }

    public static boolean a(View view) {
        if (!f17512e) {
            a();
        }
        Class<?> cls = view.getClass();
        return cls == f17510c || cls == f17511d;
    }
}
