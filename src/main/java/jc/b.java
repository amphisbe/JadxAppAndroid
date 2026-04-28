package jc;

import h1.C3578c;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3578c f33529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f33530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f33531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3578c f33533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33534f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C3578c c3578c, P9.c cVar) {
        super(cVar);
        this.f33533e = c3578c;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33532d = obj;
        this.f33534f |= Integer.MIN_VALUE;
        return this.f33533e.c(this);
    }
}
