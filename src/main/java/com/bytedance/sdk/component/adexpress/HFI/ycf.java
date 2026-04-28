package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class ycf extends FrameLayout {
    private static final int JEb = (com.bytedance.sdk.component.adexpress.dynamic.ys.par.ed("", 0.0f, true)[1] / 2) + 1;
    private static final int cMH = (com.bytedance.sdk.component.adexpress.dynamic.ys.par.ed("", 0.0f, true)[1] / 2) + 3;
    private float CjQ;
    private Drawable HFI;
    private float JXf;
    LinearLayout ZAy;
    LinearLayout ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18179pc;
    private double qQ;
    private Drawable ys;

    public ycf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ZAy = new LinearLayout(getContext());
        this.ed = new LinearLayout(getContext());
        this.ZAy.setOrientation(0);
        this.ZAy.setGravity(8388611);
        this.ed.setOrientation(0);
        this.ed.setGravity(8388611);
        this.ys = com.bytedance.sdk.component.utils.hjQ.JXf(context, "tt_star_thick");
        this.HFI = com.bytedance.sdk.component.utils.hjQ.JXf(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.JXf, (int) this.f18179pc));
        imageView.setPadding(1, JEb, 1, cMH);
        return imageView;
    }

    public void ZAy(double d9, int i7, int i9, int i10) {
        float f5 = i9;
        this.JXf = (int) com.bytedance.sdk.component.adexpress.pc.qQ.JXf(getContext(), f5);
        this.f18179pc = (int) com.bytedance.sdk.component.adexpress.pc.qQ.JXf(getContext(), f5);
        this.qQ = d9;
        this.CjQ = i10;
        removeAllViews();
        for (int i11 = 0; i11 < 5; i11++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i7, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.ed.addView(starImageView);
        }
        for (int i12 = 0; i12 < 5; i12++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.ZAy.addView(starImageView2);
        }
        addView(this.ZAy);
        addView(this.ed);
        requestLayout();
    }

    public Drawable getStarEmptyDrawable() {
        return this.ys;
    }

    public Drawable getStarFillDrawable() {
        return this.HFI;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        this.ZAy.measure(i7, i9);
        double d9 = this.qQ;
        float f5 = this.JXf;
        this.ed.measure(View.MeasureSpec.makeMeasureSpec((int) (((d9 - ((double) ((int) d9))) * ((double) (f5 - 2.0f))) + ((double) ((((int) d9) * f5) + 1.0f))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.ZAy.getMeasuredHeight(), 1073741824));
        if (this.CjQ > 0.0f) {
            this.ZAy.setPadding(0, ((int) (r7.getMeasuredHeight() - this.CjQ)) / 2, 0, 0);
            this.ed.setPadding(0, ((int) (this.ZAy.getMeasuredHeight() - this.CjQ)) / 2, 0, 0);
        }
    }
}
