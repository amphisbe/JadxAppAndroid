package G0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements A0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f3140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3141c;

    public /* synthetic */ b(x xVar, String str, int i7) {
        this.f3139a = i7;
        this.f3140b = xVar;
        this.f3141c = str;
    }

    @Override // A0.k
    public final void invoke(Object obj) {
        switch (this.f3139a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar = this.f3140b;
                String str = this.f3141c;
                ((y) null).j0();
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar2 = this.f3140b;
                String str2 = this.f3141c;
                ((y) null).d0();
                return;
        }
    }
}
