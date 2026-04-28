package com.kwai.network.a;

import android.os.SystemClock;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class s3 extends Lambda implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t3 f23231a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(t3 t3Var) {
        super(0);
        this.f23231a = t3Var;
    }

    @Override // W9.a
    public Object invoke() {
        t3 t3Var = this.f23231a;
        if (t3Var.f23290d > 0) {
            t3Var.f23291e = (SystemClock.elapsedRealtime() - t3Var.f23290d) + t3Var.f23291e;
            t3Var.f23290d = SystemClock.elapsedRealtime();
        }
        return Long.valueOf(t3Var.f23291e);
    }
}
