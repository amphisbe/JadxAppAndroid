package o4;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f35470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35471c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, P9.c cVar) {
        super(cVar);
        this.f35470b = qVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f35469a = obj;
        this.f35471c |= Integer.MIN_VALUE;
        return q.e(this.f35470b, null, this);
    }
}
