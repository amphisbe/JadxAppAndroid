package E4;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f2228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2229c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, P9.c cVar) {
        super(cVar);
        this.f2228b = b0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2227a = obj;
        this.f2229c |= Integer.MIN_VALUE;
        return this.f2228b.s(this);
    }
}
