package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements IRunActivityHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustThirdPartySharing f12392b;

    public /* synthetic */ l(AdjustThirdPartySharing adjustThirdPartySharing, int i7) {
        this.f12391a = i7;
        this.f12392b = adjustThirdPartySharing;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f12391a) {
            case 0:
                activityHandler.tryTrackThirdPartySharingI(this.f12392b);
                break;
            default:
                activityHandler.tryTrackThirdPartySharingI(this.f12392b);
                break;
        }
    }
}
