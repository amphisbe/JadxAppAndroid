package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.kwai.network.a.mf;
import com.kwai.network.a.qd;
import com.kwai.network.a.uf;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class kd implements jd, qd.a, id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f22503a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pc f22505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mf.a f22506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qd<?, Float> f22507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qd<?, PointF> f22508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qd<?, Float> f22509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final qd<?, Float> f22510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qd<?, Float> f22511i;

    @Nullable
    public final qd<?, Float> j;
    public final qd<?, Float> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public pd f22512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22513m;

    public kd(pc pcVar, vf vfVar, mf mfVar) {
        qd<Float, Float> qdVarA;
        this.f22505c = pcVar;
        this.f22504b = mfVar.c();
        mf.a aVarI = mfVar.i();
        this.f22506d = aVarI;
        qd<Float, Float> qdVarA2 = mfVar.f().a();
        this.f22507e = qdVarA2;
        qd<PointF, PointF> qdVarA3 = mfVar.g().a();
        this.f22508f = qdVarA3;
        qd<Float, Float> qdVarA4 = mfVar.h().a();
        this.f22509g = qdVarA4;
        qd<Float, Float> qdVarA5 = mfVar.d().a();
        this.f22511i = qdVarA5;
        qd<Float, Float> qdVarA6 = mfVar.e().a();
        this.k = qdVarA6;
        mf.a aVar = mf.a.Star;
        if (aVarI == aVar) {
            this.f22510h = mfVar.a().a();
            qdVarA = mfVar.b().a();
        } else {
            qdVarA = null;
            this.f22510h = null;
        }
        this.j = qdVarA;
        vfVar.a(qdVarA2);
        vfVar.a(qdVarA3);
        vfVar.a(qdVarA4);
        vfVar.a(qdVarA5);
        vfVar.a(qdVarA6);
        if (aVarI == aVar) {
            vfVar.a(this.f22510h);
            vfVar.a(this.j);
        }
        qdVarA2.a(this);
        qdVarA3.a(this);
        qdVarA4.a(this);
        qdVarA5.a(this);
        qdVarA6.a(this);
        if (aVarI == aVar) {
            this.f22510h.a(this);
            this.j.a(this);
        }
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        u8.a(meVar, i7, list, meVar2, this);
    }

    @Override // com.kwai.network.a.jd
    public Path b() {
        int i7;
        float f5;
        float fCos;
        float f10;
        double d9;
        float f11;
        float f12;
        double d10;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        double d11;
        double d12;
        if (this.f22513m) {
            return this.f22503a;
        }
        this.f22503a.reset();
        int iOrdinal = this.f22506d.ordinal();
        if (iOrdinal == 0) {
            float fFloatValue = this.f22507e.f().floatValue();
            double radians = Math.toRadians((this.f22509g != null ? r8.f().floatValue() : 0.0d) - 90.0d);
            double d13 = fFloatValue;
            float f21 = (float) (6.283185307179586d / d13);
            float f22 = f21 / 2.0f;
            float f23 = fFloatValue - ((int) fFloatValue);
            int i9 = (f23 > 0.0f ? 1 : (f23 == 0.0f ? 0 : -1));
            if (i9 != 0) {
                radians += (double) ((1.0f - f23) * f22);
            }
            float fFloatValue2 = this.f22511i.f().floatValue();
            qd<?, Float> qdVar = this.f22510h;
            float fFloatValue3 = qdVar != null ? qdVar.f().floatValue() : 0.0f;
            qd<?, Float> qdVar2 = this.j;
            float fFloatValue4 = qdVar2 != null ? qdVar2.f().floatValue() / 100.0f : 0.0f;
            qd<?, Float> qdVar3 = this.k;
            float fFloatValue5 = qdVar3 != null ? qdVar3.f().floatValue() / 100.0f : 0.0f;
            if (i9 != 0) {
                float fE = AbstractC3879d.e(fFloatValue2, fFloatValue3, f23, fFloatValue3);
                f5 = fFloatValue3;
                double d14 = fE;
                f12 = fE;
                i7 = i9;
                fCos = (float) (Math.cos(radians) * d14);
                float fSin = (float) (d14 * Math.sin(radians));
                this.f22503a.moveTo(fCos, fSin);
                d9 = radians + ((double) ((f21 * f23) / 2.0f));
                f10 = fFloatValue2;
                f11 = fSin;
            } else {
                i7 = i9;
                f5 = fFloatValue3;
                double d15 = fFloatValue2;
                fCos = (float) (Math.cos(radians) * d15);
                float fSin2 = (float) (d15 * Math.sin(radians));
                this.f22503a.moveTo(fCos, fSin2);
                f10 = fFloatValue2;
                d9 = radians + ((double) f22);
                f11 = fSin2;
                f12 = 0.0f;
            }
            double dCeil = Math.ceil(d13) * 2.0d;
            double d16 = d9;
            int i10 = 0;
            boolean z3 = false;
            while (true) {
                double d17 = i10;
                if (d17 >= dCeil) {
                    break;
                }
                float f24 = z3 ? f10 : f5;
                float f25 = (f12 == 0.0f || d17 != dCeil - 2.0d) ? f22 : (f21 * f23) / 2.0f;
                if (f12 == 0.0f || d17 != dCeil - 1.0d) {
                    d10 = d17;
                    f13 = f24;
                    f14 = f21;
                } else {
                    f14 = f21;
                    d10 = d17;
                    f13 = f12;
                }
                double d18 = f13;
                float f26 = f25;
                float fCos2 = (float) (Math.cos(d16) * d18);
                float fSin3 = (float) (d18 * Math.sin(d16));
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    this.f22503a.lineTo(fCos2, fSin3);
                    f15 = fCos2;
                    f16 = f22;
                    f17 = fFloatValue5;
                    f18 = f10;
                    f19 = fFloatValue4;
                    f20 = f26;
                } else {
                    f15 = fCos2;
                    f16 = f22;
                    f17 = fFloatValue5;
                    double dAtan2 = (float) (Math.atan2(f11, fCos) - 1.5707963267948966d);
                    float fCos3 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    f18 = f10;
                    f19 = fFloatValue4;
                    float f27 = fCos;
                    double dAtan22 = (float) (Math.atan2(fSin3, f15) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan22);
                    float fSin5 = (float) Math.sin(dAtan22);
                    float f28 = z3 ? f19 : f17;
                    float f29 = z3 ? f17 : f19;
                    float f30 = (z3 ? f5 : f18) * f28 * 0.47829f;
                    float f31 = fCos3 * f30;
                    float f32 = f30 * fSin4;
                    float f33 = (z3 ? f18 : f5) * f29 * 0.47829f;
                    float f34 = fCos4 * f33;
                    float f35 = f33 * fSin5;
                    if (i7 != 0) {
                        if (i10 == 0) {
                            f31 *= f23;
                            f32 *= f23;
                        } else if (d10 == dCeil - 1.0d) {
                            f34 *= f23;
                            f35 *= f23;
                        }
                    }
                    this.f22503a.cubicTo(f27 - f31, f11 - f32, f15 + f34, fSin3 + f35, f15, fSin3);
                    f20 = f26;
                }
                d16 += (double) f20;
                z3 = !z3;
                i10++;
                f11 = fSin3;
                fFloatValue4 = f19;
                fCos = f15;
                f10 = f18;
                f21 = f14;
                f22 = f16;
                fFloatValue5 = f17;
            }
            PointF pointFF = this.f22508f.f();
            this.f22503a.offset(pointFF.x, pointFF.y);
            this.f22503a.close();
        } else if (iOrdinal == 1) {
            int iFloor = (int) Math.floor(this.f22507e.f().floatValue());
            double radians2 = Math.toRadians((this.f22509g != null ? r14.f().floatValue() : 0.0d) - 90.0d);
            double d19 = iFloor;
            float fFloatValue6 = this.k.f().floatValue() / 100.0f;
            float fFloatValue7 = this.f22511i.f().floatValue();
            double d20 = fFloatValue7;
            float fCos5 = (float) (Math.cos(radians2) * d20);
            float fSin6 = (float) (Math.sin(radians2) * d20);
            this.f22503a.moveTo(fCos5, fSin6);
            double d21 = (float) (6.283185307179586d / d19);
            double d22 = radians2 + d21;
            double dCeil2 = Math.ceil(d19);
            float f36 = fCos5;
            int i11 = 0;
            while (i11 < dCeil2) {
                float fCos6 = (float) (Math.cos(d22) * d20);
                double d23 = dCeil2;
                float fSin7 = (float) (Math.sin(d22) * d20);
                if (fFloatValue6 != 0.0f) {
                    d12 = d20;
                    double dAtan23 = (float) (Math.atan2(fSin6, f36) - 1.5707963267948966d);
                    float fCos7 = (float) Math.cos(dAtan23);
                    float fSin8 = (float) Math.sin(dAtan23);
                    i11 = i11;
                    d11 = d22;
                    double dAtan24 = (float) (Math.atan2(fSin7, fCos6) - 1.5707963267948966d);
                    float f37 = fFloatValue7 * fFloatValue6 * 0.25f;
                    this.f22503a.cubicTo(f36 - (fCos7 * f37), fSin6 - (fSin8 * f37), fCos6 + (((float) Math.cos(dAtan24)) * f37), fSin7 + (f37 * ((float) Math.sin(dAtan24))), fCos6, fSin7);
                } else {
                    d11 = d22;
                    d12 = d20;
                    this.f22503a.lineTo(fCos6, fSin7);
                }
                d22 = d11 + d21;
                i11++;
                fSin6 = fSin7;
                f36 = fCos6;
                dCeil2 = d23;
                d20 = d12;
            }
            PointF pointFF2 = this.f22508f.f();
            this.f22503a.offset(pointFF2.x, pointFF2.y);
            this.f22503a.close();
        }
        this.f22503a.close();
        xg.a(this.f22503a, this.f22512l);
        this.f22513m = true;
        return this.f22503a;
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f22504b;
    }

    @Override // com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        qd qdVar;
        qd<?, Float> qdVar2;
        if (t10 == tc.f23313o) {
            qdVar = this.f22507e;
        } else if (t10 == tc.f23314p) {
            qdVar = this.f22509g;
        } else {
            if (t10 != tc.f23308h) {
                if (t10 != tc.f23315q || (qdVar2 = this.f22510h) == null) {
                    if (t10 == tc.f23316r) {
                        qdVar = this.f22511i;
                    } else if (t10 != tc.f23317s || (qdVar2 = this.j) == null) {
                        if (t10 != tc.f23318t) {
                            return;
                        } else {
                            qdVar = this.k;
                        }
                    }
                }
                qdVar2.a((ah<Float>) ahVar);
                return;
            }
            qdVar = this.f22508f;
        }
        qdVar.a(ahVar);
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f22513m = false;
        this.f22505c.invalidateSelf();
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            ad adVar = list.get(i7);
            if (adVar instanceof pd) {
                pd pdVar = (pd) adVar;
                if (pdVar.f23023c == uf.a.Simultaneously) {
                    this.f22512l = pdVar;
                    pdVar.f23022b.add(this);
                }
            }
        }
    }
}
