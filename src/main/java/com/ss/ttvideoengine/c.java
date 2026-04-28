package com.ss.ttvideoengine;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TTVideoEngineImpl f30758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Looper f30759c;

    public /* synthetic */ c(TTVideoEngineImpl tTVideoEngineImpl, Looper looper, int i7) {
        this.f30757a = i7;
        this.f30758b = tTVideoEngineImpl;
        this.f30759c = looper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30757a) {
            case 0:
                this.f30758b.lambda$_playInternal$7(this.f30759c);
                break;
            default:
                this.f30758b.lambda$_playInternal2$8(this.f30759c);
                break;
        }
    }
}
