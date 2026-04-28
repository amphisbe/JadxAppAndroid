package com.kwai.network.a;

import android.os.SystemClock;
import com.kwai.network.feature.interstitial.kwai.KwaiInterstitialFragment;
import com.kwai.network.framework.adCommon.view.DefaultEmptyView;
import k8.InterfaceC3785a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t3 extends u3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public tl f23289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f23290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23291e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(KwaiInterstitialFragment view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.kwai.network.a.op, com.kwai.network.a.pp
    public void a() {
        this.f23290d = SystemClock.elapsedRealtime();
    }

    @Override // com.kwai.network.a.op, com.kwai.network.a.pp
    public void c() {
        tl tlVar = this.f23289c;
        if (tlVar != null) {
            tlVar.c();
        }
        if (this.f23290d > 0) {
            this.f23291e = (SystemClock.elapsedRealtime() - this.f23290d) + this.f23291e;
            this.f23290d = 0L;
        }
    }

    @Override // com.kwai.network.a.op, com.kwai.network.a.pp
    public void d() {
        tl tlVar = this.f23289c;
        if (tlVar != null) {
            tlVar.b();
        }
        if (this.f23290d <= 0) {
            this.f23290d = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.kwai.network.a.op, com.kwai.network.a.pp
    public void f() {
        InterfaceC3785a interfaceC3785aH;
        tl tlVar = this.f23289c;
        if (tlVar != null) {
            tlVar.a();
        }
        w3 w3Var = (w3) this.f22958a;
        if (w3Var != null && (interfaceC3785aH = w3Var.h()) != null) {
            interfaceC3785aH.onAdClose();
        }
        super.f();
    }

    @Override // com.kwai.network.a.u3
    public String g() {
        w3 w3Var = (w3) this.f22958a;
        if (w3Var != null) {
            return w3Var.d();
        }
        return null;
    }

    @Override // com.kwai.network.a.u3
    public void a(int i7, String str) {
        InterfaceC3785a interfaceC3785aH;
        b3 b3VarG;
        g4 g4Var = g4.f22139a;
        w3 w3Var = (w3) this.f22958a;
        String str2 = null;
        g4Var.a(w3Var != null ? w3Var.d() : null, str);
        v3 v3Var = (v3) this.f22959b;
        if (v3Var != null) {
            KwaiInterstitialFragment kwaiInterstitialFragment = (KwaiInterstitialFragment) v3Var;
            g4Var.b(kwaiInterstitialFragment.c().g(), "showNoDataView");
            DefaultEmptyView defaultEmptyView = kwaiInterstitialFragment.f23938F;
            if (defaultEmptyView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interstitialEmptyView");
            }
            defaultEmptyView.setVisibility(0);
        }
        i4 i4Var = i4.f22338a;
        w3 w3Var2 = (w3) this.f22958a;
        String strD = w3Var2 != null ? w3Var2.d() : null;
        w3 w3Var3 = (w3) this.f22958a;
        Long lValueOf = w3Var3 != null ? Long.valueOf(w3Var3.c()) : null;
        w3 w3Var4 = (w3) this.f22958a;
        if (w3Var4 != null && (b3VarG = w3Var4.g()) != null) {
            str2 = b3VarG.f21770i;
        }
        i4Var.a(strD, lValueOf, str2, false, str);
        w3 w3Var5 = (w3) this.f22958a;
        if (w3Var5 == null || (interfaceC3785aH = w3Var5.h()) == null) {
            return;
        }
        interfaceC3785aH.onAdShowFailed(m5.a(i7, str));
    }
}
