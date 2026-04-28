package E3;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f2129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2130c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, P9.c cVar) {
        super(cVar);
        this.f2129b = gVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2128a = obj;
        this.f2130c |= Integer.MIN_VALUE;
        return this.f2129b.b(this);
    }
}
