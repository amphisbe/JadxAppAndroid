package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class f6 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f13935g;

    public f6(com.applovin.impl.sdk.k kVar, String str, Runnable runnable) {
        this(kVar, false, str, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f13935g.run();
    }

    public f6(com.applovin.impl.sdk.k kVar, boolean z3, String str, Runnable runnable) {
        super(Z1.a.l("TaskRunnable:", str), kVar, z3);
        this.f13935g = runnable;
    }
}
