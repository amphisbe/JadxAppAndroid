package k4;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y f33868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f33870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, P9.c cVar) {
        super(cVar);
        this.f33870c = yVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33869b = obj;
        this.f33871d |= Integer.MIN_VALUE;
        return this.f33870c.d(this);
    }
}
