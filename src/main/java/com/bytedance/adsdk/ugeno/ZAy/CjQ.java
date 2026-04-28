package com.bytedance.adsdk.ugeno.ZAy;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class CjQ implements qQ {
    private float HFI;
    private float JXf;
    private View ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f17211pc;
    private float ys;

    public CjQ(View view) {
        this.ZAy = view;
    }

    public void JXf(float f5) {
        View view = this.ZAy;
        if (view == null) {
            return;
        }
        this.f17211pc = f5;
        view.postInvalidate();
    }

    public void ZAy(float f5) {
        View view = this.ZAy;
        if (view == null) {
            return;
        }
        this.ed = f5;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f5);
        }
    }

    public void ed(float f5) {
        View view = this.ZAy;
        if (view == null) {
            return;
        }
        this.JXf = f5;
        view.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.JXf;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getRubIn() {
        return this.HFI;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getShine() {
        return this.f17211pc;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getStretch() {
        return this.ys;
    }

    public void pc(float f5) {
        this.ys = f5;
        this.ZAy.postInvalidate();
    }

    public void ys(float f5) {
        this.HFI = f5;
        this.ZAy.postInvalidate();
    }

    public float ZAy() {
        return this.ed;
    }

    public void ZAy(int i7) {
        View view = this.ZAy;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i7);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i7);
        }
    }
}
