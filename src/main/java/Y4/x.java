package y4;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f39400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f39401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f39402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f39403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39404e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(B b8, P9.c cVar) {
        super(cVar);
        this.f39403d = b8;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f39402c = obj;
        this.f39404e |= Integer.MIN_VALUE;
        return this.f39403d.f(null, this);
    }
}
