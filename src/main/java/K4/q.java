package k4;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f33835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f33837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33838d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar, P9.c cVar) {
        super(cVar);
        this.f33837c = wVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33836b = obj;
        this.f33838d |= Integer.MIN_VALUE;
        return this.f33837c.g(0, this);
    }
}
