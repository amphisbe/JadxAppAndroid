package rb;

import X6.C0658v;

/* JADX INFO: renamed from: rb.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4374k extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0658v f37105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37106c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4374k(C0658v c0658v, N9.d dVar) {
        super(dVar);
        this.f37105b = c0658v;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37104a = obj;
        this.f37106c |= Integer.MIN_VALUE;
        return this.f37105b.emit(null, this);
    }
}
