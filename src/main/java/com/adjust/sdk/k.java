package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements IRunActivityHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12390c;

    public /* synthetic */ k(String str, String str2, int i7) {
        this.f12388a = i7;
        this.f12389b = str;
        this.f12390c = str2;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f12388a) {
            case 0:
                activityHandler.addGlobalPartnerParameterI(this.f12389b, this.f12390c);
                break;
            default:
                activityHandler.addGlobalCallbackParameterI(this.f12389b, this.f12390c);
                break;
        }
    }
}
