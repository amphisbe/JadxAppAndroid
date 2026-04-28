package H0;

import F0.C0459f;
import F0.T;
import F0.V;

/* JADX INFO: renamed from: H0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0485f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f3606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0459f f3607c;

    public /* synthetic */ RunnableC0485f(l lVar, C0459f c0459f, int i7) {
        this.f3605a = i7;
        this.f3606b = lVar;
        this.f3607c = c0459f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3605a) {
            case 0:
                l lVar = this.f3606b;
                lVar.getClass();
                int i7 = A0.A.f7a;
                V v10 = lVar.f3628b.f2706a;
                v10.getClass();
                v10.f2714g.onAudioEnabled(this.f3607c);
                break;
            default:
                l lVar2 = this.f3606b;
                C0459f c0459f = this.f3607c;
                lVar2.getClass();
                synchronized (c0459f) {
                }
                T t10 = lVar2.f3628b;
                int i9 = A0.A.f7a;
                t10.f2706a.f2714g.onAudioDisabled(c0459f);
                break;
        }
    }
}
