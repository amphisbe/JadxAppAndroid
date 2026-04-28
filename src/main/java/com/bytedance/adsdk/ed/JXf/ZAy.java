package com.bytedance.adsdk.ed.JXf;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private final PointF JXf;
    private final PointF ZAy;
    private final PointF ed;

    public ZAy() {
        this.ZAy = new PointF();
        this.ed = new PointF();
        this.JXf = new PointF();
    }

    public void JXf(float f5, float f10) {
        this.JXf.set(f5, f10);
    }

    public void ZAy(float f5, float f10) {
        this.ZAy.set(f5, f10);
    }

    public void ed(float f5, float f10) {
        this.ed.set(f5, f10);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.JXf.x), Float.valueOf(this.JXf.y), Float.valueOf(this.ZAy.x), Float.valueOf(this.ZAy.y), Float.valueOf(this.ed.x), Float.valueOf(this.ed.y));
    }

    public PointF JXf() {
        return this.JXf;
    }

    public PointF ZAy() {
        return this.ZAy;
    }

    public PointF ed() {
        return this.ed;
    }

    public ZAy(PointF pointF, PointF pointF2, PointF pointF3) {
        this.ZAy = pointF;
        this.ed = pointF2;
        this.JXf = pointF3;
    }
}
