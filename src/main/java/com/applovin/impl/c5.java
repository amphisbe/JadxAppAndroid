package com.applovin.impl;

import com.applovin.impl.AbstractC1122u;

/* JADX INFO: loaded from: classes.dex */
public class c5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f13756g;

    public interface a {
        void a(AbstractC1122u.a aVar);
    }

    public c5(com.applovin.impl.sdk.k kVar, a aVar) {
        super("TaskCollectAdvertisingId", kVar, true);
        this.f13756g = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f13756g.a(this.f16225a.B().f());
    }
}
