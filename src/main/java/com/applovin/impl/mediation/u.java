package com.applovin.impl.mediation;

import com.applovin.impl.mediation.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15067b;

    public /* synthetic */ u(Object obj, int i7) {
        this.f15066a = i7;
        this.f15067b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15066a) {
            case 0:
                ((h.b) this.f15067b).a();
                break;
            default:
                ((h) this.f15067b).l();
                break;
        }
    }
}
