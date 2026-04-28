package f4;

/* JADX INFO: renamed from: f4.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3443I extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3444J f31824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3444J f31826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31827d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3443I(C3444J c3444j, P9.c cVar) {
        super(cVar);
        this.f31826c = c3444j;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f31825b = obj;
        this.f31827d |= Integer.MIN_VALUE;
        return this.f31826c.g(0L, this);
    }
}
