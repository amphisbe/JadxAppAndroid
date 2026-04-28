package com.facebook.ads.internal.view;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.core.AbstractC1952Wl;
import com.facebook.ads.redexgen.core.AbstractC1979Xm;
import com.facebook.ads.redexgen.core.AbstractC2074aV;
import com.facebook.ads.redexgen.core.C1712My;
import com.facebook.ads.redexgen.core.C1892Ua;
import com.facebook.ads.redexgen.core.C1977Xk;
import com.facebook.ads.redexgen.core.C2215cm;
import com.facebook.ads.redexgen.core.C2249dL;
import com.facebook.ads.redexgen.core.InterfaceC1978Xl;
import com.facebook.ads.redexgen.core.InterfaceC1980Xn;
import com.facebook.ads.redexgen.core.KE;
import com.facebook.ads.redexgen.core.N9;
import com.facebook.ads.redexgen.core.NF;
import com.facebook.ads.redexgen.core.ViewOnClickListenerC1989Xw;
import com.facebook.ads.redexgen.core.XP;
import com.facebook.ads.redexgen.core.XX;
import com.facebook.ads.redexgen.core.YG;
import com.facebook.ads.redexgen.core.YO;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FullScreenAdToolbar extends AbstractC1979Xm {
    public static byte[] A0B;
    public static String[] A0C = {"bFTGQZCDUsZohbmTeIVqSIHEteTzH9ln", "yXw5A2C", "1AgOSkHO0Pb00RrFT9UOiqy", "TxDFqDHdXRoHKl2DTNxbpTLqI26RISWJ", "CWbWmw8OaNX6ff1fhEYiHQW6wjCjGro9", "znIzyGoGhCcdAsXYdQkLlPNG9alZ5sNL", "lf2qO9K", "XEgUxEHpppw1PxIgjlcxmDWHelwWu1Ow"};
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public C1977Xk A00;
    public InterfaceC1978Xl A01;
    public InterfaceC1978Xl A02;
    public YG A03;
    public boolean A04;
    public boolean A05;
    public final RelativeLayout A06;
    public final C1892Ua A07;
    public final InterfaceC1980Xn A08;
    public final YO A09;
    public final C2215cm A0A;

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 22);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {113, -102, -99, -95, -109, 78, 111, -110, -100, -81, -70, -71, -68, -66, 106, -117, -82, -71, -76, -76, -79, -89, -90, -73};
        if (A0C[5].charAt(20) != 'l') {
            throw new RuntimeException();
        }
        A0C[2] = "ATFpsL3dKIxr1CEZIKZeGPZ";
        A0B = bArr;
    }

    static {
        A03();
        A0D = (int) (AbstractC1952Wl.A02 * 10.0f);
        A0H = (int) (AbstractC1952Wl.A02 * 16.0f);
        A0F = A0H - A0D;
        A0G = (A0H * 2) - A0D;
        A0E = (int) (AbstractC1952Wl.A02 * 4.0f);
    }

    public FullScreenAdToolbar(C2249dL c2249dL, InterfaceC1980Xn interfaceC1980Xn, C1892Ua c1892Ua, int i7, int i9, boolean z3) {
        super(c2249dL);
        this.A01 = null;
        this.A04 = true;
        this.A05 = z3;
        this.A08 = interfaceC1980Xn;
        this.A07 = c1892Ua;
        setGravity(16);
        this.A09 = new YO(c2249dL, i7, z3);
        this.A09.setContentDescription(A02(0, 8, 24));
        this.A09.setActionClickListener(new ViewOnClickListenerC1989Xw(this));
        if (!this.A05) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(A0F, A0F, A0G, A0F);
            addView(this.A09, layoutParams);
            this.A06 = new RelativeLayout(c2249dL);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
            layoutParams2.weight = 1.0f;
            this.A0A = new C2215cm(c2249dL);
            XP.A0E(1006, this.A0A);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 17;
            this.A0A.setLayoutParams(layoutParams3);
            this.A06.addView(this.A0A);
            addView(this.A06, layoutParams2);
            if (i9 != -1) {
                A0D(c2249dL, i9);
                return;
            }
            return;
        }
        if (i9 != -1) {
            A0D(c2249dL, i9);
        }
        this.A06 = new RelativeLayout(c2249dL);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.A0A = new C2215cm(c2249dL);
        XP.A0E(1006, this.A0A);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 17;
        this.A0A.setLayoutParams(layoutParams5);
        this.A06.addView(this.A0A);
        addView(this.A06, layoutParams4);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.setMargins(0, A0H / 2, A0H / 2, A0H / 2);
        addView(this.A09, layoutParams6);
    }

    private void A04(View view, boolean z3) {
        if (view == null) {
            return;
        }
        view.setVisibility(z3 ? 0 : 8);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A06() {
        this.A09.A02();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A07() {
        if (this.A01 != null) {
            this.A02 = this.A01;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A08() {
        this.A01 = getToolbarListener();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A09(float f5, int i7) {
        this.A09.A03(f5, i7);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final void A0A(C1712My c1712My, boolean z3) {
        boolean z7 = this.A04;
        int iA05 = c1712My.A05(z7);
        this.A0A.A02(c1712My.A0B(z7), iA05);
        boolean z10 = this.A05;
        String strA02 = A02(8, 9, 52);
        if (!z10) {
            if (this.A00 != null) {
                this.A00.setIconColors(iA05);
                this.A00.setContentDescription(strA02);
            }
        } else if (this.A03 != null) {
            this.A03.setIconColors(iA05);
            this.A03.setContentDescription(strA02);
        }
        this.A09.A04(c1712My, z7, z3);
        if (z7) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1778384896, 0});
            gradientDrawable.setCornerRadius(0.0f);
            XP.A0Q(this, gradientDrawable);
            boolean fullScreenEnabled = this.A05;
            setReportingViewColor(!fullScreenEnabled ? this.A00 : this.A03);
            return;
        }
        XP.A0K(this, 0);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public final boolean A0B() {
        return this.A09.A05();
    }

    public final void A0C(N9 n92, String str, int i7) {
        this.A09.setInitialUnskippableSeconds(i7);
        if (this.A05) {
            if (this.A03 != null) {
                this.A03.setAdDetails(n92, str, this.A07, this.A08);
            }
        } else {
            if (this.A00 == null) {
                return;
            }
            this.A00.setAdDetails(n92, str, this.A07, this.A08);
        }
    }

    public final void A0D(C2249dL c2249dL, int i7) {
        if (this.A00 != null) {
            XP.A0H(this.A00);
            this.A00.removeAllViews();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (!this.A05) {
            this.A00 = new C1977Xk(c2249dL, i7);
            layoutParams.setMargins(0, A0H / 2, A0H / 2, A0H / 2);
            addView(this.A00, layoutParams);
        } else {
            this.A03 = new YG(c2249dL);
            layoutParams.setMargins(A0F, A0F, A0G, A0F);
            addView(this.A03, layoutParams);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public int getToolbarActionMode() {
        return this.A09.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public int getToolbarHeight() {
        return AbstractC1979Xm.A00;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public InterfaceC1978Xl getToolbarListener() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setAdReportingVisible(boolean z3) {
        A04(!this.A05 ? this.A00 : this.A03, z3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setCTAClickListener(View.OnClickListener onClickListener) {
        this.A0A.setOnClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setCTAClickListener(KE ke) {
        this.A0A.setOnClickListener(AbstractC2074aV.A03(ke, A02(17, 7, 47)));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setFullscreen(boolean z3) {
        this.A04 = z3;
    }

    public void setOnlyPageDetails(N9 n92) {
        if (n92 != null) {
            this.A0A.setPageDetails(n92);
        } else {
            this.A0A.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setPageDetails(N9 n92, String str, int i7, NF nf) {
        this.A09.setInitialUnskippableSeconds(i7);
        this.A0A.setPageDetails(n92);
        if (this.A05) {
            if (this.A03 != null) {
                this.A03.setAdDetails(n92, str, this.A07, this.A08);
            }
        } else {
            if (this.A00 == null) {
                return;
            }
            this.A00.setAdDetails(n92, str, this.A07, this.A08);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setPageDetailsVisible(boolean z3) {
        this.A06.removeAllViews();
        if (z3) {
            this.A06.addView(this.A0A);
        }
        this.A09.setToolbarMessageEnabled(!z3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgress(float f5) {
        this.A09.setProgress(f5);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgressClickListener(View.OnClickListener onClickListener) {
        this.A09.setProgressClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgressImage(XX xx) {
        this.A09.setProgressImage(xx);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgressImmediate(float f5) {
        this.A09.setProgressImmediate(f5);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setProgressSpinnerInvisible(boolean z3) {
        this.A09.setProgressSpinnerInvisible(z3);
    }

    private void setReportingViewColor(View view) {
        if (view != null) {
            XP.A0O(view, 0, -16777216, A0E);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setToolbarActionMessage(String str) {
        this.A09.setToolbarMessage(str);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setToolbarActionMode(int i7) {
        this.A09.setToolbarActionMode(i7);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1979Xm
    public void setToolbarListener(InterfaceC1978Xl interfaceC1978Xl) {
        this.A02 = interfaceC1978Xl;
    }
}
