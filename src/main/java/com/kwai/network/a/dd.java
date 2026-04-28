package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;
import com.kwai.network.a.uf;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class dd implements jd, qd.a, id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f21944a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pc f21946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qd<?, PointF> f21947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qd<?, PointF> f21948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ef f21949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public pd f21950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21951h;

    public dd(pc pcVar, vf vfVar, ef efVar) {
        this.f21945b = efVar.a();
        this.f21946c = pcVar;
        qd<PointF, PointF> qdVarA = efVar.c().a();
        this.f21947d = qdVarA;
        qd<PointF, PointF> qdVarA2 = efVar.b().a();
        this.f21948e = qdVarA2;
        this.f21949f = efVar;
        vfVar.a(qdVarA);
        vfVar.a(qdVarA2);
        qdVarA.a(this);
        qdVarA2.a(this);
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        u8.a(meVar, i7, list, meVar2, this);
    }

    @Override // com.kwai.network.a.jd
    public Path b() {
        if (this.f21951h) {
            return this.f21944a;
        }
        this.f21944a.reset();
        PointF pointFF = this.f21947d.f();
        float f5 = pointFF.x / 2.0f;
        float f10 = pointFF.y / 2.0f;
        float f11 = f5 * 0.55228f;
        float f12 = 0.55228f * f10;
        this.f21944a.reset();
        if (this.f21949f.f22019d) {
            float f13 = -f10;
            this.f21944a.moveTo(0.0f, f13);
            float f14 = 0.0f - f11;
            float f15 = -f5;
            float f16 = 0.0f - f12;
            this.f21944a.cubicTo(f14, f13, f15, f16, f15, 0.0f);
            float f17 = f12 + 0.0f;
            this.f21944a.cubicTo(f15, f17, f14, f10, 0.0f, f10);
            float f18 = f11 + 0.0f;
            this.f21944a.cubicTo(f18, f10, f5, f17, f5, 0.0f);
            this.f21944a.cubicTo(f5, f16, f18, f13, 0.0f, f13);
        } else {
            float f19 = -f10;
            this.f21944a.moveTo(0.0f, f19);
            float f20 = f11 + 0.0f;
            float f21 = 0.0f - f12;
            this.f21944a.cubicTo(f20, f19, f5, f21, f5, 0.0f);
            float f22 = f12 + 0.0f;
            this.f21944a.cubicTo(f5, f22, f20, f10, 0.0f, f10);
            float f23 = 0.0f - f11;
            float f24 = -f5;
            this.f21944a.cubicTo(f23, f10, f24, f22, f24, 0.0f);
            this.f21944a.cubicTo(f24, f21, f23, f19, 0.0f, f19);
        }
        PointF pointFF2 = this.f21948e.f();
        this.f21944a.offset(pointFF2.x, pointFF2.y);
        this.f21944a.close();
        xg.a(this.f21944a, this.f21950g);
        this.f21951h = true;
        return this.f21944a;
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f21945b;
    }

    @Override // com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        qd<?, PointF> qdVar;
        if (t10 == tc.f23307g) {
            qdVar = this.f21947d;
        } else if (t10 != tc.f23308h) {
            return;
        } else {
            qdVar = this.f21948e;
        }
        qdVar.a((ah<PointF>) ahVar);
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f21951h = false;
        this.f21946c.invalidateSelf();
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            ad adVar = list.get(i7);
            if (adVar instanceof pd) {
                pd pdVar = (pd) adVar;
                if (pdVar.f23023c == uf.a.Simultaneously) {
                    this.f21950g = pdVar;
                    pdVar.f23022b.add(this);
                }
            }
        }
    }
}
