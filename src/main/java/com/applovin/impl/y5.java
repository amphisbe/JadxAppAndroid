package com.applovin.impl;

import com.applovin.impl.b7;
import com.applovin.impl.r5;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
class y5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f7 f16381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppLovinAdLoadListener f16382h;

    public y5(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskRenderVastAd", kVar);
        this.f16382h = appLovinAdLoadListener;
        this.f16381g = f7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Rendering VAST ad...");
        }
        int size = this.f16381g.a().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        String strA = "";
        k7 k7VarA = null;
        o7 o7VarA = null;
        e7 e7VarA = null;
        d7 d7VarA = null;
        String strA2 = "";
        for (c8 c8Var : this.f16381g.a()) {
            c8 c8VarB = c8Var.b(n7.b(c8Var) ? "Wrapper" : "InLine");
            if (c8VarB != null) {
                c8 c8VarB2 = c8VarB.b("AdSystem");
                if (c8VarB2 != null) {
                    k7VarA = k7.a(c8VarB2, k7VarA, this.f16225a);
                }
                strA = n7.a(c8VarB, "AdTitle", strA);
                strA2 = n7.a(c8VarB, "Description", strA2);
                n7.a(c8VarB.a("Impression"), hashSet, this.f16381g, this.f16225a);
                c8 c8VarC = c8VarB.c("ViewableImpression");
                if (c8VarC != null) {
                    n7.a(c8VarC.a("Viewable"), hashSet, this.f16381g, this.f16225a);
                }
                c8 c8VarB3 = c8VarB.b("AdVerifications");
                if (c8VarB3 != null) {
                    d7VarA = d7.a(c8VarB3, d7VarA, this.f16381g, this.f16225a);
                }
                n7.a(c8VarB.a("Error"), hashSet2, this.f16381g, this.f16225a);
                c8 c8VarC2 = c8VarB.c("Creatives");
                if (c8VarC2 != null) {
                    for (c8 c8Var2 : c8VarC2.b()) {
                        c8 c8VarC3 = c8Var2.c("Linear");
                        if (c8VarC3 != null) {
                            o7VarA = o7.a(c8VarC3, o7VarA, this.f16381g, this.f16225a);
                        } else {
                            c8 c8VarB4 = c8Var2.b("CompanionAds");
                            if (c8VarB4 != null) {
                                c8 c8VarB5 = c8VarB4.b("Companion");
                                if (c8VarB5 != null) {
                                    e7VarA = e7.a(c8VarB5, e7VarA, this.f16381g, this.f16225a);
                                }
                            } else if (com.applovin.impl.sdk.o.a()) {
                                this.f16227c.b(this.f16226b, "Received and will skip rendering for an unidentified creative: " + c8Var2);
                            }
                        }
                    }
                }
            } else if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Did not find wrapper or inline response for node: " + c8Var);
            }
        }
        b7 b7VarA = new b7.b().a(this.f16225a).a(this.f16381g.b()).b(this.f16381g.e()).a(this.f16381g.c()).b(strA).a(strA2).a(k7VarA).a(o7VarA).a(e7VarA).a(d7VarA).b(hashSet).a(d7VarA).a(hashSet2).a();
        g7 g7VarC = n7.c(b7VarA);
        if (g7VarC != null) {
            n7.a(this.f16381g, this.f16382h, g7VarC, -6, this.f16225a);
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Finished rendering VAST ad: " + b7VarA);
        }
        b7VarA.getAdEventTracker().e();
        this.f16225a.q0().a((w4) new b5(b7VarA, this.f16225a, this.f16382h), r5.b.CACHING);
    }
}
