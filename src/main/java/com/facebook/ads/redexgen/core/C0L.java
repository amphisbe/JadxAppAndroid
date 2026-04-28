package com.facebook.ads.redexgen.core;

import android.util.AttributeSet;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0L, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0L extends AbstractViewOnTouchListenerC11390d implements InterfaceC2213ck {
    public static byte[] A07;
    public static String[] A08 = {"J7yX0QGw9CwhbXJlOgK1AZPNtt2UF0On", "oXMSY1TARkqssgt6s8jHvILUEU9", "ivvOLLZvAzFcQQYEM", "46hEJr0dkjUa2YxjnqHHZtVzHBYgDtfX", "qOyhICr4SrTKnx9gG6JsVKrXp45uLK", "kbgvhlczlSdLn8qANYfrfCagYhnCySOb", "Z6RoLzaVoBLmlhzvAeWOPUTl5laN13sF", "YB9cTMd7bVO"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public InterfaceC1991Xy A04;
    public boolean A05;
    public final C6F A06;

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 46);
            if (A08[0].charAt(21) != 'Z') {
                throw new RuntimeException();
            }
            A08[3] = "76s3uTgYoGqvxE8PFJZmOuk3NB8C1jhQ";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A07 = new byte[]{-68, -69, -99, -82, -76, -78, -112, -75, -82, -69, -76, -78, -79};
    }

    static {
        A03();
    }

    public C0L(C2249dL c2249dL) {
        super(c2249dL);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C6F(c2249dL, new C2210ch(), new C2209cg());
        A02();
    }

    public C0L(C2249dL c2249dL, AttributeSet attributeSet) {
        super(c2249dL, attributeSet);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C6F(c2249dL, new C2210ch(), new C2209cg());
        A02();
    }

    public C0L(C2249dL c2249dL, AttributeSet attributeSet, int i7) {
        super(c2249dL, attributeSet, i7);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C6F(c2249dL, new C2210ch(), new C2209cg());
        A02();
    }

    private int A00(int i7) {
        int i9 = this.A00 * 2;
        int measuredWidth = getMeasuredWidth();
        int spacing = getPaddingLeft();
        int i10 = (measuredWidth - spacing) - i9;
        int itemSize = getAdapter().A0B();
        int numFullItems = 0;
        int spacing2 = Integer.MAX_VALUE;
        while (spacing2 > i7) {
            numFullItems++;
            if (numFullItems >= itemSize) {
                return i7;
            }
            int spacing3 = numFullItems * i9;
            spacing2 = (int) ((i10 - spacing3) / (numFullItems + 0.333f));
        }
        return spacing2;
    }

    private void A02() {
        this.A06.A2C(0);
        setLayoutManager(this.A06);
        setSaveEnabled(false);
        setSnapDelegate(this);
        XP.A0I(this);
    }

    private void A04(int i7, int i9) {
        if (i7 == this.A03 && i9 == this.A02) {
            return;
        }
        this.A03 = i7;
        this.A02 = i9;
        if (A08[3].charAt(25) != 'B') {
            throw new RuntimeException();
        }
        A08[2] = "arB2ao";
        if (0 != 0) {
            throw new NullPointerException(A01(0, 13, 31));
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractViewOnTouchListenerC11390d
    public final void A20(int i7, boolean z3) {
        super.A20(i7, z3);
        A04(i7, 0);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2213ck
    public final int A8g(int i7) {
        int iAbs = Math.abs(i7);
        int scrollXAbs = ((AbstractViewOnTouchListenerC11390d) this).A06;
        if (iAbs <= scrollXAbs) {
            return 0;
        }
        int scrollXAbs2 = this.A01;
        if (scrollXAbs2 == 0) {
            return 1;
        }
        int scrollXAbs3 = this.A01;
        return 1 + (iAbs / scrollXAbs3);
    }

    public int getChildSpacing() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.C12966g, android.view.View
    public final void onMeasure(int i7, int i9) {
        int height;
        int itemSize;
        super.onMeasure(i7, i9);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.A05) {
            int i10 = (int) AbstractC1952Wl.A02;
            int verticalPadding = U7.A0F(getContext());
            height = (i10 * verticalPadding) + paddingTop;
        } else {
            int verticalPadding2 = getMeasuredWidth();
            height = Math.round(verticalPadding2 / 1.91f);
        }
        int verticalPadding3 = View.MeasureSpec.getMode(i9);
        switch (verticalPadding3) {
            case Integer.MIN_VALUE:
                int verticalPadding4 = View.MeasureSpec.getSize(i9);
                height = Math.min(verticalPadding4, height);
                break;
            case 1073741824:
                height = View.MeasureSpec.getSize(i9);
                break;
        }
        int height2 = height - paddingTop;
        if (this.A05) {
            int verticalPadding5 = C1986Xt.A09;
            itemSize = Math.min(verticalPadding5, height2);
        } else {
            itemSize = A00(height2);
        }
        int height3 = getMeasuredWidth();
        int verticalPadding6 = itemSize + paddingTop;
        setMeasuredDimension(height3, verticalPadding6);
        if (!this.A05) {
            int verticalPadding7 = this.A00;
            setChildWidth((verticalPadding7 * 2) + itemSize);
        }
    }

    @Override // com.facebook.ads.redexgen.core.C12966g
    public void setAdapter(QC qc2) {
        this.A06.A2J(qc2 == null ? -1 : qc2.hashCode());
        super.setAdapter(qc2);
    }

    public void setChildSpacing(int i7) {
        this.A00 = i7;
    }

    public void setChildWidth(int i7) {
        this.A01 = i7;
        int measuredWidth = getMeasuredWidth();
        int pageWidth = getPaddingLeft();
        int i9 = measuredWidth - pageWidth;
        int pageWidth2 = getPaddingRight();
        int i10 = i9 - pageWidth2;
        C6F c6f = this.A06;
        int pageWidth3 = this.A01;
        c6f.A2K((i10 - pageWidth3) / 2);
        C6F c6f2 = this.A06;
        int pageWidth4 = this.A01;
        c6f2.A2I(((double) pageWidth4) / ((double) measuredWidth));
    }

    public void setCurrentPosition(int i7) {
        A20(i7, false);
    }

    public void setOnPageChangedListener(InterfaceC1991Xy interfaceC1991Xy) {
        this.A04 = interfaceC1991Xy;
    }

    public void setShowTextInCarousel(boolean z3) {
        this.A05 = z3;
    }
}
