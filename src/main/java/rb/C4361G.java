package rb;

/* JADX INFO: renamed from: rb.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4361G extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X6.B f36998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X6.B f37001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f37002e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4361G(X6.B b8, N9.d dVar) {
        super(dVar);
        this.f37001d = b8;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36999b = obj;
        this.f37000c |= Integer.MIN_VALUE;
        return this.f37001d.emit(null, this);
    }
}
