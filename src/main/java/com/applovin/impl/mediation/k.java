package com.applovin.impl.mediation;

import com.applovin.impl.g4;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.q2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements g4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl f15028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15030d;

    public /* synthetic */ k(MediationServiceImpl mediationServiceImpl, Object obj, Object obj2, int i7) {
        this.f15027a = i7;
        this.f15028b = mediationServiceImpl;
        this.f15029c = obj;
        this.f15030d = obj2;
    }

    @Override // com.applovin.impl.g4.a
    public final void a(Object obj) {
        switch (this.f15027a) {
            case 0:
                h hVar = (h) this.f15029c;
                this.f15028b.a(hVar, (g4) this.f15030d, (String) obj);
                break;
            default:
                this.f15028b.a((q2) this.f15029c, (a.InterfaceC0025a) this.f15030d, (String) obj);
                break;
        }
    }
}
