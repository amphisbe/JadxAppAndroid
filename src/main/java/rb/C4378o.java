package rb;

/* JADX INFO: renamed from: rb.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4378o extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4379p f37122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f37123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC4369f f37124e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4378o(C4379p c4379p, N9.d dVar) {
        super(dVar);
        this.f37122c = c4379p;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37120a = obj;
        this.f37121b |= Integer.MIN_VALUE;
        return this.f37122c.collect(null, this);
    }
}
