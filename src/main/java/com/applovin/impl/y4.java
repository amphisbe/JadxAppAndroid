package com.applovin.impl;

import android.app.Activity;
import android.text.TextUtils;
import com.applovin.impl.r5;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class y4 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f16379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Activity f16380h;

    public y4(List list, Activity activity, com.applovin.impl.sdk.k kVar) {
        super("TaskAutoInitAdapters", kVar, true);
        this.f16379g = list;
        this.f16380h = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(a3 a3Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Auto-initing adapter: " + a3Var);
        }
        this.f16225a.S().a(a3Var, this.f16380h);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f16379g.size() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVar = this.f16227c;
                String str = this.f16226b;
                StringBuilder sb2 = new StringBuilder("Auto-initing ");
                sb2.append(this.f16379g.size());
                sb2.append(" adapters");
                sb2.append(this.f16225a.s0().c() ? " in test mode" : "");
                sb2.append("...");
                oVar.a(str, sb2.toString());
            }
            if (TextUtils.isEmpty(this.f16225a.V())) {
                this.f16225a.P0();
            } else if (!this.f16225a.G0()) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.f16225a.V());
            }
            if (this.f16380h == null) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            for (a3 a3Var : this.f16379g) {
                if (a3Var.s()) {
                    this.f16225a.q0().a(new E(23, this, a3Var), r5.b.MEDIATION);
                } else {
                    this.f16225a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f16225a.O().a(this.f16226b, "Skipping eager auto-init for adapter " + a3Var);
                    }
                }
            }
        }
    }
}
