package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2420g9 implements InterfaceC1775Pl {
    public static byte[] A01;
    public final /* synthetic */ C12966g A00;

    static {
        A01();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-26, 4, 15, 15, 8, 7, -61, 4, 23, 23, 4, 6, 11, -61, 18, 17, -61, 4, -61, 6, 11, 12, 15, 7, -61, 26, 11, 12, 6, 11, -61, 12, 22, -61, 17, 18, 23, -61, 7, 8, 23, 4, 6, 11, 8, 7, -35, -61, -53, -55, -44, -44, -51, -52, -120, -52, -51, -36, -55, -53, -48, -120, -41, -42, -120, -55, -42, -120, -55, -44, -38, -51, -55, -52, -31, -120, -52, -51, -36, -55, -53, -48, -51, -52, -120, -53, -48, -47, -44, -52, -120};
    }

    public C2420g9(C12966g c12966g) {
        this.A00 = c12966g;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final void A4C(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        AbstractC1796Qg abstractC1796QgA0F = C12966g.A0F(view);
        if (abstractC1796QgA0F != null) {
            if (abstractC1796QgA0F.A0i() || abstractC1796QgA0F.A0l()) {
                abstractC1796QgA0F.A0V();
            } else {
                throw new IllegalArgumentException(A00(0, 48, 91) + abstractC1796QgA0F + this.A00.A1J());
            }
        }
        this.A00.attachViewToParent(view, i7, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final void A5o(int i7) {
        AbstractC1796Qg abstractC1796QgA0F;
        View view = A79(i7);
        if (view != null && (abstractC1796QgA0F = C12966g.A0F(view)) != null) {
            if (!abstractC1796QgA0F.A0i() || abstractC1796QgA0F.A0l()) {
                abstractC1796QgA0F.A0Z(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 32) + abstractC1796QgA0F + this.A00.A1J());
            }
        }
        this.A00.detachViewFromParent(i7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final View A79(int i7) {
        return this.A00.getChildAt(i7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final int A7A() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final AbstractC1796Qg A7D(View view) {
        return C12966g.A0F(view);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final int A9z(View view) {
        return this.A00.indexOfChild(view);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final void ADA(View view) {
        AbstractC1796Qg abstractC1796QgA0F = C12966g.A0F(view);
        if (abstractC1796QgA0F != null) {
            abstractC1796QgA0F.A0D(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final void ADv(View view) {
        AbstractC1796Qg abstractC1796QgA0F = C12966g.A0F(view);
        if (abstractC1796QgA0F != null) {
            abstractC1796QgA0F.A0E(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final void AHg() {
        int iA7A = A7A();
        for (int i7 = 0; i7 < iA7A; i7++) {
            View viewA79 = A79(i7);
            this.A00.A1g(viewA79);
            viewA79.clearAnimation();
        }
        this.A00.removeAllViews();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final void AHm(int i7) {
        View childAt = this.A00.getChildAt(i7);
        if (childAt != null) {
            this.A00.A1g(childAt);
            childAt.clearAnimation();
        }
        this.A00.removeViewAt(i7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1775Pl
    public final void addView(View view, int i7) {
        this.A00.addView(view, i7);
        this.A00.A1f(view);
    }
}
