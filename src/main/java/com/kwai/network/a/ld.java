package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;
import com.kwai.network.a.uf;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ld implements qd.a, id, jd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f22618a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f22619b = new RectF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final pc f22621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qd<?, PointF> f22622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qd<?, PointF> f22623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qd<?, Float> f22624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public pd f22625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22626i;

    public ld(pc pcVar, vf vfVar, nf nfVar) {
        this.f22620c = nfVar.b();
        this.f22621d = pcVar;
        qd<PointF, PointF> qdVarA = nfVar.c().a();
        this.f22622e = qdVarA;
        qd<PointF, PointF> qdVarA2 = nfVar.d().a();
        this.f22623f = qdVarA2;
        qd<Float, Float> qdVarA3 = nfVar.a().a();
        this.f22624g = qdVarA3;
        vfVar.a(qdVarA);
        vfVar.a(qdVarA2);
        vfVar.a(qdVarA3);
        qdVarA.a(this);
        qdVarA2.a(this);
        qdVarA3.a(this);
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        u8.a(meVar, i7, list, meVar2, this);
    }

    @Override // com.kwai.network.a.jd
    public Path b() {
        if (this.f22626i) {
            return this.f22618a;
        }
        this.f22618a.reset();
        PointF pointFF = this.f22623f.f();
        float f5 = pointFF.x / 2.0f;
        float f10 = pointFF.y / 2.0f;
        qd<?, Float> qdVar = this.f22624g;
        float fFloatValue = qdVar == null ? 0.0f : qdVar.f().floatValue();
        float fMin = Math.min(f5, f10);
        if (fFloatValue > fMin) {
            fFloatValue = fMin;
        }
        PointF pointFF2 = this.f22622e.f();
        this.f22618a.moveTo(pointFF2.x + f5, (pointFF2.y - f10) + fFloatValue);
        this.f22618a.lineTo(pointFF2.x + f5, (pointFF2.y + f10) - fFloatValue);
        if (fFloatValue > 0.0f) {
            RectF rectF = this.f22619b;
            float f11 = pointFF2.x + f5;
            float f12 = fFloatValue * 2.0f;
            float f13 = pointFF2.y + f10;
            rectF.set(f11 - f12, f13 - f12, f11, f13);
            this.f22618a.arcTo(this.f22619b, 0.0f, 90.0f, false);
        }
        this.f22618a.lineTo((pointFF2.x - f5) + fFloatValue, pointFF2.y + f10);
        if (fFloatValue > 0.0f) {
            RectF rectF2 = this.f22619b;
            float f14 = pointFF2.x - f5;
            float f15 = pointFF2.y + f10;
            float f16 = fFloatValue * 2.0f;
            rectF2.set(f14, f15 - f16, f16 + f14, f15);
            this.f22618a.arcTo(this.f22619b, 90.0f, 90.0f, false);
        }
        this.f22618a.lineTo(pointFF2.x - f5, (pointFF2.y - f10) + fFloatValue);
        if (fFloatValue > 0.0f) {
            RectF rectF3 = this.f22619b;
            float f17 = pointFF2.x - f5;
            float f18 = pointFF2.y - f10;
            float f19 = fFloatValue * 2.0f;
            rectF3.set(f17, f18, f17 + f19, f19 + f18);
            this.f22618a.arcTo(this.f22619b, 180.0f, 90.0f, false);
        }
        this.f22618a.lineTo((pointFF2.x + f5) - fFloatValue, pointFF2.y - f10);
        if (fFloatValue > 0.0f) {
            RectF rectF4 = this.f22619b;
            float f20 = pointFF2.x + f5;
            float f21 = fFloatValue * 2.0f;
            float f22 = pointFF2.y - f10;
            rectF4.set(f20 - f21, f22, f20, f21 + f22);
            this.f22618a.arcTo(this.f22619b, 270.0f, 90.0f, false);
        }
        this.f22618a.close();
        xg.a(this.f22618a, this.f22625h);
        this.f22626i = true;
        return this.f22618a;
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f22620c;
    }

    @Override // com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f22626i = false;
        this.f22621d.invalidateSelf();
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            ad adVar = list.get(i7);
            if (adVar instanceof pd) {
                pd pdVar = (pd) adVar;
                if (pdVar.f23023c == uf.a.Simultaneously) {
                    this.f22625h = pdVar;
                    pdVar.f23022b.add(this);
                }
            }
        }
    }
}
