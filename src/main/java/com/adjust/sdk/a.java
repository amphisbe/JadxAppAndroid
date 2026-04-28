package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12362b;

    public /* synthetic */ a(ActivityHandler activityHandler, int i7) {
        this.f12361a = i7;
        this.f12362b = activityHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12361a) {
            case 0:
                this.f12362b.lambda$sendPreinstallReferrer$19();
                break;
            case 1:
                this.f12362b.lambda$removeGlobalPartnerParameters$31();
                break;
            case 2:
                this.f12362b.lambda$endFirstSessionDelay$48();
                break;
            case 3:
                this.f12362b.lambda$sendPreinstallReferrer$18();
                break;
            case 4:
                this.f12362b.lambda$sendReftagReferrer$17();
                break;
            case 5:
                this.f12362b.lambda$removeGlobalCallbackParameters$29();
                break;
            case 6:
                this.f12362b.lambda$gdprForgetMe$34();
                break;
            case 7:
                this.f12362b.lambda$gdprForgetMe$35();
                break;
            default:
                this.f12362b.lambda$sendReftagReferrer$16();
                break;
        }
    }
}
