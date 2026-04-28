package k2;

/* JADX INFO: renamed from: k2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3758k extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3759l f33776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC3757j f33777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3759l f33779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33780e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3758k(C3759l c3759l, P9.c cVar) {
        super(cVar);
        this.f33779d = c3759l;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33778c = obj;
        this.f33780e |= Integer.MIN_VALUE;
        return this.f33779d.b(null, this);
    }
}
