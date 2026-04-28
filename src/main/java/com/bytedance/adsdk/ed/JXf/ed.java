package com.bytedance.adsdk.ed.JXf;

import android.graphics.PointF;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public int CjQ;
    public float HFI;
    public int JEb;
    public float JXf;
    public PointF QgL;
    public PointF TH;
    public String ZAy;
    public float cMH;
    public String ed;
    public boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public ZAy f17140pc;
    public float qQ;
    public int ys;

    public enum ZAy {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public ed(String str, String str2, float f5, ZAy zAy, int i7, float f10, float f11, int i9, int i10, float f12, boolean z3, PointF pointF, PointF pointF2) {
        ZAy(str, str2, f5, zAy, i7, f10, f11, i9, i10, f12, z3, pointF, pointF2);
    }

    public void ZAy(String str, String str2, float f5, ZAy zAy, int i7, float f10, float f11, int i9, int i10, float f12, boolean z3, PointF pointF, PointF pointF2) {
        this.ZAy = str;
        this.ed = str2;
        this.JXf = f5;
        this.f17140pc = zAy;
        this.ys = i7;
        this.HFI = f10;
        this.qQ = f11;
        this.CjQ = i9;
        this.JEb = i10;
        this.cMH = f12;
        this.par = z3;
        this.QgL = pointF;
        this.TH = pointF2;
    }

    public int hashCode() {
        int iOrdinal = ((this.f17140pc.ordinal() + (((int) (AbstractC3879d.f(this.ZAy.hashCode() * 31, 31, this.ed) + this.JXf)) * 31)) * 31) + this.ys;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.HFI);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.CjQ;
    }

    public ed() {
    }
}
