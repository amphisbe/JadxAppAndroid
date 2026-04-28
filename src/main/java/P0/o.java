package P0;

import A0.A;
import F0.C0459f;
import F0.T;
import F0.V;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.l f6270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0459f f6271c;

    public /* synthetic */ o(H0.l lVar, C0459f c0459f, int i7) {
        this.f6269a = i7;
        this.f6270b = lVar;
        this.f6271c = c0459f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6269a) {
            case 0:
                H0.l lVar = this.f6270b;
                lVar.getClass();
                int i7 = A.f7a;
                V v10 = lVar.f3628b.f2706a;
                v10.getClass();
                v10.f2714g.onVideoEnabled(this.f6271c);
                break;
            default:
                H0.l lVar2 = this.f6270b;
                C0459f c0459f = this.f6271c;
                lVar2.getClass();
                synchronized (c0459f) {
                }
                T t10 = lVar2.f3628b;
                int i9 = A.f7a;
                t10.f2706a.f2714g.onVideoDisabled(c0459f);
                break;
        }
    }
}
