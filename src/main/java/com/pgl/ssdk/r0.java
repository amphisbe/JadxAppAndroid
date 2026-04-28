package com.pgl.ssdk;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public class r0 {
    public static Handler a() {
        return a1.a().b();
    }

    public static Handler b() {
        return a1.a().c();
    }

    public static void a(Runnable runnable) {
        Handler handlerA;
        if (runnable == null || (handlerA = a()) == null) {
            return;
        }
        handlerA.post(runnable);
    }

    public static void b(Runnable runnable) {
        Handler handlerB;
        if (runnable == null || (handlerB = b()) == null) {
            return;
        }
        handlerB.post(runnable);
    }
}
