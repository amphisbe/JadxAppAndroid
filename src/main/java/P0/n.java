package P0;

import A0.A;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6265a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.l f6266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f6267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6268d;

    public /* synthetic */ n(H0.l lVar, int i7, long j) {
        this.f6266b = lVar;
        this.f6268d = i7;
        this.f6267c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f6268d;
        long j = this.f6267c;
        H0.l lVar = this.f6266b;
        int i9 = this.f6265a;
        lVar.getClass();
        switch (i9) {
            case 0:
                int i10 = A.f7a;
                lVar.f3628b.f2706a.f2714g.onDroppedFrames(i7, j);
                break;
            default:
                int i11 = A.f7a;
                lVar.f3628b.f2706a.f2714g.onVideoFrameProcessingOffset(j, i7);
                break;
        }
    }

    public /* synthetic */ n(H0.l lVar, long j, int i7) {
        this.f6266b = lVar;
        this.f6267c = j;
        this.f6268d = i7;
    }
}
