package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class bd implements cd, jd, qd.a, ne {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f21811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f21812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f21813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<ad> f21815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final pc f21816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public ee f21817g;

    public bd(pc pcVar, vf vfVar, rf rfVar) {
        this(pcVar, vfVar, rfVar.b(), a(pcVar, vfVar, rfVar.a()), a(rfVar.a()));
    }

    @Nullable
    public static bf a(List<ff> list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            ff ffVar = list.get(i7);
            if (ffVar instanceof bf) {
                return (bf) ffVar;
            }
        }
        return null;
    }

    @Override // com.kwai.network.a.jd
    public Path b() {
        this.f21811a.reset();
        ee eeVar = this.f21817g;
        if (eeVar != null) {
            this.f21811a.set(eeVar.a());
        }
        this.f21812b.reset();
        for (int size = this.f21815e.size() - 1; size >= 0; size--) {
            ad adVar = this.f21815e.get(size);
            if (adVar instanceof jd) {
                this.f21812b.addPath(((jd) adVar).b(), this.f21811a);
            }
        }
        return this.f21812b;
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f21814d;
    }

    public bd(pc pcVar, vf vfVar, String str, List<ad> list, @Nullable bf bfVar) {
        this.f21811a = new Matrix();
        this.f21812b = new Path();
        this.f21813c = new RectF();
        this.f21814d = str;
        this.f21816f = pcVar;
        this.f21815e = list;
        if (bfVar != null) {
            ee eeVarA = bfVar.a();
            this.f21817g = eeVarA;
            eeVarA.a(vfVar);
            this.f21817g.a(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            ad adVar = list.get(size);
            if (adVar instanceof hd) {
                arrayList.add((hd) adVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((hd) arrayList.get(size2)).a(list.listIterator(list.size()));
        }
    }

    public static List<ad> a(pc pcVar, vf vfVar, List<ff> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i7 = 0; i7 < list.size(); i7++) {
            ad adVarA = list.get(i7).a(pcVar, vfVar);
            if (adVarA != null) {
                arrayList.add(adVarA);
            }
        }
        return arrayList;
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f21816f.invalidateSelf();
    }

    @Override // com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f21811a.set(matrix);
        ee eeVar = this.f21817g;
        if (eeVar != null) {
            this.f21811a.preConcat(eeVar.a());
        }
        this.f21813c.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f21815e.size() - 1; size >= 0; size--) {
            ad adVar = this.f21815e.get(size);
            if (adVar instanceof cd) {
                ((cd) adVar).a(this.f21813c, this.f21811a);
                if (rectF.isEmpty()) {
                    rectF.set(this.f21813c);
                } else {
                    rectF.set(Math.min(rectF.left, this.f21813c.left), Math.min(rectF.top, this.f21813c.top), Math.max(rectF.right, this.f21813c.right), Math.max(rectF.bottom, this.f21813c.bottom));
                }
            }
        }
    }

    @Override // com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        ee eeVar = this.f21817g;
        if (eeVar != null) {
            eeVar.a(t10, ahVar);
        }
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
        ArrayList arrayList = new ArrayList(this.f21815e.size() + list.size());
        arrayList.addAll(list);
        for (int size = this.f21815e.size() - 1; size >= 0; size--) {
            ad adVar = this.f21815e.get(size);
            adVar.a(arrayList, this.f21815e.subList(0, size));
            arrayList.add(adVar);
        }
    }

    @Override // com.kwai.network.a.cd
    public void a(Canvas canvas, Matrix matrix, int i7) {
        this.f21811a.set(matrix);
        ee eeVar = this.f21817g;
        if (eeVar != null) {
            this.f21811a.preConcat(eeVar.a());
            i7 = (int) ((((this.f21817g.f22013f.f().intValue() / 100.0f) * i7) / 255.0f) * 255.0f);
        }
        for (int size = this.f21815e.size() - 1; size >= 0; size--) {
            ad adVar = this.f21815e.get(size);
            if (adVar instanceof cd) {
                ((cd) adVar).a(canvas, this.f21811a, i7);
            }
        }
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        if (meVar.c(this.f21814d, i7)) {
            if (!"__container".equals(this.f21814d)) {
                meVar2 = meVar2.a(this.f21814d);
                if (meVar.a(this.f21814d, i7)) {
                    list.add(meVar2.a(this));
                }
            }
            if (meVar.d(this.f21814d, i7)) {
                int iB = meVar.b(this.f21814d, i7) + i7;
                for (int i9 = 0; i9 < this.f21815e.size(); i9++) {
                    ad adVar = this.f21815e.get(i9);
                    if (adVar instanceof ne) {
                        ((ne) adVar).a(meVar, iB, list, meVar2);
                    }
                }
            }
        }
    }
}
