package com.example.shortsky;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Config f19224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19225c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Config config, N9.d dVar) {
        super(dVar);
        this.f19224b = config;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f19223a = obj;
        this.f19225c |= Integer.MIN_VALUE;
        return this.f19224b.loadSetting(0L, this);
    }
}
