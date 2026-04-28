package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class NJ implements TH, cMH, par, ys, ZAy.InterfaceC0052ZAy {
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> CjQ;
    private final boolean HFI;
    private final com.bytedance.adsdk.ed.ZAy.ed.NJ JEb;
    private final com.bytedance.adsdk.ed.JEb JXf;
    private pc cMH;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.JXf.ZAy f17166pc;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> qQ;
    private final String ys;
    private final Matrix ZAy = new Matrix();
    private final Path ed = new Path();

    public NJ(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.QgL qgL) {
        this.JXf = jEb;
        this.f17166pc = zAy;
        this.ys = qgL.ZAy();
        this.HFI = qgL.ys();
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy = qgL.ed().ZAy();
        this.qQ = ZAy;
        zAy.ZAy(ZAy);
        ZAy.ZAy(this);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy2 = qgL.JXf().ZAy();
        this.CjQ = ZAy2;
        zAy.ZAy(ZAy2);
        ZAy2.ZAy(this);
        com.bytedance.adsdk.ed.ZAy.ed.NJ njCMH = qgL.pc().cMH();
        this.JEb = njCMH;
        njCMH.ZAy(zAy);
        njCMH.ZAy(this);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.cMH
    public void ZAy(ListIterator<JXf> listIterator) {
        if (this.cMH != null) {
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
        this.cMH = new pc(this.JXf, this.f17166pc, "Repeater", this.HFI, arrayList, null);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.TH
    public Path pc() {
        Path pathPc = this.cMH.pc();
        this.ed.reset();
        float fFloatValue = this.qQ.qQ().floatValue();
        float fFloatValue2 = this.CjQ.qQ().floatValue();
        for (int i7 = ((int) fFloatValue) - 1; i7 >= 0; i7--) {
            this.ZAy.set(this.JEb.ed(i7 + fFloatValue2));
            this.ed.addPath(pathPc, this.ZAy);
        }
        return this.ed;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
        this.cMH.ZAy(list, list2);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(Canvas canvas, Matrix matrix, int i7) {
        float fFloatValue = this.qQ.qQ().floatValue();
        float fFloatValue2 = this.CjQ.qQ().floatValue();
        float fFloatValue3 = this.JEb.ed().qQ().floatValue() / 100.0f;
        float fFloatValue4 = this.JEb.JXf().qQ().floatValue() / 100.0f;
        for (int i9 = ((int) fFloatValue) - 1; i9 >= 0; i9--) {
            this.ZAy.set(matrix);
            float f5 = i9;
            this.ZAy.preConcat(this.JEb.ed(f5 + fFloatValue2));
            this.cMH.ZAy(canvas, this.ZAy, (int) (com.bytedance.adsdk.ed.HFI.ys.ZAy(fFloatValue3, fFloatValue4, f5 / fFloatValue) * i7));
        }
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        this.cMH.ZAy(rectF, matrix, z3);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        this.JXf.invalidateSelf();
    }
}
