package F0;

/* JADX INFO: renamed from: F0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0466m implements A0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0473u f2826b;

    public /* synthetic */ C0466m(C0473u c0473u, int i7) {
        this.f2825a = i7;
        this.f2826b = c0473u;
    }

    @Override // A0.k
    public void invoke(Object obj) {
        y0.M m3 = (y0.M) obj;
        switch (this.f2825a) {
            case 0:
                m3.onMediaMetadataChanged(this.f2826b.f2867x);
                break;
            default:
                m3.onAvailableCommandsChanged(this.f2826b.f2866w);
                break;
        }
    }
}
