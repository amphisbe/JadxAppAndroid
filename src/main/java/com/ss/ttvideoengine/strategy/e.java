package com.ss.ttvideoengine.strategy;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StrategyManager f30785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f30786c;

    public /* synthetic */ e(StrategyManager strategyManager, boolean z3, int i7) {
        this.f30784a = i7;
        this.f30785b = strategyManager;
        this.f30786c = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30784a) {
            case 0:
                this.f30785b.lambda$enableReleasePreRenderEngineInstanceByLRU$6(this.f30786c);
                break;
            case 1:
                this.f30785b.lambda$enableOptPreRenderOnSourceUpdate$5(this.f30786c);
                break;
            case 2:
                this.f30785b.lambda$preloadFirst$7(this.f30786c);
                break;
            default:
                this.f30785b.lambda$controlEngineRelease$4(this.f30786c);
                break;
        }
    }
}
