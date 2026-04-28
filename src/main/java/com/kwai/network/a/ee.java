package com.kwai.network.a;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;

/* JADX INFO: loaded from: classes3.dex */
public class ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f22008a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qd<PointF, PointF> f22009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qd<?, PointF> f22010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qd<bh, bh> f22011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qd<Float, Float> f22012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qd<Integer, Integer> f22013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final qd<?, Float> f22014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final qd<?, Float> f22015h;

    public ee(bf bfVar) {
        this.f22009b = bfVar.b().a();
        this.f22010c = bfVar.e().a();
        this.f22011d = bfVar.g().a();
        this.f22012e = bfVar.f().a();
        this.f22013f = bfVar.d().a();
        if (bfVar.h() != null) {
            this.f22014g = bfVar.h().a();
        } else {
            this.f22014g = null;
        }
        if (bfVar.c() != null) {
            this.f22015h = bfVar.c().a();
        } else {
            this.f22015h = null;
        }
    }

    public <T> boolean a(T t10, @Nullable ah<T> ahVar) {
        qd qdVar;
        qd<?, Float> qdVar2;
        if (t10 == tc.f23305e) {
            qdVar = this.f22009b;
        } else if (t10 == tc.f23306f) {
            qdVar = this.f22010c;
        } else if (t10 == tc.f23309i) {
            qdVar = this.f22011d;
        } else if (t10 == tc.j) {
            qdVar = this.f22012e;
        } else if (t10 == tc.f23303c) {
            qdVar = this.f22013f;
        } else {
            if (t10 == tc.f23319u && (qdVar2 = this.f22014g) != null) {
                qdVar2.a((ah<Float>) ahVar);
                return true;
            }
            if (t10 != tc.f23320v || (qdVar = this.f22015h) == null) {
                return false;
            }
        }
        qdVar.a(ahVar);
        return true;
    }

    public void a(vf vfVar) {
        vfVar.f23497t.add(this.f22009b);
        vfVar.f23497t.add(this.f22010c);
        vfVar.f23497t.add(this.f22011d);
        vfVar.f23497t.add(this.f22012e);
        vfVar.f23497t.add(this.f22013f);
        qd<?, Float> qdVar = this.f22014g;
        if (qdVar != null) {
            vfVar.f23497t.add(qdVar);
        }
        qd<?, Float> qdVar2 = this.f22015h;
        if (qdVar2 != null) {
            vfVar.f23497t.add(qdVar2);
        }
    }

    public void a(qd.a aVar) {
        this.f22009b.f23100a.add(aVar);
        this.f22010c.f23100a.add(aVar);
        this.f22011d.f23100a.add(aVar);
        this.f22012e.f23100a.add(aVar);
        this.f22013f.f23100a.add(aVar);
        qd<?, Float> qdVar = this.f22014g;
        if (qdVar != null) {
            qdVar.f23100a.add(aVar);
        }
        qd<?, Float> qdVar2 = this.f22015h;
        if (qdVar2 != null) {
            qdVar2.f23100a.add(aVar);
        }
    }

    public Matrix a() {
        this.f22008a.reset();
        PointF pointFF = this.f22010c.f();
        float f5 = pointFF.x;
        if (f5 != 0.0f || pointFF.y != 0.0f) {
            this.f22008a.preTranslate(f5, pointFF.y);
        }
        float fFloatValue = this.f22012e.f().floatValue();
        if (fFloatValue != 0.0f) {
            this.f22008a.preRotate(fFloatValue);
        }
        bh bhVarF = this.f22011d.f();
        float f10 = bhVarF.f21833a;
        if (f10 != 1.0f || bhVarF.f21834b != 1.0f) {
            this.f22008a.preScale(f10, bhVarF.f21834b);
        }
        PointF pointFF2 = this.f22009b.f();
        float f11 = pointFF2.x;
        if (f11 != 0.0f || pointFF2.y != 0.0f) {
            this.f22008a.preTranslate(-f11, -pointFF2.y);
        }
        return this.f22008a;
    }

    public Matrix a(float f5) {
        PointF pointFF = this.f22010c.f();
        PointF pointFF2 = this.f22009b.f();
        bh bhVarF = this.f22011d.f();
        float fFloatValue = this.f22012e.f().floatValue();
        this.f22008a.reset();
        this.f22008a.preTranslate(pointFF.x * f5, pointFF.y * f5);
        double d9 = f5;
        this.f22008a.preScale((float) Math.pow(bhVarF.f21833a, d9), (float) Math.pow(bhVarF.f21834b, d9));
        this.f22008a.preRotate(fFloatValue * f5, pointFF2.x, pointFF2.y);
        return this.f22008a;
    }
}
