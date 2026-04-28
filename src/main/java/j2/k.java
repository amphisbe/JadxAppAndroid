package j2;

import h2.C3593g;

/* JADX INFO: loaded from: classes.dex */
public final class k extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f33390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3593g f33391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f33392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f33394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33395f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, P9.c cVar) {
        super(cVar);
        this.f33394e = lVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33393d = obj;
        this.f33395f |= Integer.MIN_VALUE;
        return this.f33394e.a(this);
    }
}
