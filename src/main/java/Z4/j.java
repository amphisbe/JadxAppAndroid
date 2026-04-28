package z4;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f39926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f39929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f39930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f39931f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, P9.c cVar) {
        super(cVar);
        this.f39930e = kVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f39929d = obj;
        this.f39931f |= Integer.MIN_VALUE;
        return this.f39930e.e(0, this);
    }
}
