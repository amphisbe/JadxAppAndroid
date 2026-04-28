package F0;

/* JADX INFO: renamed from: F0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0474v implements g6.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2871b;

    public /* synthetic */ C0474v(Object obj, int i7) {
        this.f2870a = i7;
        this.f2871b = obj;
    }

    @Override // g6.i
    public final Object get() {
        switch (this.f2870a) {
            case 0:
                return Boolean.valueOf(((B) this.f2871b).f2609y);
            case 1:
                try {
                    return (L0.B) ((Class) this.f2871b).getConstructor(null).newInstance(null);
                } catch (Exception e2) {
                    throw new IllegalStateException(e2);
                }
            default:
                A5.e eVar = (A5.e) this.f2871b;
                return new L0.M((C0.n) eVar.f190b, (R0.l) eVar.f191c);
        }
    }
}
