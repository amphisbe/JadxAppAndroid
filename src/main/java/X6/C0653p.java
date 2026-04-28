package X6;

/* JADX INFO: renamed from: X6.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0653p extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f8456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y f8457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0653p(Y y10, P9.c cVar) {
        super(cVar);
        this.f8457c = y10;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f8456b = obj;
        this.f8458d |= Integer.MIN_VALUE;
        return this.f8457c.a(null, this);
    }
}
