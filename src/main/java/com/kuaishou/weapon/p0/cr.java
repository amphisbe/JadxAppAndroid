package com.kuaishou.weapon.p0;

import android.os.Build;
import com.kuaishou.weapon.p0.jni.Engine;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f21248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f21249b;

    public cr() {
        b();
    }

    private void b() {
        if (!Engine.loadSuccess || f21249b) {
            return;
        }
        boolean zB = cp.b();
        int i7 = Build.VERSION.SDK_INT;
        if (zB && i7 < 29) {
            f21248a = Engine.off();
        }
        f21249b = true;
    }

    private boolean c() {
        return f21249b && f21248a > 1;
    }

    public int a() {
        if (!c()) {
            return -1;
        }
        long jA = co.f21237b.a();
        long jA2 = co.f21236a.a();
        if (f21248a == jA) {
            return (int) jA2;
        }
        return -1;
    }

    public int a(int i7, Class cls, String str, Object... objArr) {
        Method methodA;
        try {
            if (!c() || (methodA = df.a(cls, str, objArr)) == null) {
                return 0;
            }
            return Engine.mqc(methodA, i7);
        } catch (Exception unused) {
            return 0;
        }
    }

    public int a(Class cls, String str, Object... objArr) {
        try {
            if (c()) {
                return a(df.a(cls, str, objArr));
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    private int a(Method method) {
        try {
            int i7 = f21248a;
            if (i7 <= 1 || method == null) {
                return 0;
            }
            return Engine.mmo(method, i7, method.getModifiers());
        } catch (Exception unused) {
            return 0;
        }
    }
}
