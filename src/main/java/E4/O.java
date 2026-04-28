package E4;

/* JADX INFO: loaded from: classes2.dex */
public final class O extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f2195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(b0 b0Var, P9.c cVar) {
        super(cVar);
        this.f2195d = b0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2194c = obj;
        this.f2196e |= Integer.MIN_VALUE;
        return this.f2195d.a(null, null, this);
    }
}
