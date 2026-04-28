package k4;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f33844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f33848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33849f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar, P9.c cVar) {
        super(cVar);
        this.f33848e = wVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33847d = obj;
        this.f33849f |= Integer.MIN_VALUE;
        return w.d(this.f33848e, 0, null, this);
    }
}
