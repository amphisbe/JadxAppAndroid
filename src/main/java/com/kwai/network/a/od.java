package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class od extends zc {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final vf f22934o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f22935p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final qd<Integer, Integer> f22936q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public qd<ColorFilter, ColorFilter> f22937r;

    public od(pc pcVar, vf vfVar, tf tfVar) {
        super(pcVar, vfVar, tfVar.a().a(), tfVar.d().a(), tfVar.f(), tfVar.h(), tfVar.i(), tfVar.e(), tfVar.c());
        this.f22934o = vfVar;
        this.f22935p = tfVar.g();
        qd<Integer, Integer> qdVarA = tfVar.b().a();
        this.f22936q = qdVarA;
        qdVarA.a(this);
        vfVar.a(qdVarA);
    }

    @Override // com.kwai.network.a.zc, com.kwai.network.a.cd
    public void a(Canvas canvas, Matrix matrix, int i7) {
        this.f23919i.setColor(this.f22936q.f().intValue());
        qd<ColorFilter, ColorFilter> qdVar = this.f22937r;
        if (qdVar != null) {
            this.f23919i.setColorFilter(qdVar.f());
        }
        super.a(canvas, matrix, i7);
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f22935p;
    }

    @Override // com.kwai.network.a.zc, com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        super.a(t10, ahVar);
        if (t10 == tc.f23302b) {
            this.f22936q.a((ah<Integer>) ahVar);
            return;
        }
        if (t10 == tc.f23322x) {
            if (ahVar == null) {
                this.f22937r = null;
                return;
            }
            fe feVar = new fe(ahVar);
            this.f22937r = feVar;
            feVar.f23100a.add(this);
            vf vfVar = this.f22934o;
            vfVar.f23497t.add(this.f22936q);
        }
    }
}
