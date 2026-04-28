package E4;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f2206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(b0 b0Var, P9.c cVar) {
        super(cVar);
        this.f2206c = b0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2205b = obj;
        this.f2207d |= Integer.MIN_VALUE;
        return this.f2206c.d(null, this);
    }
}
