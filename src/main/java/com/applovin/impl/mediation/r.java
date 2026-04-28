package com.applovin.impl.mediation;

import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.h;
import com.applovin.impl.t2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15058c;

    public /* synthetic */ r(int i7, Object obj, Object obj2) {
        this.f15056a = i7;
        this.f15057b = obj;
        this.f15058c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15056a) {
            case 0:
                ((h.b) this.f15057b).a((MaxError) this.f15058c);
                break;
            case 1:
                ((MediationServiceImpl.b) this.f15057b).a((MaxAd) this.f15058c);
                break;
            case 2:
                ((b) this.f15057b).c((t2) this.f15058c);
                break;
            case 3:
                ((c) this.f15057b).a((t2) this.f15058c);
                break;
            default:
                ((h) this.f15057b).a((Runnable) this.f15058c);
                break;
        }
    }
}
