package com.ss.ttvideoengine;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TTVideoEngineImpl f30761b;

    public /* synthetic */ d(TTVideoEngineImpl tTVideoEngineImpl, int i7) {
        this.f30760a = i7;
        this.f30761b = tTVideoEngineImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30760a) {
            case 0:
                this.f30761b.lambda$saveEvent$5();
                break;
            default:
                this.f30761b.lambda$_fetchVideoInfo$6();
                break;
        }
    }
}
