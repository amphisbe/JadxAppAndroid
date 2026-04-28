package rb;

import d4.C3303a;

/* JADX INFO: renamed from: rb.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4388z extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3303a f37160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f37161d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4388z(C3303a c3303a, N9.d dVar) {
        super(dVar);
        this.f37160c = c3303a;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37158a = obj;
        this.f37159b |= Integer.MIN_VALUE;
        return this.f37160c.collect(null, this);
    }
}
