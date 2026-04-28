package G0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements A0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f3158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3161e;

    public /* synthetic */ h(x xVar, String str, long j, long j9, int i7) {
        this.f3157a = i7;
        this.f3158b = xVar;
        this.f3159c = str;
        this.f3160d = j;
        this.f3161e = j9;
    }

    @Override // A0.k
    public final void invoke(Object obj) {
        switch (this.f3157a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onAudioDecoderInitialized$4(this.f3158b, this.f3159c, this.f3160d, this.f3161e, null);
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onVideoDecoderInitialized$17(this.f3158b, this.f3159c, this.f3160d, this.f3161e, null);
                return;
        }
    }
}
