package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f12409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12410d;

    public /* synthetic */ p(ActivityHandler activityHandler, boolean z3, String str, int i7) {
        this.f12407a = i7;
        this.f12408b = activityHandler;
        this.f12409c = z3;
        this.f12410d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12407a) {
            case 0:
                this.f12408b.lambda$setPushToken$33(this.f12409c, this.f12410d);
                break;
            default:
                this.f12408b.lambda$setPushToken$32(this.f12409c, this.f12410d);
                break;
        }
    }
}
