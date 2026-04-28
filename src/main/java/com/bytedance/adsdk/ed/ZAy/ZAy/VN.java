package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public class VN extends ZAy {
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> CjQ;
    private final boolean HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.JXf.ZAy f17168pc;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> qQ;
    private final String ys;

    public VN(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.YF yf) {
        super(jEb, zAy, yf.qQ().ZAy(), yf.CjQ().ZAy(), yf.JEb(), yf.JXf(), yf.pc(), yf.ys(), yf.HFI());
        this.f17168pc = zAy;
        this.ys = yf.ZAy();
        this.HFI = yf.cMH();
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> ZAy = yf.ed().ZAy();
        this.qQ = ZAy;
        ZAy.ZAy(this);
        zAy.ZAy(ZAy);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ZAy, com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(Canvas canvas, Matrix matrix, int i7) {
        if (this.HFI) {
            return;
        }
        this.ed.setColor(((com.bytedance.adsdk.ed.ZAy.ed.ed) this.qQ).JEb());
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> zAy = this.CjQ;
        if (zAy != null) {
            this.ed.setColorFilter(zAy.qQ());
        }
        super.ZAy(canvas, matrix, i7);
    }
}
