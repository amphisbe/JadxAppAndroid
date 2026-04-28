package k0;

/* JADX INFO: loaded from: classes.dex */
public final class D extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f33567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K f33569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33570d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(K k, P9.c cVar) {
        super(cVar);
        this.f33569c = k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33568b = obj;
        this.f33570d |= Integer.MIN_VALUE;
        return this.f33569c.e(this);
    }
}
