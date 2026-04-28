package com.bytedance.adsdk.ugeno.JEb.ys;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.pc;
import com.bytedance.adsdk.ugeno.qQ.CjQ;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends FrameLayout {
    private pc CjQ;
    private LinearLayout HFI;
    private double JXf;
    private float ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f17210pc;
    private Context qQ;
    private LinearLayout ys;

    public ZAy(Context context) {
        super(context);
        this.qQ = context;
        this.ys = new LinearLayout(context);
        this.HFI = new LinearLayout(context);
        this.ys.setOrientation(0);
        this.ys.setGravity(8388611);
        this.HFI.setOrientation(0);
        this.HFI.setGravity(8388611);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.ZAy, (int) this.ed);
        float f5 = this.f17210pc;
        layoutParams.leftMargin = (int) f5;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f5;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public void ZAy(double d9, int i7, int i9, float f5, int i10) {
        removeAllViews();
        this.ys.removeAllViews();
        this.HFI.removeAllViews();
        this.ZAy = (int) CjQ.ZAy(this.qQ, f5);
        this.ed = (int) CjQ.ZAy(this.qQ, f5);
        this.JXf = d9;
        this.f17210pc = i10;
        for (int i11 = 0; i11 < 5; i11++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(com.bytedance.adsdk.ugeno.qQ.pc.ed(this.qQ, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i7, PorterDuff.Mode.SRC_IN);
            this.HFI.addView(starImageView);
        }
        for (int i12 = 0; i12 < 5; i12++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(com.bytedance.adsdk.ugeno.qQ.pc.ed(this.qQ, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i9);
            this.ys.addView(starImageView2);
        }
        addView(this.ys);
        addView(this.HFI);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pc pcVar = this.CjQ;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pc pcVar = this.CjQ;
        if (pcVar != null) {
            pcVar.CjQ();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        pc pcVar = this.CjQ;
        if (pcVar != null) {
            pcVar.ZAy(i7, i9, i10, i11);
        }
        super.onLayout(z3, i7, i9, i10, i11);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        pc pcVar = this.CjQ;
        if (pcVar != null) {
            pcVar.ZAy(i7, i9);
        }
        super.onMeasure(i7, i9);
        this.ys.measure(i7, i9);
        double dFloor = Math.floor(this.JXf);
        float f5 = this.f17210pc;
        float f10 = this.ZAy;
        this.HFI.measure(View.MeasureSpec.makeMeasureSpec((int) (((this.JXf - dFloor) * ((double) f10)) + (((double) (f5 + f5 + f10)) * dFloor) + ((double) f5)), 1073741824), View.MeasureSpec.makeMeasureSpec(this.ys.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        pc pcVar = this.CjQ;
        if (pcVar != null) {
            pcVar.ed(i7, i9, i10, i11);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
    }

    public void ZAy(pc pcVar) {
        this.CjQ = pcVar;
    }
}
