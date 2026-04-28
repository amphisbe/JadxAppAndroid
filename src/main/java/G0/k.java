package G0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements A0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f3170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3171c;

    public /* synthetic */ k(x xVar, boolean z3, int i7) {
        this.f3169a = i7;
        this.f3170b = xVar;
        this.f3171c = z3;
    }

    @Override // A0.k
    public final void invoke(Object obj) {
        switch (this.f3169a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar = this.f3170b;
                boolean z3 = this.f3171c;
                ((y) null).Q();
                return;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar2 = this.f3170b;
                boolean z7 = this.f3171c;
                ((y) null).m();
                return;
            case 2:
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar3 = this.f3170b;
                boolean z10 = this.f3171c;
                ((y) null).f();
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onIsLoadingChanged$37(this.f3170b, this.f3171c, null);
                return;
        }
    }
}
