package rb;

import d4.C3303a;

/* JADX INFO: renamed from: rb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4364a extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public sb.s f37052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3303a f37054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37055d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4364a(C3303a c3303a, N9.d dVar) {
        super(dVar);
        this.f37054c = c3303a;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37053b = obj;
        this.f37055d |= Integer.MIN_VALUE;
        return this.f37054c.collect(null, this);
    }
}
