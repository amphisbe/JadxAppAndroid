package com.bytedance.adsdk.ed.JXf.JXf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.bytedance.adsdk.ed.JXf.JXf.ys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ZAy {
    private final List<ZAy> CjQ;
    private final RectF JEb;
    private boolean QgL;
    private final RectF cMH;
    private final Paint par;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> qQ;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.JXf.JXf.ed$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ys.ed.values().length];
            ZAy = iArr;
            try {
                iArr[ys.ed.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ys.ed.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ed(com.bytedance.adsdk.ed.JEb jEb, ys ysVar, List<ys> list, com.bytedance.adsdk.ed.qQ qQVar, Context context) {
        int i7;
        ZAy zAy;
        ys.ed edVarQgL;
        int i9;
        super(jEb, ysVar);
        this.CjQ = new ArrayList();
        this.JEb = new RectF();
        this.cMH = new RectF();
        this.par = new Paint();
        this.QgL = true;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVarNZD = ysVar.nZD();
        if (edVarNZD != null) {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy = edVarNZD.ZAy();
            this.qQ = ZAy;
            ZAy(ZAy);
            this.qQ.ZAy(this);
        } else {
            this.qQ = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(qQVar.TH().size());
        int size = list.size() - 1;
        ZAy zAy2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            ys ysVar2 = list.get(size);
            ZAy ZAy2 = ZAy.ZAy(this, ysVar2, jEb, qQVar, context);
            if (ZAy2 != null) {
                longSparseArray.put(ZAy2.ed().ys(), ZAy2);
                if (zAy2 != null) {
                    zAy2.ZAy(ZAy2);
                    zAy2 = null;
                } else {
                    this.CjQ.add(0, ZAy2);
                    if (ysVar2 != null && (edVarQgL = ysVar2.QgL()) != null && ((i9 = AnonymousClass1.ZAy[edVarQgL.ordinal()]) == 1 || i9 == 2)) {
                        zAy2 = ZAy2;
                    }
                }
            }
            size--;
        }
        for (i7 = 0; i7 < longSparseArray.size(); i7++) {
            ZAy zAy3 = (ZAy) longSparseArray.get(longSparseArray.keyAt(i7));
            if (zAy3 != null && (zAy = (ZAy) longSparseArray.get(zAy3.ed().TH())) != null) {
                zAy3.ed(zAy);
            }
        }
    }

    public List<ZAy> QgL() {
        return this.CjQ;
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ZAy(boolean z3) {
        super.ZAy(z3);
        Iterator<ZAy> it = this.CjQ.iterator();
        while (it.hasNext()) {
            it.next().ZAy(z3);
        }
    }

    public void ed(boolean z3) {
        this.QgL = z3;
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ed(Canvas canvas, Matrix matrix, int i7) {
        super.ed(canvas, matrix, i7);
        com.bytedance.adsdk.ed.ys.ZAy("CompositionLayer#draw");
        this.cMH.set(0.0f, 0.0f, this.JXf.CjQ(), this.JXf.JEb());
        matrix.mapRect(this.cMH);
        boolean z3 = this.ed.JEb() && this.CjQ.size() > 1 && i7 != 255;
        if (z3) {
            this.par.setAlpha(i7);
            com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.cMH, this.par);
        } else {
            canvas.save();
        }
        if (z3) {
            i7 = 255;
        }
        for (int size = this.CjQ.size() - 1; size >= 0; size--) {
            if (((this.QgL || !"__container".equals(this.JXf.HFI())) && !this.cMH.isEmpty()) ? canvas.clipRect(this.cMH) : true) {
                this.CjQ.get(size).ZAy(canvas, matrix, i7);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.ed.ys.ed("CompositionLayer#draw");
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy, com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        super.ZAy(rectF, matrix, z3);
        for (int size = this.CjQ.size() - 1; size >= 0; size--) {
            this.JEb.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.CjQ.get(size).ZAy(this.JEb, this.ZAy, true);
            rectF.union(this.JEb);
        }
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ZAy(float f5) {
        super.ZAy(f5);
        if (this.qQ != null) {
            f5 = ((this.JXf.ZAy().QgL() * this.qQ.qQ().floatValue()) - this.JXf.ZAy().HFI()) / (this.ed.Vgq().uLe() + 0.01f);
        }
        if (this.qQ == null) {
            f5 -= this.JXf.JXf();
        }
        if (this.JXf.ed() != 0.0f && !"__container".equals(this.JXf.HFI())) {
            f5 /= this.JXf.ed();
        }
        for (int size = this.CjQ.size() - 1; size >= 0; size--) {
            this.CjQ.get(size).ZAy(f5);
        }
    }
}
