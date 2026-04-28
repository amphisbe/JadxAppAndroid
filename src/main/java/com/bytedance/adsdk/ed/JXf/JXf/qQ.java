package com.bytedance.adsdk.ed.JXf.JXf;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.ed.JXf.ed.NJ;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends ZAy {
    private final ed CjQ;
    private final com.bytedance.adsdk.ed.ZAy.ZAy.pc qQ;

    public qQ(com.bytedance.adsdk.ed.JEb jEb, ys ysVar, ed edVar, com.bytedance.adsdk.ed.qQ qQVar) {
        super(jEb, ysVar);
        this.CjQ = edVar;
        com.bytedance.adsdk.ed.ZAy.ZAy.pc pcVar = new com.bytedance.adsdk.ed.ZAy.ZAy.pc(jEb, this, new NJ("__container", ysVar.bzE(), false), qQVar);
        this.qQ = pcVar;
        pcVar.ZAy(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy, com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        super.ZAy(rectF, matrix, z3);
        this.qQ.ZAy(rectF, this.ZAy, z3);
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public com.bytedance.adsdk.ed.JXf.ed.ZAy cMH() {
        com.bytedance.adsdk.ed.JXf.ed.ZAy zAyCMH = super.cMH();
        return zAyCMH != null ? zAyCMH : this.CjQ.cMH();
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ed(Canvas canvas, Matrix matrix, int i7) {
        super.ed(canvas, matrix, i7);
        this.qQ.ZAy(canvas, matrix, i7);
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public com.bytedance.adsdk.ed.ys.cMH par() {
        com.bytedance.adsdk.ed.ys.cMH cmhPar = super.par();
        return cmhPar != null ? cmhPar : this.CjQ.par();
    }
}
