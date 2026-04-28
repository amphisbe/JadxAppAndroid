package H0;

/* JADX INFO: renamed from: H0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0487h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3615e;

    public /* synthetic */ RunnableC0487h(Object obj, String str, long j, long j9, int i7) {
        this.f3611a = i7;
        this.f3615e = obj;
        this.f3612b = str;
        this.f3613c = j;
        this.f3614d = j9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f3615e;
        int i7 = this.f3611a;
        l lVar = (l) obj;
        lVar.getClass();
        switch (i7) {
            case 0:
                int i9 = A0.A.f7a;
                lVar.f3628b.f2706a.f2714g.onAudioDecoderInitialized(this.f3612b, this.f3613c, this.f3614d);
                break;
            default:
                int i10 = A0.A.f7a;
                lVar.f3628b.f2706a.f2714g.onVideoDecoderInitialized(this.f3612b, this.f3613c, this.f3614d);
                break;
        }
    }
}
