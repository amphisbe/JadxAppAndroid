package com.example.shortsky;

import E4.C0405c;
import J9.n;
import android.app.Application;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f19204a = C8.a.l(new C0405c(18));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static App f19205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f19206c;

    public static final Application a() {
        App app = f19205b;
        if (app != null) {
            return app;
        }
        Intrinsics.throwUninitializedPropertyAccessException("innerApp");
        return null;
    }

    public static final InterfaceC4131A b() {
        return (InterfaceC4131A) f19204a.getValue();
    }
}
