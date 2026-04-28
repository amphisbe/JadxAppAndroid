package k2;

/* JADX INFO: renamed from: k2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3753f extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3756i f33750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3759l f33751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3756i f33753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33754e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3753f(C3756i c3756i, P9.c cVar) {
        super(cVar);
        this.f33753d = c3756i;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33752c = obj;
        this.f33754e |= Integer.MIN_VALUE;
        return this.f33753d.d(null, this);
    }
}
