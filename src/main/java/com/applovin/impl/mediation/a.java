package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.AbstractC1085b;
import com.applovin.impl.C1087c;
import com.applovin.impl.a7;
import com.applovin.impl.t2;

/* JADX INFO: loaded from: classes.dex */
public class a extends AbstractC1085b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1087c f14762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f14763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC0024a f14765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t2 f14766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f14767f;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.a$a, reason: collision with other inner class name */
    public interface InterfaceC0024a {
        void a(t2 t2Var);
    }

    public a(com.applovin.impl.sdk.k kVar) {
        this.f14763b = kVar.O();
        this.f14762a = kVar.e();
        this.f14764c = a7.a(com.applovin.impl.sdk.k.o(), "AdActivityObserver", kVar);
    }

    public void a(t2 t2Var, InterfaceC0024a interfaceC0024a) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f14763b.a("AdActivityObserver", "Starting for ad " + t2Var.getAdUnitId() + "...");
        }
        a();
        this.f14765d = interfaceC0024a;
        this.f14766e = t2Var;
        this.f14762a.a(this);
    }

    @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass().getName().equals(this.f14764c) && this.f14766e.p0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f14763b.a("AdActivityObserver", "App relaunched via launcher without an ad hidden callback, manually invoking ad hidden");
            }
            if (this.f14765d != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14763b.a("AdActivityObserver", "Invoking callback...");
                }
                this.f14765d.a(this.f14766e);
            }
            a();
            return;
        }
        if (this.f14767f == null) {
            this.f14767f = activity.getClass().getName();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14763b.a("AdActivityObserver", "Started tracking ad Activity: " + this.f14767f);
            }
        }
    }

    @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity.getClass().getName().equals(this.f14767f)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f14763b.a("AdActivityObserver", "Ad Activity destroyed: " + this.f14767f);
            }
            if (this.f14765d != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14763b.a("AdActivityObserver", "Invoking callback...");
                }
                this.f14765d.a(this.f14766e);
            }
            a();
        }
    }

    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f14763b.a("AdActivityObserver", "Cancelling...");
        }
        this.f14762a.b(this);
        this.f14765d = null;
        this.f14766e = null;
        this.f14767f = null;
    }
}
