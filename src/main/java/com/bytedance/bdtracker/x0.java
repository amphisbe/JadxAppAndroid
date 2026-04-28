package com.bytedance.bdtracker;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f18060b;

    public x0(Runnable checkTask) {
        Intrinsics.checkParameterIsNotNull(checkTask, "checkTask");
        this.f18060b = checkTask;
    }

    @Override // com.bytedance.bdtracker.w0
    public void a() {
        this.f18039a.removeCallbacks(this.f18060b);
        this.f18039a.postDelayed(this.f18060b, 100L);
    }
}
