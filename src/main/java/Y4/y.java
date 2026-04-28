package y4;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f39405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f39406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f39407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f39408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39409e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(B b8, P9.c cVar) {
        super(cVar);
        this.f39408d = b8;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f39407c = obj;
        this.f39409e |= Integer.MIN_VALUE;
        return this.f39408d.g(null, null, this);
    }
}
