package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6F extends C2429gI {
    public static String[] A08 = {"3Z4oVcBXIxTGfHDkJENHcNR3oKWZn0O4", "rFv82zPhlr6ageKpcxYW53i7WQEhI", "2tYR0SC80tVMegpE61nD", "NxUbiyfiYIyXyrFLuBvPtjT94e88s", "0hjSAQsR9gnR7LOOW", "3YJcpQnZmcsLDiaVOnEQeEpmcgGPkAOH", "Bqc2ZUTwiywYobMvaWapE1roD64Q2E5u", "7wlgBc9wtLyqXjV7RP"};
    public float A00;
    public int A01;
    public int A02;
    public C6G A03;
    public int[] A04;
    public final C2249dL A05;
    public final C2209cg A06;
    public final C2210ch A07;

    public C6F(C2249dL c2249dL, C2210ch c2210ch, C2209cg c2209cg) {
        super(c2249dL);
        this.A02 = 0;
        this.A00 = 50.0f;
        this.A05 = c2249dL;
        this.A07 = c2210ch;
        this.A06 = c2209cg;
        this.A01 = -1;
        this.A03 = new C6G(this, this.A05);
    }

    @Override // com.facebook.ads.redexgen.core.QO
    public final void A1L(QW qw, C1793Qd c1793Qd, int i7, int widthMode) {
        int[] iArrA02;
        int mode = View.MeasureSpec.getMode(i7);
        int mode2 = View.MeasureSpec.getMode(widthMode);
        if ((mode == 1073741824 && A28() == 1) || (mode2 == 1073741824 && A28() == 0)) {
            super.A1L(qw, c1793Qd, i7, widthMode);
            return;
        }
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(widthMode);
        if (this.A06.A01(this.A01)) {
            iArrA02 = this.A06.A02(this.A01);
        } else {
            iArrA02 = new int[]{0, 0};
            if (c1793Qd.A03() >= 1) {
                int i9 = A0Y() > 0 ? 1 : A0Y();
                for (int heightMode = 0; heightMode < i9; heightMode++) {
                    View viewA1o = A1o(heightMode);
                    if (viewA1o == null) {
                        break;
                    }
                    this.A04 = this.A07.A00(viewA1o, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    if (A28() == 0) {
                        iArrA02[0] = iArrA02[0] + this.A04[0];
                        if (heightMode == 0) {
                            iArrA02[1] = this.A04[1] + A0i() + A0f();
                        }
                    } else {
                        iArrA02[1] = iArrA02[1] + this.A04[1];
                        if (heightMode == 0) {
                            iArrA02[0] = this.A04[0] + A0g() + A0h();
                        }
                    }
                }
                int i10 = this.A01;
                String[] strArr = A08;
                if (strArr[1].length() != strArr[3].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A08;
                strArr2[0] = "c7gaApi93PYPuTyj4vut3Dl9rZW6DyZw";
                strArr2[7] = "eCokdcVdwhThfuMVf9";
                if (i10 != -1) {
                    this.A06.A00(this.A01, iArrA02);
                }
            }
        }
        if (mode == 1073741824) {
            iArrA02[0] = size;
        }
        if (mode2 == 1073741824) {
            iArrA02[1] = size2;
        }
        A15(iArrA02[0], iArrA02[1]);
    }

    @Override // com.facebook.ads.redexgen.core.C2429gI, com.facebook.ads.redexgen.core.QO
    public final void A1r(int i7) {
        A2D(i7, this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.C2429gI, com.facebook.ads.redexgen.core.QO
    public final void A1z(C12966g c12966g, C1793Qd c1793Qd, int i7) {
        this.A03.A0A(i7);
        A1N(this.A03);
    }

    public final void A2I(double d9) {
        if (d9 <= 0.0d) {
            d9 = 1.0d;
        }
        this.A00 = (float) (50.0d / d9);
        this.A03 = new C6G(this, this.A05);
    }

    public final void A2J(int i7) {
        this.A01 = i7;
    }

    public final void A2K(int i7) {
        this.A02 = i7;
    }
}
