package com.ss.ttvideoengine.playermetrcis;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadCPU f30771b;

    public /* synthetic */ a(ThreadCPU threadCPU, int i7) {
        this.f30770a = i7;
        this.f30771b = threadCPU;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f30770a) {
            case 0:
                this.f30771b.lambda$refreshForVV$1();
                break;
            case 1:
                this.f30771b.lambda$refresh$0();
                break;
            default:
                this.f30771b.lambda$refreshStaticThreads$2();
                break;
        }
    }
}
