package com.bytedance.adsdk.ed.qQ;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.ed.qQ;

/* JADX INFO: loaded from: classes.dex */
public class ZAy<T> {
    public PointF CjQ;
    private float GEA;
    public final float HFI;
    public PointF JEb;
    public final Interpolator JXf;
    private float NJ;
    private float QgL;
    private int TH;
    public final T ZAy;
    private int bzE;
    private final qQ cMH;
    public T ed;
    private float par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public final Interpolator f17196pc;
    public Float qQ;
    public final Interpolator ys;

    public ZAy(qQ qQVar, T t10, T t11, Interpolator interpolator, float f5, Float f10) {
        this.par = -3987645.8f;
        this.QgL = -3987645.8f;
        this.TH = 784923401;
        this.bzE = 784923401;
        this.GEA = Float.MIN_VALUE;
        this.NJ = Float.MIN_VALUE;
        this.CjQ = null;
        this.JEb = null;
        this.cMH = qQVar;
        this.ZAy = t10;
        this.ed = t11;
        this.JXf = interpolator;
        this.f17196pc = null;
        this.ys = null;
        this.HFI = f5;
        this.qQ = f10;
    }

    public int CjQ() {
        if (this.TH == 784923401) {
            this.TH = ((Integer) this.ZAy).intValue();
        }
        return this.TH;
    }

    public float HFI() {
        if (this.par == -3987645.8f) {
            this.par = ((Float) this.ZAy).floatValue();
        }
        return this.par;
    }

    public int JEb() {
        if (this.bzE == 784923401) {
            this.bzE = ((Integer) this.ed).intValue();
        }
        return this.bzE;
    }

    public float JXf() {
        qQ qQVar = this.cMH;
        if (qQVar == null) {
            return 0.0f;
        }
        if (this.GEA == Float.MIN_VALUE) {
            this.GEA = (this.HFI - qQVar.HFI()) / this.cMH.uLe();
        }
        return this.GEA;
    }

    public ZAy<T> ZAy(T t10, T t11) {
        return new ZAy<>(t10, t11);
    }

    public float pc() {
        if (this.cMH == null) {
            return 1.0f;
        }
        if (this.NJ == Float.MIN_VALUE) {
            if (this.qQ == null) {
                this.NJ = 1.0f;
            } else {
                this.NJ = ((this.qQ.floatValue() - this.HFI) / this.cMH.uLe()) + JXf();
            }
        }
        return this.NJ;
    }

    public float qQ() {
        if (this.QgL == -3987645.8f) {
            this.QgL = ((Float) this.ed).floatValue();
        }
        return this.QgL;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.ZAy + ", endValue=" + this.ed + ", startFrame=" + this.HFI + ", endFrame=" + this.qQ + ", interpolator=" + this.JXf + '}';
    }

    public boolean ys() {
        return this.JXf == null && this.f17196pc == null && this.ys == null;
    }

    public boolean ZAy(float f5) {
        return f5 >= JXf() && f5 < pc();
    }

    public ZAy(qQ qQVar, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, float f5, Float f10) {
        this.par = -3987645.8f;
        this.QgL = -3987645.8f;
        this.TH = 784923401;
        this.bzE = 784923401;
        this.GEA = Float.MIN_VALUE;
        this.NJ = Float.MIN_VALUE;
        this.CjQ = null;
        this.JEb = null;
        this.cMH = qQVar;
        this.ZAy = t10;
        this.ed = t11;
        this.JXf = null;
        this.f17196pc = interpolator;
        this.ys = interpolator2;
        this.HFI = f5;
        this.qQ = f10;
    }

    public ZAy(qQ qQVar, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f5, Float f10) {
        this.par = -3987645.8f;
        this.QgL = -3987645.8f;
        this.TH = 784923401;
        this.bzE = 784923401;
        this.GEA = Float.MIN_VALUE;
        this.NJ = Float.MIN_VALUE;
        this.CjQ = null;
        this.JEb = null;
        this.cMH = qQVar;
        this.ZAy = t10;
        this.ed = t11;
        this.JXf = interpolator;
        this.f17196pc = interpolator2;
        this.ys = interpolator3;
        this.HFI = f5;
        this.qQ = f10;
    }

    public ZAy(T t10) {
        this.par = -3987645.8f;
        this.QgL = -3987645.8f;
        this.TH = 784923401;
        this.bzE = 784923401;
        this.GEA = Float.MIN_VALUE;
        this.NJ = Float.MIN_VALUE;
        this.CjQ = null;
        this.JEb = null;
        this.cMH = null;
        this.ZAy = t10;
        this.ed = t10;
        this.JXf = null;
        this.f17196pc = null;
        this.ys = null;
        this.HFI = Float.MIN_VALUE;
        this.qQ = Float.valueOf(Float.MAX_VALUE);
    }

    private ZAy(T t10, T t11) {
        this.par = -3987645.8f;
        this.QgL = -3987645.8f;
        this.TH = 784923401;
        this.bzE = 784923401;
        this.GEA = Float.MIN_VALUE;
        this.NJ = Float.MIN_VALUE;
        this.CjQ = null;
        this.JEb = null;
        this.cMH = null;
        this.ZAy = t10;
        this.ed = t11;
        this.JXf = null;
        this.f17196pc = null;
        this.ys = null;
        this.HFI = Float.MIN_VALUE;
        this.qQ = Float.valueOf(Float.MAX_VALUE);
    }
}
