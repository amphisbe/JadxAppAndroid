package com.kwai.network.a;

import android.os.SystemClock;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class m4 extends Lambda implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n4 f22702a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(n4 n4Var) {
        super(0);
        this.f22702a = n4Var;
    }

    @Override // W9.a
    public Object invoke() {
        n4 n4Var = this.f22702a;
        if (n4Var.f22788d > 0) {
            n4Var.f22789e = (SystemClock.elapsedRealtime() - n4Var.f22788d) + n4Var.f22789e;
            n4Var.f22788d = SystemClock.elapsedRealtime();
        }
        return Long.valueOf(n4Var.f22789e);
    }
}
