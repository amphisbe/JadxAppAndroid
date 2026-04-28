package com.vungle.ads;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VungleThreadPoolExecutor f30861b;

    public /* synthetic */ c(VungleThreadPoolExecutor vungleThreadPoolExecutor, int i7) {
        this.f30860a = i7;
        this.f30861b = vungleThreadPoolExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30860a) {
            case 0:
                AnalyticsClient.m118initOrUpdate$lambda1(this.f30861b);
                break;
            case 1:
                VungleThreadPoolExecutor.m199submit$lambda2(this.f30861b);
                break;
            case 2:
                VungleThreadPoolExecutor.m197execute$lambda0(this.f30861b);
                break;
            default:
                VungleThreadPoolExecutor.m198submit$lambda1(this.f30861b);
                break;
        }
    }
}
