package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustEvent f12372c;

    public /* synthetic */ e(ActivityHandler activityHandler, AdjustEvent adjustEvent, int i7) {
        this.f12370a = i7;
        this.f12371b = activityHandler;
        this.f12372c = adjustEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12370a) {
            case 0:
                this.f12371b.lambda$trackEvent$3(this.f12372c);
                break;
            default:
                this.f12371b.lambda$trackEvent$4(this.f12372c);
                break;
        }
    }
}
