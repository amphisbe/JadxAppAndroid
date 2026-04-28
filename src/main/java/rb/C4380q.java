package rb;

/* JADX INFO: renamed from: rb.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4380q extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Za.J f37129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Za.J f37130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC4369f f37131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public sb.s f37132f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4380q(Za.J j, N9.d dVar) {
        super(dVar);
        this.f37129c = j;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37127a = obj;
        this.f37128b |= Integer.MIN_VALUE;
        return this.f37129c.collect(null, this);
    }
}
