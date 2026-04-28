package com.unity3d.services.ads.operation.load;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoadOperationState f30844b;

    public /* synthetic */ a(LoadOperationState loadOperationState, int i7) {
        this.f30843a = i7;
        this.f30844b = loadOperationState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30843a) {
            case 0:
                LoadModuleDecoratorTimeout.lambda$onOperationTimeout$0(this.f30844b);
                break;
            default:
                this.f30844b.lambda$onUnityAdsAdLoaded$1();
                break;
        }
    }
}
