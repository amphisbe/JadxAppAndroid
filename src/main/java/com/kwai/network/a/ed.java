package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ed implements cd, qd.a, id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f21999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f22000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vf f22001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<jd> f22003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qd<Integer, Integer> f22004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qd<Integer, Integer> f22005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public qd<ColorFilter, ColorFilter> f22006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final pc f22007i;

    public ed(pc pcVar, vf vfVar, qf qfVar) {
        Path path = new Path();
        this.f21999a = path;
        this.f22000b = new Paint(1);
        this.f22003e = new ArrayList();
        this.f22001c = vfVar;
        this.f22002d = qfVar.c();
        this.f22007i = pcVar;
        if (qfVar.a() == null || qfVar.d() == null) {
            this.f22004f = null;
            this.f22005g = null;
            return;
        }
        path.setFillType(qfVar.b());
        qd<Integer, Integer> qdVarA = qfVar.a().a();
        this.f22004f = qdVarA;
        qdVarA.a(this);
        vfVar.a(qdVarA);
        qd<Integer, Integer> qdVarA2 = qfVar.d().a();
        this.f22005g = qdVarA2;
        qdVarA2.a(this);
        vfVar.a(qdVarA2);
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f22007i.invalidateSelf();
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f22002d;
    }

    @Override // com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f21999a.reset();
        for (int i7 = 0; i7 < this.f22003e.size(); i7++) {
            this.f21999a.addPath(this.f22003e.get(i7).b(), matrix);
        }
        this.f21999a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        u8.a(meVar, i7, list, meVar2, this);
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
        for (int i7 = 0; i7 < list2.size(); i7++) {
            ad adVar = list2.get(i7);
            if (adVar instanceof jd) {
                this.f22003e.add((jd) adVar);
            }
        }
    }

    @Override // com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        qd<Integer, Integer> qdVar;
        if (t10 == tc.f23301a) {
            qdVar = this.f22004f;
        } else {
            if (t10 != tc.f23304d) {
                if (t10 == tc.f23322x) {
                    if (ahVar == null) {
                        this.f22006h = null;
                        return;
                    }
                    fe feVar = new fe(ahVar);
                    this.f22006h = feVar;
                    feVar.f23100a.add(this);
                    vf vfVar = this.f22001c;
                    vfVar.f23497t.add(this.f22006h);
                    return;
                }
                return;
            }
            qdVar = this.f22005g;
        }
        qdVar.a((ah<Integer>) ahVar);
    }

    @Override // com.kwai.network.a.cd
    public void a(Canvas canvas, Matrix matrix, int i7) {
        kc.a("FillContent#draw");
        this.f22000b.setColor(this.f22004f.f().intValue());
        this.f22000b.setAlpha(Math.max(0, Math.min(255, (int) ((((i7 / 255.0f) * this.f22005g.f().intValue()) / 100.0f) * 255.0f))));
        qd<ColorFilter, ColorFilter> qdVar = this.f22006h;
        if (qdVar != null) {
            this.f22000b.setColorFilter(qdVar.f());
        }
        this.f21999a.reset();
        for (int i9 = 0; i9 < this.f22003e.size(); i9++) {
            this.f21999a.addPath(this.f22003e.get(i9).b(), matrix);
        }
        canvas.drawPath(this.f21999a, this.f22000b);
        kc.c("FillContent#draw");
    }
}
