package k4;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f33850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f33854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33855f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, P9.c cVar) {
        super(cVar);
        this.f33854e = wVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33853d = obj;
        this.f33855f |= Integer.MIN_VALUE;
        return w.e(this.f33854e, 0, null, this);
    }
}
