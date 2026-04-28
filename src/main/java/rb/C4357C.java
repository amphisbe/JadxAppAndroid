package rb;

/* JADX INFO: renamed from: rb.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4357C extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4358D f36988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4358D f36991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4357C(C4358D c4358d, N9.d dVar) {
        super(dVar);
        this.f36991d = c4358d;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36989b = obj;
        this.f36990c |= Integer.MIN_VALUE;
        return this.f36991d.emit(null, this);
    }
}
