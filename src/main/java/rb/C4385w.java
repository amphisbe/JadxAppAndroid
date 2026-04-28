package rb;

/* JADX INFO: renamed from: rb.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4385w extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4386x f37147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f37148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4386x f37150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37151e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4385w(C4386x c4386x, N9.d dVar) {
        super(dVar);
        this.f37150d = c4386x;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37149c = obj;
        this.f37151e |= Integer.MIN_VALUE;
        return this.f37150d.emit(null, this);
    }
}
