package e4;

/* JADX INFO: renamed from: e4.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3361i extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3362j f31428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3361i(C3362j c3362j, P9.c cVar) {
        super(cVar);
        this.f31428c = c3362j;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f31427b = obj;
        this.f31429d |= Integer.MIN_VALUE;
        return this.f31428c.d(0, this);
    }
}
