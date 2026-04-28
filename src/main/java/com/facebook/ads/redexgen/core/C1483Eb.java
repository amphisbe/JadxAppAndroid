package com.facebook.ads.redexgen.core;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1483Eb extends QC<EZ> {
    public final int A00;
    public final C2249dL A01;
    public final KE A02;
    public final List<String> A03;

    public C1483Eb(C2249dL c2249dL, List<String> screenshotUrls, int i7, KE ke) {
        this.A03 = screenshotUrls;
        this.A00 = i7;
        this.A01 = c2249dL;
        this.A02 = ke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final EZ A0F(ViewGroup viewGroup, int i7) {
        C1482Ea c1482Ea = new C1482Ea(this.A01);
        if (U7.A1C(this.A01)) {
            c1482Ea.setOnClickListener(new ViewOnClickListenerC2245dH(this));
        }
        return new EZ(c1482Ea);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0K(EZ ez, int i7) {
        String str = this.A03.get(i7);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int startSpacing = this.A00 * 4;
        if (i7 != 0) {
            startSpacing = this.A00;
        }
        marginLayoutParams.setMargins(startSpacing, 0, i7 >= A0B() + (-1) ? this.A00 * 4 : this.A00, 0);
        ez.A0p().setLayoutParams(marginLayoutParams);
        ez.A0p().A00(str);
    }

    @Override // com.facebook.ads.redexgen.core.QC
    public final int A0B() {
        return this.A03.size();
    }
}
