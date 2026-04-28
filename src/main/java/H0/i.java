package H0;

import com.vungle.ads.internal.presenter.MRAIDPresenter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3618c;

    public /* synthetic */ i(Object obj, long j, int i7) {
        this.f3616a = i7;
        this.f3618c = obj;
        this.f3617b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.f3617b;
        Object obj = this.f3618c;
        switch (this.f3616a) {
            case 0:
                l lVar = (l) obj;
                lVar.getClass();
                int i7 = A0.A.f7a;
                lVar.f3628b.f2706a.f2714g.onAudioPositionAdvancing(j);
                break;
            default:
                MRAIDPresenter.m224processCommand$lambda12((MRAIDPresenter) obj, j);
                break;
        }
    }
}
