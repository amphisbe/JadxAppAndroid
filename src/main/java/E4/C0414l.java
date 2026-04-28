package E4;

/* JADX INFO: renamed from: E4.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0414l extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W9.l f2289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0415m f2291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2292d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0414l(C0415m c0415m, P9.c cVar) {
        super(cVar);
        this.f2291c = c0415m;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2290b = obj;
        this.f2292d |= Integer.MIN_VALUE;
        return this.f2291c.a(null, null, this);
    }
}
