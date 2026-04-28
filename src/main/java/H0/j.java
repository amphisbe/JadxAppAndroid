package H0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3623e;

    public /* synthetic */ j(Object obj, int i7, long j, long j9, int i9) {
        this.f3619a = i9;
        this.f3623e = obj;
        this.f3620b = i7;
        this.f3621c = j;
        this.f3622d = j9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f3623e;
        switch (this.f3619a) {
            case 0:
                l lVar = (l) obj;
                lVar.getClass();
                int i7 = A0.A.f7a;
                lVar.f3628b.f2706a.f2714g.onAudioUnderrun(this.f3620b, this.f3621c, this.f3622d);
                break;
            default:
                ((O0.b) obj).f5999b.onBandwidthSample(this.f3620b, this.f3621c, this.f3622d);
                break;
        }
    }
}
