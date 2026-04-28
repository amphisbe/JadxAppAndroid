package com.applovin.impl;

import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: loaded from: classes.dex */
class d6 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f7 f13809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppLovinAdLoadListener f13810h;

    public d6(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskResolveVastWrapper", kVar);
        this.f13810h = appLovinAdLoadListener;
        this.f13809g = f7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA = n7.a(this.f13809g);
        if (!StringUtils.isValidString(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Resolving VAST failed. Could not find resolution URL");
            }
            a(-1);
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Resolving VAST ad with depth " + this.f13809g.d() + " at " + strA);
        }
        try {
            this.f16225a.q0().a(new a(com.applovin.impl.sdk.network.a.a(this.f16225a).b(strA).c("GET").a(c8.f13762f).a(((Integer) this.f16225a.a(l4.f14601v4)).intValue()).c(((Integer) this.f16225a.a(l4.f14609w4)).intValue()).a(false).a(), this.f16225a));
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Unable to resolve VAST wrapper", th);
            }
            a(-1);
        }
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, c8 c8Var, int i7) {
            this.f16225a.q0().a(v5.a(c8Var, d6.this.f13809g, d6.this.f13810h, d6.this.f16225a));
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, c8 c8Var) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Unable to resolve VAST wrapper. Server returned " + i7);
            }
            d6.this.a(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "Failed to resolve VAST wrapper due to error code " + i7);
        }
        if (i7 == -1009) {
            AppLovinAdLoadListener appLovinAdLoadListener = this.f13810h;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(i7);
                return;
            }
            return;
        }
        n7.a(this.f13809g, this.f13810h, i7 == -1001 ? g7.TIMED_OUT : g7.GENERAL_WRAPPER_ERROR, i7, this.f16225a);
    }
}
