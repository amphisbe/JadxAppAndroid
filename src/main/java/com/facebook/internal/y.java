package com.facebook.internal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19767a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.facebook.appevents.m f19768b;

    public /* synthetic */ y(com.facebook.appevents.m mVar) {
        this.f19768b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.facebook.appevents.m mVar = this.f19768b;
        switch (this.f19767a) {
            case 0:
                mVar.getClass();
                break;
            default:
                mVar.getClass();
                C3012t c3012t = C3012t.f19738a;
                C3012t.a(new com.applovin.impl.A(24), r.AAM);
                C3012t.a(new com.applovin.impl.A(27), r.RestrictiveDataFiltering);
                C3012t.a(new com.applovin.impl.A(28), r.PrivacyProtection);
                C3012t.a(new com.applovin.impl.A(29), r.EventDeactivation);
                C3012t.a(new com.facebook.appevents.l(0), r.IapLogging);
                C3012t.a(new com.facebook.appevents.l(1), r.ProtectedMode);
                C3012t.a(new com.facebook.appevents.l(2), r.MACARuleMatching);
                C3012t.a(new com.facebook.appevents.l(3), r.BlocklistEvents);
                C3012t.a(new com.facebook.appevents.l(4), r.FilterRedactedEvents);
                C3012t.a(new com.applovin.impl.A(25), r.FilterSensitiveParams);
                C3012t.a(new com.applovin.impl.A(26), r.CloudBridge);
                break;
        }
    }

    public /* synthetic */ y(com.facebook.appevents.m mVar, x xVar) {
        this.f19768b = mVar;
    }
}
