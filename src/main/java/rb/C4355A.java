package rb;

/* JADX INFO: renamed from: rb.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4355A extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4356B f36983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36984c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4355A(C4356B c4356b, N9.d dVar) {
        super(dVar);
        this.f36983b = c4356b;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36982a = obj;
        this.f36984c |= Integer.MIN_VALUE;
        return this.f36983b.emit(null, this);
    }
}
