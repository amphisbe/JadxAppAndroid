package com.unity3d.services.ads.operation.show;

import com.unity3d.ads.UnityAds;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShowOperationState f30846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UnityAds.UnityAdsShowError f30847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f30848d;

    public /* synthetic */ a(ShowOperationState showOperationState, UnityAds.UnityAdsShowError unityAdsShowError, String str, int i7) {
        this.f30845a = i7;
        this.f30846b = showOperationState;
        this.f30847c = unityAdsShowError;
        this.f30848d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30845a) {
            case 0:
                this.f30846b.onUnityAdsShowFailure(this.f30847c, this.f30848d);
                break;
            default:
                this.f30846b.lambda$onUnityAdsShowFailure$0(this.f30847c, this.f30848d);
                break;
        }
    }
}
