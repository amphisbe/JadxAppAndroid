package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1731Nr extends AbstractC1979Xm {
    public static byte[] A03;
    public C2249dL A00;
    public InterfaceC1978Xl A01;
    public final YQ A02;

    static {
        A05();
    }

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{-75, -34, -31, -27, -41, -110, -77, -42};
    }

    public C1731Nr(C2249dL c2249dL, InterfaceC1980Xn interfaceC1980Xn, C1892Ua c1892Ua, int i7) {
        super(c2249dL);
        this.A00 = c2249dL;
        setGravity(16);
        A04();
        this.A02 = new YQ(this.A00, i7);
        A03();
    }

    private void A03() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.A02.setContentDescription(A02(0, 8, 39));
        this.A02.setActionClickListener(new ViewOnClickListenerC1990Xx(this));
        addView(this.A02, layoutParams);
    }

    private void A04() {
        View view = new View(this.A00);
        view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        addView(view);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A06() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A07() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A08() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A09(float f5, int i7) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A0A(C1712My c1712My, boolean z3) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final boolean A0B() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public int getToolbarActionMode() {
        return this.A02.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public int getToolbarHeight() {
        return AbstractC1979Xm.A01;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public InterfaceC1978Xl getToolbarListener() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setAdReportingVisible(boolean z3) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setCTAClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setCTAClickListener(KE ke) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setFullscreen(boolean z3) {
    }

    public void setInitialUnskippableSeconds(int i7) {
        this.A02.setInitialUnskippableSeconds(i7);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setPageDetails(N9 n92, String str, int i7, NF nf) {
        this.A02.setInitialUnskippableSeconds(i7);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setPageDetailsVisible(boolean z3) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgress(float f5) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgressClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgressImage(XX xx) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgressImmediate(float f5) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgressSpinnerInvisible(boolean z3) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setToolbarActionMessage(String str) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setToolbarActionMode(int i7) {
        this.A02.setToolbarActionMode(i7);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setToolbarListener(InterfaceC1978Xl interfaceC1978Xl) {
        this.A01 = interfaceC1978Xl;
    }
}
