package com.facebook.ads.redexgen.core;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CU implements InterfaceC2291e2 {
    public ValueAnimator A00;
    public EnumC2290e1 A01 = EnumC2290e1.A04;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    public CU(View view, int i7, int i9, int i10) {
        this.A05 = view;
        this.A02 = i7;
        this.A04 = i9;
        this.A03 = i10;
    }

    private ValueAnimator A00(View view, int i7, int i9) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i9);
        valueAnimatorOfInt.setDuration(this.A02);
        valueAnimatorOfInt.addUpdateListener(new C2300eB(this, view));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (this.A00 != null) {
            this.A00.removeAllListeners();
            this.A00 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(boolean z3) {
        if (z3) {
            this.A01 = EnumC2290e1.A05;
            this.A00 = A00(this.A05, this.A03, this.A04);
            this.A00.addListener(new C2299eA(this));
            this.A00.start();
            return;
        }
        this.A05.setTranslationY(this.A04);
        XP.A0F(this.A05);
        this.A01 = EnumC2290e1.A04;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(boolean z3) {
        XP.A0J(this.A05);
        if (z3) {
            this.A01 = EnumC2290e1.A03;
            this.A00 = A00(this.A05, this.A04, this.A03);
            this.A00.addListener(new C2298e9(this));
            this.A00.start();
            return;
        }
        this.A05.setTranslationY(this.A03);
        this.A01 = EnumC2290e1.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final void A42(boolean z3, boolean z7) {
        if (z7) {
            A08(z3);
        } else {
            A09(z3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final EnumC2290e1 A93() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final void cancel() {
        if (this.A00 != null) {
            this.A00.cancel();
        }
    }
}
