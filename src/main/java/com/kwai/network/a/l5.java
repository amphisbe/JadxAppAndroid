package com.kwai.network.a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l5 {
    public abstract String a();

    public final void a(String str, String str2) {
        gc.c(a(), str2 + ", trackId: " + str);
    }

    public final void b(String str, String str2) {
        gc.d(a(), str2 + ", trackId: " + str);
    }

    public final void a(String str, String str2, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        gc.a(a(), str2 + ", trackId: " + str, throwable);
    }
}
