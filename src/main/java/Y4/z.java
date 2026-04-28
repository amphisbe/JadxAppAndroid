package y4;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f39410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f39411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B f39412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39413d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(B b8, P9.c cVar) {
        super(cVar);
        this.f39412c = b8;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f39411b = obj;
        this.f39413d |= Integer.MIN_VALUE;
        return this.f39412c.h(0, this);
    }
}
