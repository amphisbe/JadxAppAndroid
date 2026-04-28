package com.facebook.ads.internal.dynamicloading;

import com.facebook.ads.AudienceNetworkAds;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudienceNetworkAds.InitListener f19476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f19477b;

    public b(AudienceNetworkAds.InitListener initListener, Throwable th) {
        this.f19476a = initListener;
        this.f19477b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19476a.onInitialized(DynamicLoaderFactory.createErrorInitResult(this.f19477b));
    }
}
