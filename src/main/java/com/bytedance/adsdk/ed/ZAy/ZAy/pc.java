package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pc implements TH, ys, ZAy.InterfaceC0052ZAy {
    private final List<JXf> CjQ;
    private final String HFI;
    private final com.bytedance.adsdk.ed.JEb JEb;
    private final Matrix JXf;
    private final Paint ZAy;
    private List<TH> cMH;
    private final RectF ed;
    private com.bytedance.adsdk.ed.ZAy.ed.NJ par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Path f17173pc;
    private final boolean qQ;
    private final RectF ys;

    public pc(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.NJ nj, com.bytedance.adsdk.ed.qQ qQVar) {
        this(jEb, zAy, nj.ZAy(), nj.JXf(), ZAy(jEb, qQVar, zAy, nj.ed()), ZAy(nj.ed()));
    }

    private static List<JXf> ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, List<com.bytedance.adsdk.ed.JXf.ed.JXf> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i7 = 0; i7 < list.size(); i7++) {
            JXf jXfZAy = list.get(i7).ZAy(jEb, qQVar, zAy);
            if (jXfZAy != null) {
                arrayList.add(jXfZAy);
            }
        }
        return arrayList;
    }

    private boolean ys() {
        int i7 = 0;
        for (int i9 = 0; i9 < this.CjQ.size(); i9++) {
            if ((this.CjQ.get(i9) instanceof ys) && (i7 = i7 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public Matrix JXf() {
        com.bytedance.adsdk.ed.ZAy.ed.NJ nj = this.par;
        if (nj != null) {
            return nj.pc();
        }
        this.JXf.reset();
        return this.JXf;
    }

    public List<TH> ed() {
        if (this.cMH == null) {
            this.cMH = new ArrayList();
            for (int i7 = 0; i7 < this.CjQ.size(); i7++) {
                JXf jXf = this.CjQ.get(i7);
                if (jXf instanceof TH) {
                    this.cMH.add((TH) jXf);
                }
            }
        }
        return this.cMH;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.TH
    public Path pc() {
        this.JXf.reset();
        com.bytedance.adsdk.ed.ZAy.ed.NJ nj = this.par;
        if (nj != null) {
            this.JXf.set(nj.pc());
        }
        this.f17173pc.reset();
        if (this.qQ) {
            return this.f17173pc;
        }
        for (int size = this.CjQ.size() - 1; size >= 0; size--) {
            JXf jXf = this.CjQ.get(size);
            if (jXf instanceof TH) {
                this.f17173pc.addPath(((TH) jXf).pc(), this.JXf);
            }
        }
        return this.f17173pc;
    }

    public pc(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, String str, boolean z3, List<JXf> list, com.bytedance.adsdk.ed.JXf.ZAy.QgL qgL) {
        this.ZAy = new com.bytedance.adsdk.ed.ZAy.ZAy();
        this.ed = new RectF();
        this.JXf = new Matrix();
        this.f17173pc = new Path();
        this.ys = new RectF();
        this.HFI = str;
        this.JEb = jEb;
        this.qQ = z3;
        this.CjQ = list;
        if (qgL != null) {
            com.bytedance.adsdk.ed.ZAy.ed.NJ njCMH = qgL.cMH();
            this.par = njCMH;
            njCMH.ZAy(zAy);
            this.par.ZAy(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            JXf jXf = list.get(size);
            if (jXf instanceof cMH) {
                arrayList.add((cMH) jXf);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((cMH) arrayList.get(size2)).ZAy(list.listIterator(list.size()));
        }
    }

    public static com.bytedance.adsdk.ed.JXf.ZAy.QgL ZAy(List<com.bytedance.adsdk.ed.JXf.ed.JXf> list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            com.bytedance.adsdk.ed.JXf.ed.JXf jXf = list.get(i7);
            if (jXf instanceof com.bytedance.adsdk.ed.JXf.ZAy.QgL) {
                return (com.bytedance.adsdk.ed.JXf.ZAy.QgL) jXf;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        this.JEb.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
        ArrayList arrayList = new ArrayList(this.CjQ.size() + list.size());
        arrayList.addAll(list);
        for (int size = this.CjQ.size() - 1; size >= 0; size--) {
            JXf jXf = this.CjQ.get(size);
            jXf.ZAy(arrayList, this.CjQ.subList(0, size));
            arrayList.add(jXf);
        }
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(Canvas canvas, Matrix matrix, int i7) {
        if (this.qQ) {
            return;
        }
        this.JXf.set(matrix);
        com.bytedance.adsdk.ed.ZAy.ed.NJ nj = this.par;
        if (nj != null) {
            this.JXf.preConcat(nj.pc());
            i7 = (int) (((((this.par.ZAy() == null ? 100 : this.par.ZAy().qQ().intValue()) / 100.0f) * i7) / 255.0f) * 255.0f);
        }
        boolean z3 = this.JEb.JEb() && ys() && i7 != 255;
        if (z3) {
            this.ed.set(0.0f, 0.0f, 0.0f, 0.0f);
            ZAy(this.ed, this.JXf, true);
            this.ZAy.setAlpha(i7);
            com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.ed, this.ZAy);
        }
        if (z3) {
            i7 = 255;
        }
        for (int size = this.CjQ.size() - 1; size >= 0; size--) {
            JXf jXf = this.CjQ.get(size);
            if (jXf instanceof ys) {
                ((ys) jXf).ZAy(canvas, this.JXf, i7);
            }
        }
        if (z3) {
            canvas.restore();
        }
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        this.JXf.set(matrix);
        com.bytedance.adsdk.ed.ZAy.ed.NJ nj = this.par;
        if (nj != null) {
            this.JXf.preConcat(nj.pc());
        }
        this.ys.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.CjQ.size() - 1; size >= 0; size--) {
            JXf jXf = this.CjQ.get(size);
            if (jXf instanceof ys) {
                ((ys) jXf).ZAy(this.ys, this.JXf, z3);
                rectF.union(this.ys);
            }
        }
    }
}
