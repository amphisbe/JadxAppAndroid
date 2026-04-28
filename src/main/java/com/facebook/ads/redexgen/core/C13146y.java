package com.facebook.ads.redexgen.core;

import com.facebook.ads.CacheFlag;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C13146y extends AbstractC2495hQ {
    public C13146y(C2249dL c2249dL, NT nt) {
        super(c2249dL, nt);
    }

    private C2493hO A00(Runnable runnable) {
        return new C2493hO(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2495hQ
    public final AbstractC1702Mo A0I() {
        C2550iS successfullyLoadedAdapter = (C2550iS) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2495hQ
    public final void A0P() {
        C2550iS interstitialAdapter = (C2550iS) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2495hQ
    public final void A0R(MP mp, TE te, TC tc2, NU nu) {
        C2550iS c2550iS = (C2550iS) mp;
        C2494hP c2494hP = new C2494hP(this, nu, c2550iS);
        A0H().postDelayed(c2494hP, te.A05().A05());
        EnumSet<CacheFlag> enumSet = this.A08.A0B;
        if (enumSet == null) {
            enumSet = CacheFlag.ALL;
        }
        c2550iS.A0A(this.A0B, A00(c2494hP), nu, enumSet, this.A08.A04, this.A08.A05, this.A08.A02);
    }
}
