package rb;

/* JADX INFO: loaded from: classes4.dex */
public final class M extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0.x f37021c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(k0.x xVar, N9.d dVar) {
        super(dVar);
        this.f37021c = xVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37019a = obj;
        this.f37020b |= Integer.MIN_VALUE;
        return this.f37021c.emit(null, this);
    }
}
