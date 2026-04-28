package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustAdRevenue f12369c;

    public /* synthetic */ d(ActivityHandler activityHandler, AdjustAdRevenue adjustAdRevenue, int i7) {
        this.f12367a = i7;
        this.f12368b = activityHandler;
        this.f12369c = adjustAdRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12367a) {
            case 0:
                this.f12368b.lambda$trackAdRevenue$41(this.f12369c);
                break;
            default:
                this.f12368b.lambda$trackAdRevenue$40(this.f12369c);
                break;
        }
    }
}
