package com.facebook.ads.redexgen.core;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1444Co implements InterfaceC2291e2 {
    public int A00;
    public ValueAnimator A01;
    public EnumC2290e1 A02 = EnumC2290e1.A04;
    public final int A03;
    public final int A04;
    public final View A05;

    public C1444Co(View view, int i7, int i9, int i10) {
        this.A05 = view;
        this.A03 = i7;
        this.A00 = i9;
        this.A04 = i10;
    }

    private ValueAnimator A00(int i7, int i9, View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i9);
        valueAnimatorOfInt.setDuration(this.A03);
        valueAnimatorOfInt.addUpdateListener(new C2294e5(this, view));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(boolean z3) {
        if (z3) {
            this.A02 = EnumC2290e1.A05;
            this.A01 = A00(this.A00, this.A04, this.A05);
            this.A01.addListener(new C2293e4(this));
            this.A01.start();
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.A05.getLayoutParams();
        layoutParams.height = this.A04;
        this.A05.setLayoutParams(layoutParams);
        XP.A0F(this.A05);
        this.A02 = EnumC2290e1.A04;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(boolean z3) {
        XP.A0J(this.A05);
        if (z3) {
            this.A02 = EnumC2290e1.A03;
            this.A01 = A00(this.A04, this.A00, this.A05);
            this.A01.addListener(new C2292e3(this));
            this.A01.start();
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.A05.getLayoutParams();
        layoutParams.height = this.A00;
        this.A05.setLayoutParams(layoutParams);
        this.A02 = EnumC2290e1.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final void A42(boolean z3, boolean z7) {
        if (z7) {
            A07(z3);
        } else {
            A08(z3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final EnumC2290e1 A93() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final void cancel() {
        if (this.A01 != null) {
            this.A01.cancel();
        }
    }
}
