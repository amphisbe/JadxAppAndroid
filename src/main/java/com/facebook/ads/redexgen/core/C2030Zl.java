package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2030Zl extends FrameLayout {
    public int A00;
    public int A01;
    public final ImageView A02;
    public final ImageView A03;

    public C2030Zl(C2249dL c2249dL) {
        super(c2249dL);
        this.A03 = new ImageView(c2249dL);
        this.A02 = new ImageView(c2249dL);
        A00();
    }

    public C2030Zl(C2249dL c2249dL, AttributeSet attributeSet) {
        super(c2249dL, attributeSet);
        this.A03 = new ImageView(c2249dL, attributeSet);
        this.A02 = new ImageView(c2249dL, attributeSet);
        A00();
    }

    public C2030Zl(C2249dL c2249dL, AttributeSet attributeSet, int i7) {
        super(c2249dL, attributeSet, i7);
        this.A03 = new ImageView(c2249dL, attributeSet, i7);
        this.A02 = new ImageView(c2249dL, attributeSet, i7);
        A00();
    }

    public C2030Zl(C2249dL c2249dL, AttributeSet attributeSet, int i7, int i9) {
        super(c2249dL, attributeSet, i7, i9);
        this.A03 = new ImageView(c2249dL, attributeSet, i7, i9);
        this.A02 = new ImageView(c2249dL, attributeSet, i7, i9);
        A00();
    }

    private void A00() {
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
        addView(this.A03, new FrameLayout.LayoutParams(-2, -2));
        EnumC1957Wq.A04(this.A03, EnumC1957Wq.A0B);
        setId(XP.A00());
    }

    public ImageView getBodyImageView() {
        return this.A03;
    }

    public int getImageHeight() {
        return this.A00;
    }

    public int getImageWidth() {
        return this.A01;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        if (this.A01 <= 0 || this.A00 <= 0) {
            super.onLayout(z3, i7, i9, i10, i11);
            return;
        }
        int i12 = i10 - i7;
        int i13 = i11 - i9;
        float fMin = Math.min(i12 / this.A01, i13 / this.A00);
        int i14 = (int) (this.A01 * fMin);
        int i15 = (int) (this.A00 * fMin);
        this.A02.layout(i7, i9, i10, i11);
        int blurBorderViewHeight = (i12 / 2) + i7;
        int blurBorderViewWidth = (i13 / 2) + i9;
        this.A03.layout(blurBorderViewHeight - (i14 / 2), blurBorderViewWidth - (i15 / 2), (i14 / 2) + blurBorderViewHeight, blurBorderViewWidth + (i15 / 2));
        this.A02.setVisibility(0);
    }

    public void setImage(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap2 != null) {
            XP.A0Q(this.A02, new BitmapDrawable(getContext().getResources(), bitmap2));
        } else {
            XP.A0K(this.A02, 0);
        }
        if (bitmap != null) {
            this.A01 = bitmap.getWidth();
            this.A00 = bitmap.getHeight();
            this.A03.setImageBitmap(Bitmap.createBitmap(bitmap));
            return;
        }
        this.A03.setImageDrawable(null);
    }
}
