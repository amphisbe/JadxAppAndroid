package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public class md implements cd, jd, hd, qd.a, id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f22707a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f22708b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pc f22709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf f22710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qd<Float, Float> f22712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qd<Float, Float> f22713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ee f22714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bd f22715i;

    public md(pc pcVar, vf vfVar, of ofVar) {
        this.f22709c = pcVar;
        this.f22710d = vfVar;
        this.f22711e = ofVar.b();
        qd<Float, Float> qdVarA = ofVar.a().a();
        this.f22712f = qdVarA;
        vfVar.a(qdVarA);
        qdVarA.a(this);
        qd<Float, Float> qdVarA2 = ofVar.c().a();
        this.f22713g = qdVarA2;
        vfVar.a(qdVarA2);
        qdVarA2.a(this);
        ee eeVarA = ofVar.d().a();
        this.f22714h = eeVarA;
        eeVarA.a(vfVar);
        eeVarA.a(this);
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f22709c.invalidateSelf();
    }

    @Override // com.kwai.network.a.jd
    public Path b() {
        Path pathB = this.f22715i.b();
        this.f22708b.reset();
        float fFloatValue = this.f22712f.f().floatValue();
        float fFloatValue2 = this.f22713g.f().floatValue();
        for (int i7 = ((int) fFloatValue) - 1; i7 >= 0; i7--) {
            this.f22707a.set(this.f22714h.a(i7 + fFloatValue2));
            this.f22708b.addPath(pathB, this.f22707a);
        }
        return this.f22708b;
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f22711e;
    }

    @Override // com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f22715i.a(rectF, matrix);
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        u8.a(meVar, i7, list, meVar2, this);
    }

    @Override // com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        qd<Float, Float> qdVar;
        if (this.f22714h.a(t10, ahVar)) {
            return;
        }
        if (t10 == tc.f23311m) {
            qdVar = this.f22712f;
        } else if (t10 != tc.f23312n) {
            return;
        } else {
            qdVar = this.f22713g;
        }
        qdVar.a((ah<Float>) ahVar);
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
        this.f22715i.a(list, list2);
    }

    @Override // com.kwai.network.a.hd
    public void a(ListIterator<ad> listIterator) {
        if (this.f22715i != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f22715i = new bd(this.f22709c, this.f22710d, "Repeater", arrayList, null);
    }

    @Override // com.kwai.network.a.cd
    public void a(Canvas canvas, Matrix matrix, int i7) {
        float fFloatValue = this.f22712f.f().floatValue();
        float fFloatValue2 = this.f22713g.f().floatValue();
        float fFloatValue3 = this.f22714h.f22014g.f().floatValue() / 100.0f;
        float fFloatValue4 = this.f22714h.f22015h.f().floatValue() / 100.0f;
        for (int i9 = ((int) fFloatValue) - 1; i9 >= 0; i9--) {
            this.f22707a.set(matrix);
            float f5 = i9;
            this.f22707a.preConcat(this.f22714h.a(f5 + fFloatValue2));
            this.f22715i.a(canvas, this.f22707a, (int) (u8.a(fFloatValue3, fFloatValue4, f5 / fFloatValue) * i7));
        }
    }
}
