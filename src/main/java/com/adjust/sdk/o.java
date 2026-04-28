package com.adjust.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f12404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12406d;

    public /* synthetic */ o(ActivityHandler activityHandler, String str, String str2, int i7) {
        this.f12403a = i7;
        this.f12404b = activityHandler;
        this.f12405c = str;
        this.f12406d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12403a) {
            case 0:
                this.f12404b.lambda$addGlobalPartnerParameter$23(this.f12405c, this.f12406d);
                break;
            default:
                this.f12404b.lambda$addGlobalCallbackParameter$21(this.f12405c, this.f12406d);
                break;
        }
    }
}
