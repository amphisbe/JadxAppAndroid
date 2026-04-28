package H0;

/* JADX INFO: renamed from: H0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0486g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f3609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Exception f3610c;

    public /* synthetic */ RunnableC0486g(l lVar, Exception exc, int i7) {
        this.f3608a = i7;
        this.f3609b = lVar;
        this.f3610c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception exc = this.f3610c;
        l lVar = this.f3609b;
        int i7 = this.f3608a;
        lVar.getClass();
        switch (i7) {
            case 0:
                int i9 = A0.A.f7a;
                lVar.f3628b.f2706a.f2714g.onAudioCodecError(exc);
                break;
            default:
                int i10 = A0.A.f7a;
                lVar.f3628b.f2706a.f2714g.onAudioSinkError(exc);
                break;
        }
    }
}
