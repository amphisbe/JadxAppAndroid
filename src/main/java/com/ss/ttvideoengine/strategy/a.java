package com.ss.ttvideoengine.strategy;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StrategyManager f30774b;

    public /* synthetic */ a(StrategyManager strategyManager, int i7) {
        this.f30773a = i7;
        this.f30774b = strategyManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30773a) {
            case 0:
                this.f30774b.lambda$updateSettings$15();
                break;
            default:
                this.f30774b.lambda$clearAll$11();
                break;
        }
    }
}
