package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f12365c;

    public /* synthetic */ b(ActivityHandler activityHandler, boolean z3, int i7) {
        this.f12363a = i7;
        this.f12364b = activityHandler;
        this.f12365c = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12363a) {
            case 0:
                this.f12364b.lambda$onActivityLifecycle$0(this.f12365c);
                break;
            case 1:
                this.f12364b.lambda$trackMeasurementConsent$39(this.f12365c);
                break;
            case 2:
                this.f12364b.lambda$setCoppaComplianceInDelay$49(this.f12365c);
                break;
            case 3:
                this.f12364b.lambda$setOfflineMode$7(this.f12365c);
                break;
            case 4:
                this.f12364b.lambda$setOfflineMode$8(this.f12365c);
                break;
            case 5:
                this.f12364b.lambda$setEnabled$6(this.f12365c);
                break;
            case 6:
                this.f12364b.lambda$setPlayStoreKidsComplianceInDelay$50(this.f12365c);
                break;
            case 7:
                this.f12364b.lambda$setEnabled$5(this.f12365c);
                break;
            default:
                this.f12364b.lambda$onActivityLifecycle$1(this.f12365c);
                break;
        }
    }
}
