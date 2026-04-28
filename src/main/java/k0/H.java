package k0;

/* JADX INFO: loaded from: classes.dex */
public final class H extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f33585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f33587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K f33589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33590f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(K k, P9.c cVar) {
        super(cVar);
        this.f33589e = k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33588d = obj;
        this.f33590f |= Integer.MIN_VALUE;
        return this.f33589e.i(null, null, this);
    }
}
