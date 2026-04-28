package f4;

/* JADX INFO: renamed from: f4.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3435A extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3440F f31790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3440F f31793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31794e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3435A(C3440F c3440f, P9.c cVar) {
        super(cVar);
        this.f31793d = c3440f;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f31792c = obj;
        this.f31794e |= Integer.MIN_VALUE;
        return this.f31793d.u(false, this);
    }
}
