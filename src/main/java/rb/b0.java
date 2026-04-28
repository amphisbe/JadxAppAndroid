package rb;

import ob.InterfaceC4150h0;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f37060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC4369f f37061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d0 f37062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC4150h0 f37063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f37064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f37065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c0 f37066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37067h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, N9.d dVar) {
        super(dVar);
        this.f37066g = c0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37065f = obj;
        this.f37067h |= Integer.MIN_VALUE;
        this.f37066g.collect(null, this);
        return O9.a.f6161a;
    }
}
