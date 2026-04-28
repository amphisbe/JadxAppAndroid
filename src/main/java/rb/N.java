package rb;

/* JADX INFO: loaded from: classes4.dex */
public final class N extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X6.B f37024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f37025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC4369f f37026e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(X6.B b8, N9.d dVar) {
        super(dVar);
        this.f37024c = b8;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37022a = obj;
        this.f37023b |= Integer.MIN_VALUE;
        return this.f37024c.emit(null, this);
    }
}
