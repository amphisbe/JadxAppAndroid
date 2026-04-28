package j2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f33388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33389c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, P9.c cVar) {
        super(cVar);
        this.f33388b = lVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33387a = obj;
        this.f33389c |= Integer.MIN_VALUE;
        return this.f33388b.b(null, this);
    }
}
