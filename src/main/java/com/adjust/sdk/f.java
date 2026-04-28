package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements IRunActivityHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12374b;

    public /* synthetic */ f(String str, int i7) {
        this.f12373a = i7;
        this.f12374b = str;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f12373a) {
            case 0:
                activityHandler.removeGlobalPartnerParameterI(this.f12374b);
                break;
            default:
                activityHandler.removeGlobalCallbackParameterI(this.f12374b);
                break;
        }
    }
}
