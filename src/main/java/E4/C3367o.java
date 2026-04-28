package e4;

/* JADX INFO: renamed from: e4.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3367o extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3368p f31439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31440d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3367o(C3368p c3368p, P9.c cVar) {
        super(cVar);
        this.f31439c = c3368p;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f31438b = obj;
        this.f31440d |= Integer.MIN_VALUE;
        return this.f31439c.d(0, this);
    }
}
