package L0;

/* JADX INFO: renamed from: L0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0551x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I0.d f5220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0542n f5222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0546s f5223e;

    public /* synthetic */ RunnableC0551x(I0.d dVar, A a3, C0542n c0542n, C0546s c0546s, int i7) {
        this.f5219a = i7;
        this.f5220b = dVar;
        this.f5221c = a3;
        this.f5222d = c0542n;
        this.f5223e = c0546s;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [L0.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [L0.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [L0.A, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5219a) {
            case 0:
                I0.d dVar = this.f5220b;
                int i7 = dVar.f3883a;
                this.f5221c.onLoadStarted(i7, dVar.f3884b, this.f5222d, this.f5223e);
                break;
            case 1:
                I0.d dVar2 = this.f5220b;
                int i9 = dVar2.f3883a;
                this.f5221c.onLoadCompleted(i9, dVar2.f3884b, this.f5222d, this.f5223e);
                break;
            default:
                I0.d dVar3 = this.f5220b;
                int i10 = dVar3.f3883a;
                this.f5221c.onLoadCanceled(i10, dVar3.f3884b, this.f5222d, this.f5223e);
                break;
        }
    }
}
