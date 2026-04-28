package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustEvent f12413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnPurchaseVerificationFinishedListener f12414d;

    public /* synthetic */ q(ActivityHandler activityHandler, AdjustEvent adjustEvent, OnPurchaseVerificationFinishedListener onPurchaseVerificationFinishedListener, int i7) {
        this.f12411a = i7;
        this.f12412b = activityHandler;
        this.f12413c = adjustEvent;
        this.f12414d = onPurchaseVerificationFinishedListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12411a) {
            case 0:
                this.f12412b.lambda$verifyAndTrackPlayStorePurchase$46(this.f12413c, this.f12414d);
                break;
            default:
                this.f12412b.lambda$verifyAndTrackPlayStorePurchase$47(this.f12413c, this.f12414d);
                break;
        }
    }
}
