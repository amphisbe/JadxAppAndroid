package com.facebook.internal;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19622c;

    public /* synthetic */ D(int i7, Object obj, Object obj2) {
        this.f19620a = i7;
        this.f19621b = obj;
        this.f19622c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f19620a) {
            case 0:
                Za.J this$0 = (Za.J) this.f19621b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                com.facebook.u callable = (com.facebook.u) this.f19622c;
                Intrinsics.checkNotNullParameter(callable, "$callable");
                try {
                    this$0.f8936b = callable.call();
                } finally {
                    CountDownLatch countDownLatch = (CountDownLatch) this$0.f8937c;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            default:
                return VungleThreadPoolExecutor.Companion.m200getWrappedCallableWithFallback$lambda0((Callable) this.f19621b, (W9.a) this.f19622c);
        }
    }
}
