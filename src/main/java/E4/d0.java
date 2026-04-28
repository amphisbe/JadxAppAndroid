package E4;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f2243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2244c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(l0 l0Var, P9.c cVar) {
        super(cVar);
        this.f2243b = l0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2242a = obj;
        this.f2244c |= Integer.MIN_VALUE;
        return this.f2243b.a(null, this);
    }
}
