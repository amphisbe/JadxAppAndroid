package F4;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f2934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f2936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, P9.c cVar) {
        super(cVar);
        this.f2936c = jVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2935b = obj;
        this.f2937d |= Integer.MIN_VALUE;
        return this.f2936c.b(null, this);
    }
}
