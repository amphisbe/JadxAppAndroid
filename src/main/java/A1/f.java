package A1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f90a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f91b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f92c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f93d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, N9.d dVar) {
        super(dVar);
        this.f92c = gVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f91b = obj;
        this.f93d |= Integer.MIN_VALUE;
        return g.c(this.f92c, null, this);
    }
}
