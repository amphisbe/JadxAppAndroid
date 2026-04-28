package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustDeeplink f12395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f12396d;

    public /* synthetic */ m(ActivityHandler activityHandler, AdjustDeeplink adjustDeeplink, long j, int i7) {
        this.f12393a = i7;
        this.f12394b = activityHandler;
        this.f12395c = adjustDeeplink;
        this.f12396d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12393a) {
            case 0:
                this.f12394b.lambda$processDeeplink$13(this.f12395c, this.f12396d);
                break;
            case 1:
                this.f12394b.lambda$processDeeplink$12(this.f12395c, this.f12396d);
                break;
            case 2:
                this.f12394b.lambda$processAndResolveDeeplink$14(this.f12395c, this.f12396d);
                break;
            default:
                this.f12394b.lambda$processAndResolveDeeplink$15(this.f12395c, this.f12396d);
                break;
        }
    }
}
