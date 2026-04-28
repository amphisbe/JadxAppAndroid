package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12377c;

    public /* synthetic */ g(ActivityHandler activityHandler, String str, int i7) {
        this.f12375a = i7;
        this.f12376b = activityHandler;
        this.f12377c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12375a) {
            case 0:
                this.f12376b.lambda$setExternalDeviceIdInDelay$51(this.f12377c);
                break;
            case 1:
                this.f12376b.lambda$removeGlobalPartnerParameter$27(this.f12377c);
                break;
            default:
                this.f12376b.lambda$removeGlobalCallbackParameter$25(this.f12377c);
                break;
        }
    }
}
