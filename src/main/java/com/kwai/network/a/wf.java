package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class wf extends vf {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public qd<Float, Float> f23640w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<vf> f23641x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f23642y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f23643z;

    public wf(pc pcVar, yf yfVar, List<yf> list, nc ncVar) {
        int i7;
        vf vfVar;
        super(pcVar, yfVar);
        this.f23641x = new ArrayList();
        this.f23642y = new RectF();
        this.f23643z = new RectF();
        re reVarK = yfVar.k();
        if (reVarK != null) {
            qd<Float, Float> qdVarA = reVarK.a();
            this.f23640w = qdVarA;
            a(qdVarA);
            this.f23640w.a(this);
        } else {
            this.f23640w = null;
        }
        r.i iVar = new r.i(ncVar.c().size());
        int size = list.size() - 1;
        vf vfVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            yf yfVar2 = list.get(size);
            vf vfVarA = vf.a(yfVar2, pcVar, ncVar);
            if (vfVarA != null) {
                iVar.e(vfVarA.c().b(), vfVarA);
                if (vfVar2 != null) {
                    vfVar2.a(vfVarA);
                    vfVar2 = null;
                } else {
                    this.f23641x.add(0, vfVarA);
                    int iOrdinal = yfVar2.d().ordinal();
                    if (iOrdinal == 1 || iOrdinal == 2) {
                        vfVar2 = vfVarA;
                    }
                }
            }
            size--;
        }
        for (i7 = 0; i7 < iVar.g(); i7++) {
            vf vfVar3 = (vf) iVar.c(null, iVar.d(i7));
            if (vfVar3 != null && (vfVar = (vf) iVar.c(null, vfVar3.c().f())) != null) {
                vfVar3.b(vfVar);
            }
        }
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        this.f23498u.a(t10, ahVar);
        if (t10 == tc.f23321w) {
            if (ahVar == null) {
                this.f23640w = null;
                return;
            }
            fe feVar = new fe(ahVar);
            this.f23640w = feVar;
            this.f23497t.add(feVar);
        }
    }

    @Override // com.kwai.network.a.vf
    public void b(me meVar, int i7, List<me> list, me meVar2) {
        for (int i9 = 0; i9 < this.f23641x.size(); i9++) {
            this.f23641x.get(i9).a(meVar, i7, list, meVar2);
        }
    }

    @Override // com.kwai.network.a.vf
    public void b(Canvas canvas, Matrix matrix, int i7) {
        kc.a("CompositionLayer#draw");
        canvas.save();
        RectF rectF = this.f23643z;
        yf yfVar = this.f23492o;
        rectF.set(0.0f, 0.0f, yfVar.f23820o, yfVar.f23821p);
        matrix.mapRect(this.f23643z);
        for (int size = this.f23641x.size() - 1; size >= 0; size--) {
            if (!this.f23643z.isEmpty() ? canvas.clipRect(this.f23643z) : true) {
                this.f23641x.get(size).a(canvas, matrix, i7);
            }
        }
        canvas.restore();
        kc.c("CompositionLayer#draw");
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f23490m.set(matrix);
        this.f23490m.preConcat(this.f23498u.a());
        this.f23642y.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f23641x.size() - 1; size >= 0; size--) {
            this.f23641x.get(size).a(this.f23642y, this.f23490m);
            if (rectF.isEmpty()) {
                rectF.set(this.f23642y);
            } else {
                rectF.set(Math.min(rectF.left, this.f23642y.left), Math.min(rectF.top, this.f23642y.top), Math.max(rectF.right, this.f23642y.right), Math.max(rectF.bottom, this.f23642y.bottom));
            }
        }
    }

    @Override // com.kwai.network.a.vf
    public void b(float f5) {
        super.b(f5);
        if (this.f23640w != null) {
            f5 = ((long) (this.f23640w.f().floatValue() * 1000.0f)) / this.f23491n.f22992b.a();
        }
        yf yfVar = this.f23492o;
        float f10 = yfVar.f23818m;
        if (f10 != 0.0f) {
            f5 /= f10;
        }
        float fB = f5 - (yfVar.f23819n / yfVar.f23809b.b());
        for (int size = this.f23641x.size() - 1; size >= 0; size--) {
            this.f23641x.get(size).b(fB);
        }
    }
}
