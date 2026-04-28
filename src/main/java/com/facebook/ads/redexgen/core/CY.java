package com.facebook.ads.redexgen.core;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CY implements InterfaceC2291e2 {
    public static byte[] A06;
    public ValueAnimator A00;
    public EnumC2290e1 A01 = EnumC2290e1.A04;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    static {
        A05();
    }

    public static String A04(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A06 = new byte[]{49, 32, 61, 49, 6, 42, 41, 42, 55};
    }

    public CY(View view, int i7, int i9, int i10) {
        this.A02 = i7;
        this.A05 = view;
        this.A04 = i9;
        this.A03 = i10;
    }

    private void A06(int i7, int i9) {
        this.A01 = i7 == this.A04 ? EnumC2290e1.A03 : EnumC2290e1.A05;
        this.A00 = ObjectAnimator.ofInt((TextView) this.A05, A04(0, 9, 85), i7, i9);
        this.A00.setEvaluator(new ArgbEvaluator());
        this.A00.setDuration(this.A02);
        this.A00.addListener(new C2297e8(this, i7, i9));
        this.A00.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(int i7, int i9, boolean z3) {
        if (z3) {
            A06(i7, i9);
        } else {
            ((TextView) this.A05).setTextColor(i9);
            this.A01 = i9 == this.A03 ? EnumC2290e1.A02 : EnumC2290e1.A04;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2291e2
    public final void A42(boolean z3, boolean z7) {
        int endColor = z7 ? this.A03 : this.A04;
        int startColor = z7 ? this.A04 : this.A03;
        A07(endColor, startColor, z3);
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
