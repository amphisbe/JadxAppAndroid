package P9;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends a {
    public h(N9.d dVar) {
        super(dVar);
        if (dVar != null && dVar.getContext() != N9.j.f5971a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // N9.d
    public final N9.i getContext() {
        return N9.j.f5971a;
    }
}
