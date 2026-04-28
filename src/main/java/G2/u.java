package g2;

/* JADX INFO: loaded from: classes.dex */
public final class u extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f32212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f32213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32214c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, P9.c cVar) {
        super(cVar);
        this.f32213b = vVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f32212a = obj;
        this.f32214c |= Integer.MIN_VALUE;
        return this.f32213b.c(null, this);
    }
}
