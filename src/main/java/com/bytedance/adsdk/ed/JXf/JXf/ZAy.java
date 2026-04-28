package com.bytedance.adsdk.ed.JXf.JXf;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.bytedance.adsdk.ed.JXf.JXf.ys;
import com.bytedance.adsdk.ed.JXf.ed.CjQ;
import com.bytedance.adsdk.ed.JXf.ed.bzE;
import com.bytedance.adsdk.ed.ZAy.ed.NJ;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy implements com.bytedance.adsdk.ed.ZAy.ZAy.ys, ZAy.InterfaceC0052ZAy {
    private final RectF GEA;
    BlurMaskFilter HFI;
    final ys JXf;
    private final RectF NJ;
    private final Paint QgL;
    private final Matrix RMZ;
    private final Paint TH;
    private final String VN;
    private final List<com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, ?>> Vgq;
    private final RectF YF;
    final Matrix ZAy;
    private boolean Ztl;
    private final RectF blP;
    private final Paint bzE;
    final com.bytedance.adsdk.ed.JEb ed;
    private float gp;
    private ZAy hjQ;
    private Paint lU;
    private com.bytedance.adsdk.ed.ZAy.ed.pc lw;
    private com.bytedance.adsdk.ed.ZAy.ed.CjQ nZD;
    private final Paint par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final NJ f17134pc;
    private boolean uH;
    private final RectF uLe;
    private ZAy ycf;
    float ys;
    private List<ZAy> zJF;
    private final Path qQ = new Path();
    private final Matrix CjQ = new Matrix();
    private final Matrix JEb = new Matrix();
    private final Paint cMH = new com.bytedance.adsdk.ed.ZAy.ZAy(1);

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.JXf.JXf.ZAy$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] ZAy;
        static final /* synthetic */ int[] ed;

        static {
            int[] iArr = new int[CjQ.ZAy.values().length];
            ed = iArr;
            try {
                iArr[CjQ.ZAy.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ed[CjQ.ZAy.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ed[CjQ.ZAy.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ed[CjQ.ZAy.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ys.ZAy.values().length];
            ZAy = iArr2;
            try {
                iArr2[ys.ZAy.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ZAy[ys.ZAy.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ZAy[ys.ZAy.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ZAy[ys.ZAy.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ZAy[ys.ZAy.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ZAy[ys.ZAy.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ZAy[ys.ZAy.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public ZAy(com.bytedance.adsdk.ed.JEb jEb, ys ysVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.par = new com.bytedance.adsdk.ed.ZAy.ZAy(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.QgL = new com.bytedance.adsdk.ed.ZAy.ZAy(1, mode2);
        com.bytedance.adsdk.ed.ZAy.ZAy zAy = new com.bytedance.adsdk.ed.ZAy.ZAy(1);
        this.TH = zAy;
        this.bzE = new com.bytedance.adsdk.ed.ZAy.ZAy(PorterDuff.Mode.CLEAR);
        this.GEA = new RectF();
        this.NJ = new RectF();
        this.uLe = new RectF();
        this.YF = new RectF();
        this.blP = new RectF();
        this.ZAy = new Matrix();
        this.Vgq = new ArrayList();
        this.uH = true;
        this.ys = 0.0f;
        this.RMZ = new Matrix();
        this.gp = 1.0f;
        this.ed = jEb;
        this.JXf = ysVar;
        this.VN = ysVar.HFI() + "#draw";
        if (ysVar.QgL() == ys.ed.INVERT) {
            zAy.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            zAy.setXfermode(new PorterDuffXfermode(mode));
        }
        NJ njCMH = ysVar.GEA().cMH();
        this.f17134pc = njCMH;
        njCMH.ZAy((ZAy.InterfaceC0052ZAy) this);
        if (ysVar.cMH() != null && !ysVar.cMH().isEmpty()) {
            com.bytedance.adsdk.ed.ZAy.ed.CjQ cjQ = new com.bytedance.adsdk.ed.ZAy.ed.CjQ(ysVar.cMH());
            this.nZD = cjQ;
            Iterator<com.bytedance.adsdk.ed.ZAy.ed.ZAy<bzE, Path>> it = cjQ.ed().iterator();
            while (it.hasNext()) {
                it.next().ZAy(this);
            }
            for (com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy2 : this.nZD.JXf()) {
                ZAy(zAy2);
                zAy2.ZAy(this);
            }
        }
        QgL();
    }

    private void GEA() {
        if (this.zJF != null) {
            return;
        }
        if (this.ycf == null) {
            this.zJF = Collections.emptyList();
            return;
        }
        this.zJF = new ArrayList();
        for (ZAy zAy = this.ycf; zAy != null; zAy = zAy.ycf) {
            this.zJF.add(zAy);
        }
    }

    private void QgL() {
        if (this.JXf.pc().isEmpty()) {
            ed(true);
            return;
        }
        com.bytedance.adsdk.ed.ZAy.ed.pc pcVar = new com.bytedance.adsdk.ed.ZAy.ed.pc(this.JXf.pc());
        this.lw = pcVar;
        pcVar.ZAy();
        this.lw.ZAy(new ZAy.InterfaceC0052ZAy() { // from class: com.bytedance.adsdk.ed.JXf.JXf.ZAy.1
            @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
            public void ZAy() {
                ZAy zAy = ZAy.this;
                zAy.ed(zAy.lw.JEb() == 1.0f);
            }
        });
        ed(this.lw.qQ().floatValue() == 1.0f);
        ZAy(this.lw);
    }

    private void TH() {
        this.ed.invalidateSelf();
    }

    private boolean bzE() {
        if (this.nZD.ed().isEmpty()) {
            return false;
        }
        for (int i7 = 0; i7 < this.nZD.ZAy().size(); i7++) {
            if (this.nZD.ZAy().get(i7).ZAy() != CjQ.ZAy.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public boolean CjQ() {
        return this.uH;
    }

    public float HFI() {
        return this.gp;
    }

    public String JEb() {
        return this.JXf.HFI();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<com.bytedance.adsdk.ed.ZAy.ZAy.JXf> list, List<com.bytedance.adsdk.ed.ZAy.ZAy.JXf> list2) {
    }

    public com.bytedance.adsdk.ed.JXf.ed.ZAy cMH() {
        return this.JXf.hjQ();
    }

    public ys ed() {
        return this.JXf;
    }

    public com.bytedance.adsdk.ed.ys.cMH par() {
        return this.JXf.ycf();
    }

    public Matrix pc() {
        return this.RMZ;
    }

    public boolean qQ() {
        com.bytedance.adsdk.ed.ZAy.ed.CjQ cjQ = this.nZD;
        return (cjQ == null || cjQ.ed().isEmpty()) ? false : true;
    }

    public String ys() {
        ys ysVar = this.JXf;
        if (ysVar != null) {
            return ysVar.qQ();
        }
        return null;
    }

    private void pc(Canvas canvas, Matrix matrix, com.bytedance.adsdk.ed.ZAy.ed.ZAy<bzE, Path> zAy, com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy2) {
        com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.GEA, this.par);
        this.qQ.set(zAy.qQ());
        this.qQ.transform(matrix);
        this.cMH.setAlpha((int) (zAy2.qQ().intValue() * 2.55f));
        canvas.drawPath(this.qQ, this.cMH);
        canvas.restore();
    }

    public boolean JXf() {
        return this.hjQ != null;
    }

    public void ed(ZAy zAy) {
        this.ycf = zAy;
    }

    private void JXf(float f5) {
        this.ed.Vgq().JXf().ZAy(this.JXf.HFI(), f5);
    }

    public static ZAy ZAy(ed edVar, ys ysVar, com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, Context context) {
        switch (AnonymousClass2.ZAy[ysVar.par().ordinal()]) {
            case 1:
                return new qQ(jEb, ysVar, edVar, qQVar);
            case 2:
                return new ed(jEb, ysVar, qQVar.ed(ysVar.qQ()), qQVar, context);
            case 3:
                return new CjQ(jEb, ysVar);
            case 4:
                if (ZAy(jEb, ysVar, "text:")) {
                    return new JXf(jEb, ysVar, context);
                }
                if (ZAy(jEb, ysVar, "videoview:")) {
                    return new cMH(jEb, ysVar, context);
                }
                return new pc(jEb, ysVar);
            case 5:
                return new HFI(jEb, ysVar);
            case 6:
                return new JEb(jEb, ysVar);
            default:
                Objects.toString(ysVar.par());
                return null;
        }
    }

    private void ed(RectF rectF, Matrix matrix) {
        if (JXf() && this.JXf.QgL() != ys.ed.INVERT) {
            this.YF.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.hjQ.ZAy(this.YF, matrix, true);
            if (rectF.intersect(this.YF)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void ys(Canvas canvas, Matrix matrix, com.bytedance.adsdk.ed.ZAy.ed.ZAy<bzE, Path> zAy, com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy2) {
        com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.GEA, this.par);
        canvas.drawRect(this.GEA, this.cMH);
        this.QgL.setAlpha((int) (zAy2.qQ().intValue() * 2.55f));
        this.qQ.set(zAy.qQ());
        this.qQ.transform(matrix);
        canvas.drawPath(this.qQ, this.QgL);
        canvas.restore();
    }

    private void JXf(Canvas canvas, Matrix matrix, com.bytedance.adsdk.ed.ZAy.ed.ZAy<bzE, Path> zAy, com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy2) {
        com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.GEA, this.QgL);
        canvas.drawRect(this.GEA, this.cMH);
        this.QgL.setAlpha((int) (zAy2.qQ().intValue() * 2.55f));
        this.qQ.set(zAy.qQ());
        this.qQ.transform(matrix);
        canvas.drawPath(this.qQ, this.QgL);
        canvas.restore();
    }

    public void ed(Canvas canvas, Matrix matrix, int i7) {
        ZAy(i7);
    }

    private void ed(Canvas canvas, Matrix matrix, com.bytedance.adsdk.ed.ZAy.ed.ZAy<bzE, Path> zAy, com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy2) {
        com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.GEA, this.cMH);
        canvas.drawRect(this.GEA, this.cMH);
        this.qQ.set(zAy.qQ());
        this.qQ.transform(matrix);
        this.cMH.setAlpha((int) (zAy2.qQ().intValue() * 2.55f));
        canvas.drawPath(this.qQ, this.QgL);
        canvas.restore();
    }

    private static boolean ZAy(com.bytedance.adsdk.ed.JEb jEb, ys ysVar, String str) {
        com.bytedance.adsdk.ed.cMH cmhHFI;
        if (jEb == null || ysVar == null || str == null || (cmhHFI = jEb.HFI(ysVar.qQ())) == null) {
            return false;
        }
        return str.equals(cmhHFI.cMH());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(boolean z3) {
        if (z3 != this.uH) {
            this.uH = z3;
            TH();
        }
    }

    public void ZAy(boolean z3) {
        if (z3 && this.lU == null) {
            this.lU = new com.bytedance.adsdk.ed.ZAy.ZAy();
        }
        this.Ztl = z3;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        TH();
    }

    public BlurMaskFilter ed(float f5) {
        if (this.ys == f5) {
            return this.HFI;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f5 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.HFI = blurMaskFilter;
        this.ys = f5;
        return blurMaskFilter;
    }

    public void ZAy(ZAy zAy) {
        this.hjQ = zAy;
    }

    public void ZAy(com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, ?> zAy) {
        if (zAy == null) {
            return;
        }
        this.Vgq.add(zAy);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        this.GEA.set(0.0f, 0.0f, 0.0f, 0.0f);
        GEA();
        this.ZAy.set(matrix);
        if (z3) {
            List<ZAy> list = this.zJF;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.ZAy.preConcat(this.zJF.get(size).f17134pc.pc());
                }
            } else {
                ZAy zAy = this.ycf;
                if (zAy != null) {
                    this.ZAy.preConcat(zAy.f17134pc.pc());
                }
            }
        }
        this.ZAy.preConcat(this.f17134pc.pc());
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(Canvas canvas, Matrix matrix, int i7) {
        Paint paint;
        Integer numQQ;
        com.bytedance.adsdk.ed.ys.ZAy(this.VN);
        if (this.uH && !this.JXf.lw()) {
            GEA();
            com.bytedance.adsdk.ed.ys.ZAy("Layer#parentMatrix");
            this.RMZ.set(matrix);
            this.CjQ.reset();
            this.CjQ.set(matrix);
            for (int size = this.zJF.size() - 1; size >= 0; size--) {
                this.CjQ.preConcat(this.zJF.get(size).f17134pc.pc());
            }
            com.bytedance.adsdk.ed.ys.ed("Layer#parentMatrix");
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Integer> ZAy = this.f17134pc.ZAy();
            int iIntValue = (int) ((((i7 / 255.0f) * ((ZAy == null || (numQQ = ZAy.qQ()) == null) ? 100 : numQQ.intValue())) / 100.0f) * 255.0f);
            if (!JXf() && !qQ()) {
                this.CjQ.preConcat(this.f17134pc.pc());
                com.bytedance.adsdk.ed.ys.ZAy("Layer#drawLayer");
                ed(canvas, this.CjQ, iIntValue);
                com.bytedance.adsdk.ed.ys.ed("Layer#drawLayer");
                JXf(com.bytedance.adsdk.ed.ys.ed(this.VN));
                return;
            }
            com.bytedance.adsdk.ed.ys.ZAy("Layer#computeBounds");
            ZAy(this.GEA, this.CjQ, false);
            ed(this.GEA, matrix);
            this.CjQ.preConcat(this.f17134pc.pc());
            ZAy(this.GEA, this.CjQ);
            this.NJ.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.JEb);
            if (!this.JEb.isIdentity()) {
                Matrix matrix2 = this.JEb;
                matrix2.invert(matrix2);
                this.JEb.mapRect(this.NJ);
            }
            if (!this.GEA.intersect(this.NJ)) {
                this.GEA.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.bytedance.adsdk.ed.ys.ed("Layer#computeBounds");
            if (this.GEA.width() >= 1.0f && this.GEA.height() >= 1.0f) {
                com.bytedance.adsdk.ed.ys.ZAy("Layer#saveLayer");
                this.cMH.setAlpha(255);
                com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.GEA, this.cMH);
                com.bytedance.adsdk.ed.ys.ed("Layer#saveLayer");
                ZAy(canvas);
                com.bytedance.adsdk.ed.ys.ZAy("Layer#drawLayer");
                ed(canvas, this.CjQ, iIntValue);
                com.bytedance.adsdk.ed.ys.ed("Layer#drawLayer");
                if (qQ()) {
                    ZAy(canvas, this.CjQ);
                }
                if (JXf()) {
                    com.bytedance.adsdk.ed.ys.ZAy("Layer#drawMatte");
                    com.bytedance.adsdk.ed.ys.ZAy("Layer#saveLayer");
                    com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.GEA, this.TH, 19);
                    com.bytedance.adsdk.ed.ys.ed("Layer#saveLayer");
                    ZAy(canvas);
                    this.hjQ.ZAy(canvas, matrix, iIntValue);
                    com.bytedance.adsdk.ed.ys.ZAy("Layer#restoreLayer");
                    canvas.restore();
                    com.bytedance.adsdk.ed.ys.ed("Layer#restoreLayer");
                    com.bytedance.adsdk.ed.ys.ed("Layer#drawMatte");
                }
                com.bytedance.adsdk.ed.ys.ZAy("Layer#restoreLayer");
                canvas.restore();
                com.bytedance.adsdk.ed.ys.ed("Layer#restoreLayer");
            }
            if (this.Ztl && (paint = this.lU) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.lU.setColor(-251901);
                this.lU.setStrokeWidth(4.0f);
                canvas.drawRect(this.GEA, this.lU);
                this.lU.setStyle(Paint.Style.FILL);
                this.lU.setColor(1357638635);
                canvas.drawRect(this.GEA, this.lU);
            }
            JXf(com.bytedance.adsdk.ed.ys.ed(this.VN));
            return;
        }
        com.bytedance.adsdk.ed.ys.ed(this.VN);
    }

    private void ZAy(Canvas canvas) {
        com.bytedance.adsdk.ed.ys.ZAy("Layer#clearLayer");
        RectF rectF = this.GEA;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.bzE);
        com.bytedance.adsdk.ed.ys.ed("Layer#clearLayer");
    }

    private void ZAy(RectF rectF, Matrix matrix) {
        this.uLe.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (qQ()) {
            int size = this.nZD.ZAy().size();
            for (int i7 = 0; i7 < size; i7++) {
                com.bytedance.adsdk.ed.JXf.ed.CjQ cjQ = this.nZD.ZAy().get(i7);
                Path pathQQ = this.nZD.ed().get(i7).qQ();
                if (pathQQ != null) {
                    this.qQ.set(pathQQ);
                    this.qQ.transform(matrix);
                    int i9 = AnonymousClass2.ed[cjQ.ZAy().ordinal()];
                    if (i9 == 1 || i9 == 2) {
                        return;
                    }
                    if ((i9 == 3 || i9 == 4) && cjQ.pc()) {
                        return;
                    }
                    this.qQ.computeBounds(this.blP, false);
                    if (i7 == 0) {
                        this.uLe.set(this.blP);
                    } else {
                        RectF rectF2 = this.uLe;
                        rectF2.set(Math.min(rectF2.left, this.blP.left), Math.min(this.uLe.top, this.blP.top), Math.max(this.uLe.right, this.blP.right), Math.max(this.uLe.bottom, this.blP.bottom));
                    }
                }
            }
            if (rectF.intersect(this.uLe)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void ZAy(int i7) {
        this.gp = (i7 / 255.0f) * ((this.f17134pc.ZAy() != null ? this.f17134pc.ZAy().qQ().intValue() : 100) / 100.0f);
    }

    private void ZAy(Canvas canvas, Matrix matrix) {
        com.bytedance.adsdk.ed.ys.ZAy("Layer#saveLayer");
        com.bytedance.adsdk.ed.HFI.HFI.ZAy(canvas, this.GEA, this.par, 19);
        if (Build.VERSION.SDK_INT < 28) {
            ZAy(canvas);
        }
        com.bytedance.adsdk.ed.ys.ed("Layer#saveLayer");
        for (int i7 = 0; i7 < this.nZD.ZAy().size(); i7++) {
            com.bytedance.adsdk.ed.JXf.ed.CjQ cjQ = this.nZD.ZAy().get(i7);
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<bzE, Path> zAy = this.nZD.ed().get(i7);
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy2 = this.nZD.JXf().get(i7);
            int i9 = AnonymousClass2.ed[cjQ.ZAy().ordinal()];
            if (i9 != 1) {
                if (i9 == 2) {
                    if (i7 == 0) {
                        this.cMH.setColor(-16777216);
                        this.cMH.setAlpha(255);
                        canvas.drawRect(this.GEA, this.cMH);
                    }
                    if (cjQ.pc()) {
                        JXf(canvas, matrix, zAy, zAy2);
                    } else {
                        ZAy(canvas, matrix, zAy);
                    }
                } else if (i9 != 3) {
                    if (i9 == 4) {
                        if (cjQ.pc()) {
                            ed(canvas, matrix, zAy, zAy2);
                        } else {
                            ZAy(canvas, matrix, zAy, zAy2);
                        }
                    }
                } else if (cjQ.pc()) {
                    ys(canvas, matrix, zAy, zAy2);
                } else {
                    pc(canvas, matrix, zAy, zAy2);
                }
            } else if (bzE()) {
                this.cMH.setAlpha(255);
                canvas.drawRect(this.GEA, this.cMH);
            }
        }
        com.bytedance.adsdk.ed.ys.ZAy("Layer#restoreLayer");
        canvas.restore();
        com.bytedance.adsdk.ed.ys.ed("Layer#restoreLayer");
    }

    private void ZAy(Canvas canvas, Matrix matrix, com.bytedance.adsdk.ed.ZAy.ed.ZAy<bzE, Path> zAy, com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy2) {
        this.qQ.set(zAy.qQ());
        this.qQ.transform(matrix);
        this.cMH.setAlpha((int) (zAy2.qQ().intValue() * 2.55f));
        canvas.drawPath(this.qQ, this.cMH);
    }

    private void ZAy(Canvas canvas, Matrix matrix, com.bytedance.adsdk.ed.ZAy.ed.ZAy<bzE, Path> zAy) {
        this.qQ.set(zAy.qQ());
        this.qQ.transform(matrix);
        canvas.drawPath(this.qQ, this.QgL);
    }

    public void ZAy(float f5) {
        this.f17134pc.ZAy(f5);
        if (this.nZD != null) {
            for (int i7 = 0; i7 < this.nZD.ed().size(); i7++) {
                this.nZD.ed().get(i7).ZAy(f5);
            }
        }
        com.bytedance.adsdk.ed.ZAy.ed.pc pcVar = this.lw;
        if (pcVar != null) {
            pcVar.ZAy(f5);
        }
        ZAy zAy = this.hjQ;
        if (zAy != null) {
            zAy.ZAy(f5);
        }
        for (int i9 = 0; i9 < this.Vgq.size(); i9++) {
            this.Vgq.get(i9).ZAy(f5);
        }
    }
}
