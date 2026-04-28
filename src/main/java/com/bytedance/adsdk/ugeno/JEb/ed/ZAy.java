package com.bytedance.adsdk.ugeno.JEb.ed;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.core.TH;
import com.bytedance.adsdk.ugeno.pc;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends FrameLayout {
    private pc ZAy;
    private Map<Integer, TH> ed;

    public ZAy(Context context) {
        super(context);
    }

    public void ZAy(pc pcVar) {
        this.ZAy = pcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.CjQ();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, TH> map = this.ed;
        if (map == null || !map.containsKey(4)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.HFI();
        }
        super.onLayout(z3, i7, i9, i10, i11);
        pc pcVar2 = this.ZAy;
        if (pcVar2 != null) {
            pcVar2.ZAy(i7, i9, i10, i11);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            int[] iArrZAy = pcVar.ZAy(i7, i9);
            super.onMeasure(iArrZAy[0], iArrZAy[1]);
        } else {
            super.onMeasure(i7, i9);
        }
        pc pcVar2 = this.ZAy;
        if (pcVar2 != null) {
            pcVar2.ys();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.ed(i7, i9, i10, i11);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
    }

    public void setEventMap(Map<Integer, TH> map) {
        this.ed = map;
    }
}
