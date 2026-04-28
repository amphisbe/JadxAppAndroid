package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OnIsEnabledListener f12383c;

    public /* synthetic */ i(ActivityHandler activityHandler, OnIsEnabledListener onIsEnabledListener, int i7) {
        this.f12381a = i7;
        this.f12382b = activityHandler;
        this.f12383c = onIsEnabledListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12381a) {
            case 0:
                this.f12382b.lambda$isEnabled$9(this.f12383c);
                break;
            case 1:
                this.f12382b.lambda$isEnabled$11(this.f12383c);
                break;
            default:
                this.f12382b.lambda$isEnabled$10(this.f12383c);
                break;
        }
    }
}
