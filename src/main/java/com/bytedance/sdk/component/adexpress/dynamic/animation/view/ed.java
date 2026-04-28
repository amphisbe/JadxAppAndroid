package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.pc.qQ;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ImageView implements IAnimation {
    private qQ HFI;
    private float JXf;
    JXf ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18207pc;
    private float ys;

    public ed(Context context) {
        super(context);
        this.ZAy = new JXf();
    }

    public qQ getBrickNativeValue() {
        return this.HFI;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.f18207pc;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.ys;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        qQ qQVar;
        super.onDraw(canvas);
        this.ZAy.ZAy(canvas, this, this);
        if (getRippleValue() == 0.0f || (qQVar = this.HFI) == null || qQVar.ed() <= 0) {
            return;
        }
        ((ViewGroup) getParent()).setClipChildren(false);
        ((ViewGroup) getParent().getParent()).setClipChildren(false);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.ZAy.ZAy(this, i7, i9);
    }

    public void setBrickNativeValue(qQ qQVar) {
        this.HFI = qQVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float f5) {
        this.f18207pc = f5;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float f5) {
        this.ed = f5;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float f5) {
        this.JXf = f5;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float f5) {
        this.ys = f5;
        this.ZAy.ZAy(this, f5);
    }
}
