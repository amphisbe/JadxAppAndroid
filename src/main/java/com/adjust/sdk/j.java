package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustPlayStorePurchase f12386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnPurchaseVerificationFinishedListener f12387d;

    public /* synthetic */ j(ActivityHandler activityHandler, AdjustPlayStorePurchase adjustPlayStorePurchase, OnPurchaseVerificationFinishedListener onPurchaseVerificationFinishedListener, int i7) {
        this.f12384a = i7;
        this.f12385b = activityHandler;
        this.f12386c = adjustPlayStorePurchase;
        this.f12387d = onPurchaseVerificationFinishedListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12384a) {
            case 0:
                this.f12385b.lambda$verifyPlayStorePurchase$44(this.f12386c, this.f12387d);
                break;
            default:
                this.f12385b.lambda$verifyPlayStorePurchase$45(this.f12386c, this.f12387d);
                break;
        }
    }
}
