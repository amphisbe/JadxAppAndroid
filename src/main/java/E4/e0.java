package E4;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f2248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(l0 l0Var, P9.c cVar) {
        super(cVar);
        this.f2248b = l0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2247a = obj;
        this.f2249c |= Integer.MIN_VALUE;
        return this.f2248b.b(null, this);
    }
}
