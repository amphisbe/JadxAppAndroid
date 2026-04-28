package com.unity3d.services.ads;

import com.unity3d.ads.IUnityAdsInitializationListener;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IUnityAdsInitializationListener f30841b;

    public /* synthetic */ a(IUnityAdsInitializationListener iUnityAdsInitializationListener, int i7) {
        this.f30840a = i7;
        this.f30841b = iUnityAdsInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30840a) {
            case 0:
                UnityAdsImplementation.lambda$initialize$0(this.f30841b);
                break;
            default:
                this.f30841b.onInitializationComplete();
                break;
        }
    }
}
