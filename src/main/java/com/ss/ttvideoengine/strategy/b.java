package com.ss.ttvideoengine.strategy;

import com.ss.ttvideoengine.TTVideoEngine;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StrategyManager f30776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TTVideoEngine f30777c;

    public /* synthetic */ b(StrategyManager strategyManager, TTVideoEngine tTVideoEngine, int i7) {
        this.f30775a = i7;
        this.f30776b = strategyManager;
        this.f30777c = tTVideoEngine;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30775a) {
            case 0:
                this.f30776b.lambda$enginePlay$12(this.f30777c);
                break;
            default:
                this.f30776b.lambda$bufferStart$13(this.f30777c);
                break;
        }
    }
}
