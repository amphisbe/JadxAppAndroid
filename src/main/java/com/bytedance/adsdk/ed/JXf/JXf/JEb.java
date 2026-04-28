package com.bytedance.adsdk.ed.JXf.JXf;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.ed.JXf.ZAy.par;
import com.bytedance.adsdk.ed.JXf.ed;
import com.bytedance.adsdk.ed.JXf.ed.NJ;
import com.bytedance.adsdk.ed.ZAy.ed.GEA;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends com.bytedance.adsdk.ed.JXf.JXf.ZAy {
    private final RectF CjQ;
    private final GEA GEA;
    private final Matrix JEb;
    private final com.bytedance.adsdk.ed.JEb NJ;
    private final Map<com.bytedance.adsdk.ed.JXf.pc, List<com.bytedance.adsdk.ed.ZAy.ZAy.pc>> QgL;
    private final LongSparseArray<String> TH;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> VN;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> Vgq;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> YF;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> blP;
    private final List<ZAy> bzE;
    private final Paint cMH;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> hjQ;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> lw;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> nZD;
    private final Paint par;
    private final StringBuilder qQ;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Typeface, Typeface> uH;
    private final com.bytedance.adsdk.ed.qQ uLe;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ycf;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> zJF;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.JXf.JXf.JEb$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ed.ZAy.values().length];
            ZAy = iArr;
            try {
                iArr[ed.ZAy.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ed.ZAy.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[ed.ZAy.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class ZAy {
        private String ZAy;
        private float ed;

        private ZAy() {
            this.ZAy = "";
            this.ed = 0.0f;
        }

        public void ZAy(String str, float f5) {
            this.ZAy = str;
            this.ed = f5;
        }
    }

    public JEb(com.bytedance.adsdk.ed.JEb jEb, ys ysVar) {
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVar;
        com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2;
        com.bytedance.adsdk.ed.JXf.ZAy.ZAy zAy;
        com.bytedance.adsdk.ed.JXf.ZAy.ZAy zAy2;
        super(jEb, ysVar);
        this.qQ = new StringBuilder(2);
        this.CjQ = new RectF();
        this.JEb = new Matrix();
        int i7 = 1;
        this.cMH = new Paint(i7) { // from class: com.bytedance.adsdk.ed.JXf.JXf.JEb.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.par = new Paint(i7) { // from class: com.bytedance.adsdk.ed.JXf.JXf.JEb.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.QgL = new HashMap();
        this.TH = new LongSparseArray<>();
        this.bzE = new ArrayList();
        this.NJ = jEb;
        this.uLe = ysVar.ZAy();
        GEA geaZAy = ysVar.blP().ZAy();
        this.GEA = geaZAy;
        geaZAy.ZAy(this);
        ZAy(geaZAy);
        par parVarVN = ysVar.VN();
        if (parVarVN != null && (zAy2 = parVarVN.ZAy) != null) {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> ZAy2 = zAy2.ZAy();
            this.YF = ZAy2;
            ZAy2.ZAy(this);
            ZAy(this.YF);
        }
        if (parVarVN != null && (zAy = parVarVN.ed) != null) {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> ZAy3 = zAy.ZAy();
            this.VN = ZAy3;
            ZAy3.ZAy(this);
            ZAy(this.VN);
        }
        if (parVarVN != null && (edVar2 = parVarVN.JXf) != null) {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy4 = edVar2.ZAy();
            this.lw = ZAy4;
            ZAy4.ZAy(this);
            ZAy(this.lw);
        }
        if (parVarVN == null || (edVar = parVarVN.f17139pc) == null) {
            return;
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy5 = edVar.ZAy();
        this.ycf = ZAy5;
        ZAy5.ZAy(this);
        ZAy(this.ycf);
    }

    private boolean JXf(int i7) {
        return Character.getType(i7) == 16 || Character.getType(i7) == 27 || Character.getType(i7) == 6 || Character.getType(i7) == 28 || Character.getType(i7) == 8 || Character.getType(i7) == 19;
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy, com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        super.ZAy(rectF, matrix, z3);
        rectF.set(0.0f, 0.0f, this.uLe.pc().width(), this.uLe.pc().height());
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ed(Canvas canvas, Matrix matrix, int i7) {
        super.ed(canvas, matrix, i7);
        com.bytedance.adsdk.ed.JXf.ed edVarQQ = this.GEA.qQ();
        com.bytedance.adsdk.ed.JXf.JXf jXf = this.uLe.GEA().get(edVarQQ.ed);
        if (jXf == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        ZAy(edVarQQ, matrix);
        if (this.NJ.zJF()) {
            ZAy(edVarQQ, matrix, jXf, canvas);
        } else {
            ZAy(edVarQQ, jXf, canvas);
        }
        canvas.restore();
    }

    private void ZAy(com.bytedance.adsdk.ed.JXf.ed edVar, Matrix matrix) {
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy = this.blP;
        if (zAy != null) {
            this.cMH.setColor(zAy.qQ().intValue());
        } else {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy2 = this.YF;
            if (zAy2 != null) {
                this.cMH.setColor(zAy2.qQ().intValue());
            } else {
                this.cMH.setColor(edVar.CjQ);
            }
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy3 = this.nZD;
        if (zAy3 != null) {
            this.par.setColor(zAy3.qQ().intValue());
        } else {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Integer, Integer> zAy4 = this.VN;
            if (zAy4 != null) {
                this.par.setColor(zAy4.qQ().intValue());
            } else {
                this.par.setColor(edVar.JEb);
            }
        }
        int iIntValue = ((this.f17134pc.ZAy() == null ? 100 : this.f17134pc.ZAy().qQ().intValue()) * 255) / 100;
        this.cMH.setAlpha(iIntValue);
        this.par.setAlpha(iIntValue);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> zAy5 = this.hjQ;
        if (zAy5 != null) {
            this.par.setStrokeWidth(zAy5.qQ().floatValue());
            return;
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> zAy6 = this.lw;
        if (zAy6 != null) {
            this.par.setStrokeWidth(zAy6.qQ().floatValue());
        } else {
            this.par.setStrokeWidth(com.bytedance.adsdk.ed.HFI.HFI.ZAy() * edVar.cMH);
        }
    }

    private ZAy ed(int i7) {
        for (int size = this.bzE.size(); size < i7; size++) {
            this.bzE.add(new ZAy());
        }
        return this.bzE.get(i7 - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(com.bytedance.adsdk.ed.JXf.ed r21, android.graphics.Matrix r22, com.bytedance.adsdk.ed.JXf.JXf r23, android.graphics.Canvas r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<java.lang.Float, java.lang.Float> r0 = r8.Vgq
            if (r0 == 0) goto L13
            java.lang.Object r0 = r0.qQ()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L15
        L13:
            float r0 = r9.JXf
        L15:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r10 = r0 / r1
            float r11 = com.bytedance.adsdk.ed.HFI.HFI.ZAy(r22)
            java.lang.String r0 = r9.ZAy
            java.util.List r12 = r8.ZAy(r0)
            int r13 = r12.size()
            int r0 = r9.ys
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = r0 / r1
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<java.lang.Float, java.lang.Float> r1 = r8.zJF
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r1.qQ()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L3b:
            float r0 = r0 + r1
        L3c:
            r14 = r0
            goto L4d
        L3e:
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<java.lang.Float, java.lang.Float> r1 = r8.ycf
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r1.qQ()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L3b
        L4d:
            r15 = 0
            r0 = -1
            r7 = r0
            r6 = r15
        L51:
            if (r6 >= r13) goto Lb2
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r9.TH
            if (r0 != 0) goto L61
            r0 = 0
        L5f:
            r2 = r0
            goto L64
        L61:
            float r0 = r0.x
            goto L5f
        L64:
            r16 = 1
            r0 = r20
            r3 = r23
            r4 = r10
            r5 = r14
            r17 = r6
            r6 = r16
            java.util.List r6 = r0.ZAy(r1, r2, r3, r4, r5, r6)
            r5 = r15
        L75:
            int r0 = r6.size()
            if (r5 >= r0) goto Laf
            java.lang.Object r0 = r6.get(r5)
            com.bytedance.adsdk.ed.JXf.JXf.JEb$ZAy r0 = (com.bytedance.adsdk.ed.JXf.JXf.JEb.ZAy) r0
            int r7 = r7 + 1
            r24.save()
            float r1 = com.bytedance.adsdk.ed.JXf.JXf.JEb.ZAy.ZAy(r0)
            r4 = r24
            r8.ZAy(r4, r9, r7, r1)
            java.lang.String r1 = com.bytedance.adsdk.ed.JXf.JXf.JEb.ZAy.ed(r0)
            r0 = r20
            r2 = r21
            r3 = r23
            r16 = r5
            r5 = r11
            r18 = r6
            r6 = r10
            r19 = r7
            r7 = r14
            r0.ZAy(r1, r2, r3, r4, r5, r6, r7)
            r24.restore()
            int r5 = r16 + 1
            r6 = r18
            r7 = r19
            goto L75
        Laf:
            int r6 = r17 + 1
            goto L51
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.JXf.JXf.JEb.ZAy(com.bytedance.adsdk.ed.JXf.ed, android.graphics.Matrix, com.bytedance.adsdk.ed.JXf.JXf, android.graphics.Canvas):void");
    }

    private void ZAy(String str, com.bytedance.adsdk.ed.JXf.ed edVar, com.bytedance.adsdk.ed.JXf.JXf jXf, Canvas canvas, float f5, float f10, float f11) {
        for (int i7 = 0; i7 < str.length(); i7++) {
            com.bytedance.adsdk.ed.JXf.pc pcVar = this.uLe.bzE().get(com.bytedance.adsdk.ed.JXf.pc.ZAy(str.charAt(i7), jXf.ZAy(), jXf.JXf()));
            if (pcVar != null) {
                ZAy(pcVar, f10, edVar, canvas);
                canvas.translate((com.bytedance.adsdk.ed.HFI.HFI.ZAy() * ((float) pcVar.ed()) * f10) + f11, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(com.bytedance.adsdk.ed.JXf.ed r19, com.bytedance.adsdk.ed.JXf.JXf r20, android.graphics.Canvas r21) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.JXf.JXf.JEb.ZAy(com.bytedance.adsdk.ed.JXf.ed, com.bytedance.adsdk.ed.JXf.JXf, android.graphics.Canvas):void");
    }

    private void ZAy(Canvas canvas, com.bytedance.adsdk.ed.JXf.ed edVar, int i7, float f5) {
        PointF pointF = edVar.QgL;
        PointF pointF2 = edVar.TH;
        float fZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy();
        float f10 = (i7 * edVar.HFI * fZAy) + (pointF == null ? 0.0f : (edVar.HFI * 0.6f * fZAy) + pointF.y);
        float f11 = pointF == null ? 0.0f : pointF.x;
        float f12 = pointF2 != null ? pointF2.x : 0.0f;
        int i9 = AnonymousClass3.ZAy[edVar.f17140pc.ordinal()];
        if (i9 == 1) {
            canvas.translate(f11, f10);
        } else if (i9 == 2) {
            canvas.translate((f11 + f12) - f5, f10);
        } else {
            if (i9 != 3) {
                return;
            }
            canvas.translate(((f12 / 2.0f) + f11) - (f5 / 2.0f), f10);
        }
    }

    private Typeface ZAy(com.bytedance.adsdk.ed.JXf.JXf jXf) {
        Typeface typefaceQQ;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Typeface, Typeface> zAy = this.uH;
        if (zAy != null && (typefaceQQ = zAy.qQ()) != null) {
            return typefaceQQ;
        }
        Typeface typefaceZAy = this.NJ.ZAy(jXf);
        return typefaceZAy != null ? typefaceZAy : jXf.pc();
    }

    private List<String> ZAy(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void ZAy(String str, com.bytedance.adsdk.ed.JXf.ed edVar, Canvas canvas, float f5) {
        int length = 0;
        while (length < str.length()) {
            String strZAy = ZAy(str, length);
            length += strZAy.length();
            ZAy(strZAy, edVar, canvas);
            canvas.translate(this.cMH.measureText(strZAy) + f5, 0.0f);
        }
    }

    private List<ZAy> ZAy(String str, float f5, com.bytedance.adsdk.ed.JXf.JXf jXf, float f10, float f11, boolean z3) {
        float fMeasureText;
        int i7 = 0;
        int i9 = 0;
        boolean z7 = false;
        int i10 = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (z3) {
                com.bytedance.adsdk.ed.JXf.pc pcVar = this.uLe.bzE().get(com.bytedance.adsdk.ed.JXf.pc.ZAy(cCharAt, jXf.ZAy(), jXf.JXf()));
                if (pcVar != null) {
                    fMeasureText = (com.bytedance.adsdk.ed.HFI.HFI.ZAy() * ((float) pcVar.ed()) * f10) + f11;
                }
            } else {
                fMeasureText = this.cMH.measureText(str.substring(i11, i11 + 1)) + f11;
            }
            if (cCharAt == ' ') {
                z7 = true;
                f14 = fMeasureText;
            } else if (z7) {
                z7 = false;
                i10 = i11;
                f13 = fMeasureText;
            } else {
                f13 += fMeasureText;
            }
            f12 += fMeasureText;
            if (f5 > 0.0f && f12 >= f5 && cCharAt != ' ') {
                i7++;
                ZAy zAyEd = ed(i7);
                if (i10 == i9) {
                    zAyEd.ZAy(str.substring(i9, i11).trim(), (f12 - fMeasureText) - ((r9.length() - r7.length()) * f14));
                    i9 = i11;
                    i10 = i9;
                    f12 = fMeasureText;
                    f13 = f12;
                } else {
                    zAyEd.ZAy(str.substring(i9, i10 - 1).trim(), ((f12 - f13) - ((r7.length() - r13.length()) * f14)) - f14);
                    f12 = f13;
                    i9 = i10;
                }
            }
        }
        if (f12 > 0.0f) {
            i7++;
            ed(i7).ZAy(str.substring(i9), f12);
        }
        return this.bzE.subList(0, i7);
    }

    private void ZAy(com.bytedance.adsdk.ed.JXf.pc pcVar, float f5, com.bytedance.adsdk.ed.JXf.ed edVar, Canvas canvas) {
        List<com.bytedance.adsdk.ed.ZAy.ZAy.pc> listZAy = ZAy(pcVar);
        for (int i7 = 0; i7 < listZAy.size(); i7++) {
            Path pathPc = listZAy.get(i7).pc();
            pathPc.computeBounds(this.CjQ, false);
            this.JEb.reset();
            this.JEb.preTranslate(0.0f, com.bytedance.adsdk.ed.HFI.HFI.ZAy() * (-edVar.qQ));
            this.JEb.preScale(f5, f5);
            pathPc.transform(this.JEb);
            if (edVar.par) {
                ZAy(pathPc, this.cMH, canvas);
                ZAy(pathPc, this.par, canvas);
            } else {
                ZAy(pathPc, this.par, canvas);
                ZAy(pathPc, this.cMH, canvas);
            }
        }
    }

    private void ZAy(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void ZAy(String str, com.bytedance.adsdk.ed.JXf.ed edVar, Canvas canvas) {
        if (edVar.par) {
            ZAy(str, this.cMH, canvas);
            ZAy(str, this.par, canvas);
        } else {
            ZAy(str, this.par, canvas);
            ZAy(str, this.cMH, canvas);
        }
    }

    private void ZAy(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.ed.ZAy.ZAy.pc> ZAy(com.bytedance.adsdk.ed.JXf.pc pcVar) {
        if (this.QgL.containsKey(pcVar)) {
            return this.QgL.get(pcVar);
        }
        List<NJ> listZAy = pcVar.ZAy();
        int size = listZAy.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(new com.bytedance.adsdk.ed.ZAy.ZAy.pc(this.NJ, this, listZAy.get(i7), this.uLe));
        }
        this.QgL.put(pcVar, arrayList);
        return arrayList;
    }

    private String ZAy(String str, int i7) {
        int iCodePointAt = str.codePointAt(i7);
        int iCharCount = Character.charCount(iCodePointAt) + i7;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!JXf(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.TH.indexOfKey(j) >= 0) {
            return this.TH.get(j);
        }
        this.qQ.setLength(0);
        while (i7 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i7);
            this.qQ.appendCodePoint(iCodePointAt3);
            i7 += Character.charCount(iCodePointAt3);
        }
        String string = this.qQ.toString();
        this.TH.put(j, string);
        return string;
    }
}
