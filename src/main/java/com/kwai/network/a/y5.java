package com.kwai.network.a;

import d8.C3324a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c0 f23741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y5 f23742b = new y5();

    public final c0 a() {
        c0 e6Var;
        if (f23741a == null) {
            synchronized (y5.class) {
                if (f23741a == null) {
                    try {
                        e6Var = new C3324a();
                    } catch (Throwable throwable) {
                        String message = throwable.getMessage();
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        gc.a("AdNetLogger", message, throwable);
                        e6Var = new e6();
                    }
                    f23741a = e6Var;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("get: ");
        c0 c0Var = f23741a;
        sb2.append(c0Var != null ? c0Var.getClass().getName() : null);
        gc.d("NetWorkServiceEntrance", sb2.toString());
        return f23741a;
    }
}
