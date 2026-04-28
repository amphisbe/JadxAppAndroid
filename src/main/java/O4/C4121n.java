package o4;

/* JADX INFO: renamed from: o4.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4121n extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f35459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35460c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4121n(q qVar, P9.c cVar) {
        super(cVar);
        this.f35459b = qVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f35458a = obj;
        this.f35460c |= Integer.MIN_VALUE;
        return q.d(this.f35459b, 0, null, null, this);
    }
}
