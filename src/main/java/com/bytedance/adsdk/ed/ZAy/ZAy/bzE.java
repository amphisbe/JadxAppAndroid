package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.ed.JXf.ed.blP;
import com.bytedance.adsdk.ed.JXf.ed.cMH;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class bzE implements TH, par, ZAy.InterfaceC0052ZAy {
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, PointF> CjQ;
    private boolean GEA;
    private final boolean HFI;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> JEb;
    private final com.bytedance.adsdk.ed.JEb JXf;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> QgL;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> TH;
    private final Path ZAy = new Path();
    private final ed bzE = new ed();
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> cMH;
    private final String ed;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final cMH.ZAy f17171pc;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> qQ;
    private final boolean ys;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.ZAy.ZAy.bzE$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[cMH.ZAy.values().length];
            ZAy = iArr;
            try {
                iArr[cMH.ZAy.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[cMH.ZAy.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public bzE(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.cMH cmh) {
        this.JXf = jEb;
        this.ed = cmh.ZAy();
        cMH.ZAy zAyEd = cmh.ed();
        this.f17171pc = zAyEd;
        this.ys = cmh.cMH();
        this.HFI = cmh.par();
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy = cmh.JXf().ZAy();
        this.qQ = ZAy;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<PointF, PointF> ZAy2 = cmh.pc().ZAy();
        this.CjQ = ZAy2;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy3 = cmh.ys().ZAy();
        this.JEb = ZAy3;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy4 = cmh.qQ().ZAy();
        this.par = ZAy4;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy5 = cmh.JEb().ZAy();
        this.TH = ZAy5;
        cMH.ZAy zAy2 = cMH.ZAy.STAR;
        if (zAyEd == zAy2) {
            this.cMH = cmh.HFI().ZAy();
            this.QgL = cmh.CjQ().ZAy();
        } else {
            this.cMH = null;
            this.QgL = null;
        }
        zAy.ZAy(ZAy);
        zAy.ZAy(ZAy2);
        zAy.ZAy(ZAy3);
        zAy.ZAy(ZAy4);
        zAy.ZAy(ZAy5);
        if (zAyEd == zAy2) {
            zAy.ZAy(this.cMH);
            zAy.ZAy(this.QgL);
        }
        ZAy.ZAy(this);
        ZAy2.ZAy(this);
        ZAy3.ZAy(this);
        ZAy4.ZAy(this);
        ZAy5.ZAy(this);
        if (zAyEd == zAy2) {
            this.cMH.ZAy(this);
            this.QgL.ZAy(this);
        }
    }

    private void JXf() {
        int i7;
        float f5;
        float f10;
        double d9;
        float fSin;
        float fE;
        float f11;
        float f12;
        double d10;
        float f13;
        float f14;
        float f15;
        double d11;
        float fFloatValue = this.qQ.qQ().floatValue();
        double radians = Math.toRadians((this.JEb == null ? 0.0d : r2.qQ().floatValue()) - 90.0d);
        double d12 = fFloatValue;
        float f16 = (float) (6.283185307179586d / d12);
        if (this.HFI) {
            f16 *= -1.0f;
        }
        float f17 = f16 / 2.0f;
        float f18 = fFloatValue - ((int) fFloatValue);
        int i9 = (f18 > 0.0f ? 1 : (f18 == 0.0f ? 0 : -1));
        if (i9 != 0) {
            radians += (double) ((1.0f - f18) * f17);
        }
        float fFloatValue2 = this.par.qQ().floatValue();
        float fFloatValue3 = this.cMH.qQ().floatValue();
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> zAy = this.QgL;
        float fFloatValue4 = zAy != null ? zAy.qQ().floatValue() / 100.0f : 0.0f;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> zAy2 = this.TH;
        float fFloatValue5 = zAy2 != null ? zAy2.qQ().floatValue() / 100.0f : 0.0f;
        if (i9 != 0) {
            fE = AbstractC3879d.e(fFloatValue2, fFloatValue3, f18, fFloatValue3);
            i7 = i9;
            double d13 = fE;
            float fCos = (float) (Math.cos(radians) * d13);
            fSin = (float) (Math.sin(radians) * d13);
            this.ZAy.moveTo(fCos, fSin);
            d9 = radians + ((double) ((f16 * f18) / 2.0f));
            f5 = fCos;
            f10 = f17;
        } else {
            i7 = i9;
            double d14 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d14);
            float fSin2 = (float) (d14 * Math.sin(radians));
            this.ZAy.moveTo(fCos2, fSin2);
            f5 = fCos2;
            f10 = f17;
            d9 = radians + ((double) f10);
            fSin = fSin2;
            fE = 0.0f;
        }
        double dCeil = Math.ceil(d12) * 2.0d;
        int i10 = 0;
        float f19 = f10;
        float f20 = f5;
        boolean z3 = false;
        while (true) {
            double d15 = i10;
            if (d15 >= dCeil) {
                PointF pointFQQ = this.CjQ.qQ();
                this.ZAy.offset(pointFQQ.x, pointFQQ.y);
                this.ZAy.close();
                return;
            }
            float f21 = z3 ? fFloatValue2 : fFloatValue3;
            if (fE == 0.0f || d15 != dCeil - 2.0d) {
                f11 = f16;
                f12 = f19;
            } else {
                f11 = f16;
                f12 = (f16 * f18) / 2.0f;
            }
            if (fE == 0.0f || d15 != dCeil - 1.0d) {
                d10 = d15;
                f13 = fE;
                fE = f21;
            } else {
                d10 = d15;
                f13 = fE;
            }
            double d16 = fE;
            double d17 = dCeil;
            float fCos3 = (float) (Math.cos(d9) * d16);
            float fSin3 = (float) (d16 * Math.sin(d9));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.ZAy.lineTo(fCos3, fSin3);
                d11 = d9;
                f14 = fFloatValue4;
                f15 = fFloatValue5;
            } else {
                f14 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f20) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f15 = fFloatValue5;
                d11 = d9;
                double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin5 = (float) Math.sin(dAtan22);
                float f22 = z3 ? f14 : f15;
                float f23 = z3 ? f15 : f14;
                float f24 = (z3 ? fFloatValue3 : fFloatValue2) * f22 * 0.47829f;
                float f25 = fCos4 * f24;
                float f26 = f24 * fSin4;
                float f27 = (z3 ? fFloatValue2 : fFloatValue3) * f23 * 0.47829f;
                float f28 = fCos5 * f27;
                float f29 = f27 * fSin5;
                if (i7 != 0) {
                    if (i10 == 0) {
                        f25 *= f18;
                        f26 *= f18;
                    } else if (d10 == d17 - 1.0d) {
                        f28 *= f18;
                        f29 *= f18;
                    }
                }
                this.ZAy.cubicTo(f20 - f25, fSin - f26, fCos3 + f28, fSin3 + f29, fCos3, fSin3);
            }
            d9 = d11 + ((double) f12);
            z3 = !z3;
            i10++;
            f20 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f15;
            fFloatValue4 = f14;
            fE = f13;
            f16 = f11;
            dCeil = d17;
        }
    }

    private void ed() {
        this.GEA = false;
        this.JXf.invalidateSelf();
    }

    private void ys() {
        int i7;
        double d9;
        double d10;
        double d11;
        int iFloor = (int) Math.floor(this.qQ.qQ().floatValue());
        double radians = Math.toRadians((this.JEb == null ? 0.0d : r2.qQ().floatValue()) - 90.0d);
        double d12 = iFloor;
        float fFloatValue = this.TH.qQ().floatValue() / 100.0f;
        float fFloatValue2 = this.par.qQ().floatValue();
        double d13 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d13);
        float fSin = (float) (Math.sin(radians) * d13);
        this.ZAy.moveTo(fCos, fSin);
        double d14 = (float) (6.283185307179586d / d12);
        double d15 = radians + d14;
        double dCeil = Math.ceil(d12);
        int i9 = 0;
        while (i9 < dCeil) {
            float fCos2 = (float) (Math.cos(d15) * d13);
            double d16 = dCeil;
            float fSin2 = (float) (Math.sin(d15) * d13);
            if (fFloatValue != 0.0f) {
                d10 = d13;
                i7 = i9;
                d9 = d15;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                d11 = d14;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f5 = fFloatValue2 * fFloatValue * 0.25f;
                this.ZAy.cubicTo(fCos - (fCos3 * f5), fSin - (fSin3 * f5), fCos2 + (((float) Math.cos(dAtan22)) * f5), fSin2 + (f5 * ((float) Math.sin(dAtan22))), fCos2, fSin2);
            } else {
                i7 = i9;
                d9 = d15;
                d10 = d13;
                d11 = d14;
                this.ZAy.lineTo(fCos2, fSin2);
            }
            d15 = d9 + d11;
            i9 = i7 + 1;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d16;
            d13 = d10;
            d14 = d11;
        }
        PointF pointFQQ = this.CjQ.qQ();
        this.ZAy.offset(pointFQQ.x, pointFQQ.y);
        this.ZAy.close();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        ed();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.TH
    public Path pc() {
        if (this.GEA) {
            return this.ZAy;
        }
        this.ZAy.reset();
        if (this.ys) {
            this.GEA = true;
            return this.ZAy;
        }
        int i7 = AnonymousClass1.ZAy[this.f17171pc.ordinal()];
        if (i7 == 1) {
            JXf();
        } else if (i7 == 2) {
            ys();
        }
        this.ZAy.close();
        this.bzE.ZAy(this.ZAy);
        this.GEA = true;
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            JXf jXf = list.get(i7);
            if (jXf instanceof nZD) {
                nZD nzd = (nZD) jXf;
                if (nzd.ed() == blP.ZAy.SIMULTANEOUSLY) {
                    this.bzE.ZAy(nzd);
                    nzd.ZAy(this);
                }
            }
        }
    }
}
