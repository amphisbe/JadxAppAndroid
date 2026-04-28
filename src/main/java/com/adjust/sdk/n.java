package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements IRunActivityHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f12398b;

    public /* synthetic */ n(boolean z3, int i7) {
        this.f12397a = i7;
        this.f12398b = z3;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f12397a) {
            case 0:
                activityHandler.tryTrackMeasurementConsentI(this.f12398b);
                break;
            default:
                activityHandler.tryTrackMeasurementConsentI(this.f12398b);
                break;
        }
    }
}
