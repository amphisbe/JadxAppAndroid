package com.bytedance.adsdk.ugeno.JEb.HFI;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.ZAy.CjQ;
import com.bytedance.adsdk.ugeno.ZAy.qQ;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.pc;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends TextView implements qQ, IAnimation {
    private CjQ JXf;
    private pc ZAy;
    private float ed;

    public ZAy(Context context) {
        super(context);
        this.JXf = new CjQ(this);
    }

    public void ZAy(pc pcVar) {
        this.ZAy = pcVar;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.ed(canvas);
        }
    }

    public float getBorderRadius() {
        return this.JXf.ZAy();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.ed;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getRubIn() {
        return this.JXf.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getShine() {
        return this.JXf.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getStretch() {
        return this.JXf.getStretch();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.CjQ();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.ZAy(canvas, this);
            this.ZAy.ZAy(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.ZAy(i7, i9, i10, i11);
        }
        super.onLayout(z3, i7, i9, i10, i11);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i7, int i9) {
        pc pcVar = this.ZAy;
        if (pcVar == null) {
            super.onMeasure(i7, i9);
        } else {
            int[] iArrZAy = pcVar.ZAy(i7, i9);
            super.onMeasure(iArrZAy[0], iArrZAy[1]);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.ed(i7, i9, i10, i10);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        this.JXf.ZAy(i7);
    }

    public void setBorderRadius(float f5) {
        CjQ cjQ = this.JXf;
        if (cjQ != null) {
            cjQ.ZAy(f5);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f5) {
        this.ed = f5;
        CjQ cjQ = this.JXf;
        if (cjQ != null) {
            cjQ.ed(f5);
        }
        postInvalidate();
    }

    public void setRubIn(float f5) {
        CjQ cjQ = this.JXf;
        if (cjQ != null) {
            cjQ.ys(f5);
        }
    }

    public void setShine(float f5) {
        CjQ cjQ = this.JXf;
        if (cjQ != null) {
            cjQ.JXf(f5);
        }
    }

    public void setStretch(float f5) {
        CjQ cjQ = this.JXf;
        if (cjQ != null) {
            cjQ.pc(f5);
        }
    }
}
