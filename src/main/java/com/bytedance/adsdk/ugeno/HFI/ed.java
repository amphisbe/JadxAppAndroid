package com.bytedance.adsdk.ugeno.HFI;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ZAy<com.bytedance.adsdk.ugeno.ed.JXf> {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.pc f17207pc;

    public ed(Context context) {
        super(context);
    }

    public void ZAy(com.bytedance.adsdk.ugeno.pc pcVar) {
        this.f17207pc = pcVar;
    }

    @Override // com.bytedance.adsdk.ugeno.HFI.ZAy
    public View cMH(int i7) {
        return ((com.bytedance.adsdk.ugeno.ed.JXf) this.ZAy.get(i7)).par();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.pc pcVar = this.f17207pc;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.pc pcVar = this.f17207pc;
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
        com.bytedance.adsdk.ugeno.pc pcVar = this.f17207pc;
        if (pcVar != null) {
            pcVar.HFI();
        }
        super.onLayout(z3, i7, i9, i10, i11);
        com.bytedance.adsdk.ugeno.pc pcVar2 = this.f17207pc;
        if (pcVar2 != null) {
            pcVar2.ZAy(i7, i9, i10, i11);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        com.bytedance.adsdk.ugeno.pc pcVar = this.f17207pc;
        if (pcVar != null) {
            int[] iArrZAy = pcVar.ZAy(i7, i9);
            super.onMeasure(iArrZAy[0], iArrZAy[1]);
        } else {
            super.onMeasure(i7, i9);
        }
        com.bytedance.adsdk.ugeno.pc pcVar2 = this.f17207pc;
        if (pcVar2 != null) {
            pcVar2.ys();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        com.bytedance.adsdk.ugeno.pc pcVar = this.f17207pc;
        if (pcVar != null) {
            pcVar.ed(i7, i9, i10, i11);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
    }
}
