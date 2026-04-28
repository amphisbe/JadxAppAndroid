package Z6;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f8902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8903c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, P9.c cVar) {
        super(cVar);
        this.f8902b = oVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f8901a = obj;
        this.f8903c |= Integer.MIN_VALUE;
        return this.f8902b.c(null, null, this);
    }
}
