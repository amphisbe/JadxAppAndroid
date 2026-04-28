package k0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f33649b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(L l9, N9.d dVar) {
        super(2, dVar);
        this.f33649b = l9;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        v vVar = new v(this.f33649b, dVar);
        vVar.f33648a = obj;
        return vVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((L) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        L l9 = (L) this.f33648a;
        L l10 = this.f33649b;
        boolean z3 = false;
        if (!(l10 instanceof C3737c) && !(l10 instanceof C3745k) && l9 == l10) {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }
}
