package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1749Ol {
    public static String[] A05 = {"HMLUAMeWTnTdrFyTRCB7w3ZhJ", "1Aun6", "yTavC3hBHsVyJRra79jdVUTW7IEAkuRz", "tJ693OcumSOXrVCtzwSe90nGcRRSjuPr", "DrEyERnZlKSQp8AkPycUbQNlm94xmy5e", "2BUIq1m7obUXC577xarT453dfNaADk5N", "yJUqjpNvvORIKjYa1o1Wy5wtSjtgR6zYd", "0hzYa3ofwknJpPrn6YTjRWoRNT8nV8gu"};
    public ViewParent A00;
    public ViewParent A01;
    public boolean A02;
    public int[] A03;
    public final View A04;

    public C1749Ol(View view) {
        this.A04 = view;
    }

    private ViewParent A00(int i7) {
        switch (i7) {
            case 0:
                return this.A01;
            case 1:
                return this.A00;
            default:
                return null;
        }
    }

    private void A01(int i7, ViewParent viewParent) {
        switch (i7) {
            case 0:
                this.A01 = viewParent;
                break;
            case 1:
                this.A00 = viewParent;
                break;
        }
    }

    public final void A02() {
        A03(0);
    }

    public final void A03(int i7) {
        ViewParent viewParentA00 = A00(i7);
        if (viewParentA00 != null) {
            PJ.A02(viewParentA00, this.A04, i7);
            A01(i7, null);
        }
    }

    public final void A04(boolean z3) {
        if (this.A02) {
            View view = this.A04;
            if (A05[0].length() != 25) {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[2] = "sPOLp35TsNHusY6V5G0bvTSrJPIVSPnr";
            strArr[7] = "EPAyi3E2WcCopkomgXFhWqOsQM7C57d6";
            P3.A08(view);
        }
        this.A02 = z3;
    }

    public final boolean A05() {
        return A09(0);
    }

    public final boolean A06() {
        return this.A02;
    }

    public final boolean A07(float f5, float f10) {
        ViewParent viewParentA00;
        if (!A06() || (viewParentA00 = A00(0)) == null) {
            return false;
        }
        return PJ.A06(viewParentA00, this.A04, f5, f10);
    }

    public final boolean A08(float f5, float f10, boolean z3) {
        ViewParent viewParentA00;
        if (!A06() || (viewParentA00 = A00(0)) == null) {
            return false;
        }
        return PJ.A07(viewParentA00, this.A04, f5, f10, z3);
    }

    public final boolean A09(int i7) {
        return A00(i7) != null;
    }

    public final boolean A0A(int i7) {
        return A0B(i7, 0);
    }

    public final boolean A0B(int i7, int i9) {
        if (A09(i9)) {
            return true;
        }
        if (A06()) {
            View view = this.A04;
            for (ViewParent parent = this.A04.getParent(); parent != null; parent = parent.getParent()) {
                if (PJ.A08(parent, view, this.A04, i7, i9)) {
                    A01(i9, parent);
                    PJ.A05(parent, view, this.A04, i7, i9);
                    return true;
                }
                boolean z3 = parent instanceof View;
                if (A05[1].length() != 5) {
                    throw new RuntimeException();
                }
                A05[0] = "7BAbpT06x25B1B2yqAUEO7iBu";
                if (z3) {
                    view = (View) parent;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean A0C(int i7, int i9, int i10, int i11, int[] iArr) {
        return A0D(i7, i9, i10, i11, iArr, 0);
    }

    public final boolean A0D(int i7, int i9, int startX, int startY, int[] iArr, int i10) {
        ViewParent viewParentA00;
        if (!A06() || (viewParentA00 = A00(i10)) == null) {
            return false;
        }
        if (i7 != 0 || i9 != 0 || startX != 0 || startY != 0) {
            int i11 = 0;
            int startY2 = 0;
            if (iArr != null) {
                this.A04.getLocationInWindow(iArr);
                i11 = iArr[0];
                startY2 = iArr[1];
            }
            View view = this.A04;
            String[] strArr = A05;
            if (strArr[3].charAt(11) != strArr[5].charAt(11)) {
                throw new RuntimeException();
            }
            A05[0] = "CJefiU87NJ7XNqmbcPXjJdErx";
            PJ.A03(viewParentA00, view, i7, i9, startX, startY, i10);
            if (iArr != null) {
                this.A04.getLocationInWindow(iArr);
                iArr[0] = iArr[0] - i11;
                iArr[1] = iArr[1] - startY2;
            }
            return true;
        }
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        return false;
    }

    public final boolean A0E(int i7, int i9, int[] iArr, int[] iArr2) {
        return A0F(i7, i9, iArr, iArr2, 0);
    }

    public final boolean A0F(int startX, int startY, int[] iArr, int[] iArr2, int i7) {
        ViewParent parent;
        int[] consumed = iArr;
        if (!A06() || (parent = A00(i7)) == null) {
            return false;
        }
        if (startX != 0 || startY != 0) {
            int i9 = 0;
            int i10 = 0;
            if (iArr2 != null) {
                this.A04.getLocationInWindow(iArr2);
                i9 = iArr2[0];
                i10 = iArr2[1];
            }
            if (consumed == null) {
                int[] iArr3 = this.A03;
                String[] strArr = A05;
                if (strArr[4].length() == strArr[6].length()) {
                    throw new RuntimeException();
                }
                A05[0] = "EXwhuqfa8PSenPC96DfC6aE38";
                if (iArr3 == null) {
                    this.A03 = new int[2];
                }
                consumed = this.A03;
            }
            consumed[0] = 0;
            consumed[1] = 0;
            PJ.A04(parent, this.A04, startX, startY, consumed, i7);
            if (iArr2 != null) {
                this.A04.getLocationInWindow(iArr2);
                iArr2[0] = iArr2[0] - i9;
                iArr2[1] = iArr2[1] - i10;
            }
            return (consumed[0] == 0 && consumed[1] == 0) ? false : true;
        }
        if (iArr2 != null) {
            iArr2[0] = 0;
            iArr2[1] = 0;
        }
        return false;
    }
}
