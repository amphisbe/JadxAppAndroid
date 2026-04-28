package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1445Cp implements InterfaceC2291e2 {
    public TransitionDrawable A00;
    public TransitionDrawable A01;
    public final int A03;
    public final Drawable A04;
    public final Drawable A05;
    public final View A07;
    public final Handler A06 = new Handler();
    public EnumC2290e1 A02 = EnumC2290e1.A04;

    public C1445Cp(View view, int i7, Drawable drawable, Drawable drawable2) {
        this.A03 = i7;
        this.A07 = view;
        this.A05 = drawable;
        this.A04 = drawable2;
        this.A01 = new TransitionDrawable(new Drawable[]{drawable, drawable2});
        this.A01.setCrossFadeEnabled(true);
        this.A00 = new TransitionDrawable(new Drawable[]{drawable2, drawable});
        this.A00.setCrossFadeEnabled(true);
        XP.A0Q(this.A07, this.A01);
    }

    private void A04(boolean z3) {
        this.A06.removeCallbacksAndMessages(null);
        if (z3) {
            this.A02 = EnumC2290e1.A05;
            XP.A0Q(this.A07, this.A00);
            this.A00.startTransition(this.A03);
            this.A06.postDelayed(new C1446Cq(this), this.A03);
            return;
        }
        XP.A0Q(this.A07, this.A05);
        this.A02 = EnumC2290e1.A04;
    }

    private void A05(boolean z3) {
        this.A06.removeCallbacksAndMessages(null);
        if (z3) {
            this.A02 = EnumC2290e1.A03;
            XP.A0Q(this.A07, this.A01);
            this.A01.startTransition(this.A03);
            this.A06.postDelayed(new C1449Ct(this), this.A03);
            return;
        }
        XP.A0Q(this.A07, this.A04);
        this.A02 = EnumC2290e1.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final void A42(boolean z3, boolean z7) {
        if (z7) {
            A04(z3);
        } else {
            A05(z3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final EnumC2290e1 A93() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final void cancel() {
        EnumC2290e1 enumC2290e1;
        this.A06.removeCallbacksAndMessages(null);
        this.A01.resetTransition();
        this.A00.resetTransition();
        if (this.A02 == EnumC2290e1.A03) {
            enumC2290e1 = EnumC2290e1.A04;
        } else {
            enumC2290e1 = EnumC2290e1.A02;
        }
        this.A02 = enumC2290e1;
    }
}
