package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustPlayStoreSubscription f12380c;

    public /* synthetic */ h(ActivityHandler activityHandler, AdjustPlayStoreSubscription adjustPlayStoreSubscription, int i7) {
        this.f12378a = i7;
        this.f12379b = activityHandler;
        this.f12380c = adjustPlayStoreSubscription;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12378a) {
            case 0:
                this.f12379b.lambda$trackPlayStoreSubscription$42(this.f12380c);
                break;
            default:
                this.f12379b.lambda$trackPlayStoreSubscription$43(this.f12380c);
                break;
        }
    }
}
