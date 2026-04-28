package sb;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements N9.d, P9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N9.d f37349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N9.i f37350b;

    public w(N9.d dVar, N9.i iVar) {
        this.f37349a = dVar;
        this.f37350b = iVar;
    }

    @Override // P9.d
    public final P9.d getCallerFrame() {
        N9.d dVar = this.f37349a;
        if (dVar instanceof P9.d) {
            return (P9.d) dVar;
        }
        return null;
    }

    @Override // N9.d
    public final N9.i getContext() {
        return this.f37350b;
    }

    @Override // N9.d
    public final void resumeWith(Object obj) {
        this.f37349a.resumeWith(obj);
    }
}
