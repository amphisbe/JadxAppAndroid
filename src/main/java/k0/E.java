package k0;

/* JADX INFO: loaded from: classes.dex */
public final class E extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f33571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K f33573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(K k, P9.c cVar) {
        super(cVar);
        this.f33573c = k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33572b = obj;
        this.f33574d |= Integer.MIN_VALUE;
        return this.f33573c.f(this);
    }
}
