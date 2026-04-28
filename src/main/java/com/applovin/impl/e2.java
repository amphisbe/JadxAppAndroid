package com.applovin.impl;

import com.applovin.impl.r5;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f13847a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.applovin.impl.sdk.k kVar) {
        if (f13847a) {
            return;
        }
        kVar.E().a(y1.f16357w0, "no_ads_loaded");
    }

    public static void b(com.applovin.impl.sdk.k kVar) {
        Long l9 = (Long) kVar.a(g3.f13955K7);
        if (l9.longValue() <= 0) {
            return;
        }
        kVar.q0().a(new f6(kVar, true, "submitIntegrationErrorReport", new B(1, kVar)), r5.b.OTHER, TimeUnit.SECONDS.toMillis(l9.longValue()));
    }

    public static void a() {
        f13847a = true;
    }
}
