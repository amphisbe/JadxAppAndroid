package com.applovin.impl;

import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.C1114p0;
import com.applovin.impl.k2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements C1114p0.c, k2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppLovinCommunicatorSubscriber f13392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13393b;

    public /* synthetic */ E0(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, Object obj) {
        this.f13392a = appLovinCommunicatorSubscriber;
        this.f13393b = obj;
    }

    @Override // com.applovin.impl.k2.a
    public void a(d2 d2Var, j2 j2Var) {
        ((q6) this.f13392a).a((com.applovin.impl.sdk.k) this.f13393b, d2Var, j2Var);
    }

    @Override // com.applovin.impl.C1114p0.c
    public void a(C1114p0.b bVar) {
        ((C1114p0) this.f13392a).a((C1114p0.c) this.f13393b, bVar);
    }
}
