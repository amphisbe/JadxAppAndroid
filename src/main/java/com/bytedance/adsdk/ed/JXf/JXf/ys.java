package com.bytedance.adsdk.ed.JXf.JXf;

import com.bytedance.adsdk.ed.JXf.ZAy.QgL;
import com.bytedance.adsdk.ed.JXf.ZAy.par;
import java.util.List;
import java.util.Locale;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private final List<com.bytedance.adsdk.ed.JXf.ed.CjQ> CjQ;
    private final float GEA;
    private final long HFI;
    private final QgL JEb;
    private final String JXf;
    private final float NJ;
    private final int QgL;
    private final float TH;
    private final List<com.bytedance.adsdk.ed.qQ.ZAy<Float>> VN;
    private final par YF;
    private final List<com.bytedance.adsdk.ed.JXf.ed.JXf> ZAy;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed blP;
    private final float bzE;
    private final int cMH;
    private final com.bytedance.adsdk.ed.qQ ed;
    private final com.bytedance.adsdk.ed.JXf.ed.ZAy hjQ;
    private final boolean lw;
    private final ed nZD;
    private final int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final long f17135pc;
    private final String qQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.cMH uLe;
    private final com.bytedance.adsdk.ed.ys.cMH ycf;
    private final ZAy ys;

    public enum ZAy {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum ed {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public ys(List<com.bytedance.adsdk.ed.JXf.ed.JXf> list, com.bytedance.adsdk.ed.qQ qQVar, String str, long j, ZAy zAy, long j9, String str2, List<com.bytedance.adsdk.ed.JXf.ed.CjQ> list2, QgL qgL, int i7, int i9, int i10, float f5, float f10, float f11, float f12, com.bytedance.adsdk.ed.JXf.ZAy.cMH cmh, par parVar, List<com.bytedance.adsdk.ed.qQ.ZAy<Float>> list3, ed edVar, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2, boolean z3, com.bytedance.adsdk.ed.JXf.ed.ZAy zAy2, com.bytedance.adsdk.ed.ys.cMH cmh2) {
        this.ZAy = list;
        this.ed = qQVar;
        this.JXf = str;
        this.f17135pc = j;
        this.ys = zAy;
        this.HFI = j9;
        this.qQ = str2;
        this.CjQ = list2;
        this.JEb = qgL;
        this.cMH = i7;
        this.par = i9;
        this.QgL = i10;
        this.TH = f5;
        this.bzE = f10;
        this.GEA = f11;
        this.NJ = f12;
        this.uLe = cmh;
        this.YF = parVar;
        this.VN = list3;
        this.nZD = edVar;
        this.blP = edVar2;
        this.lw = z3;
        this.hjQ = zAy2;
        this.ycf = cmh2;
    }

    public float CjQ() {
        return this.GEA;
    }

    public QgL GEA() {
        return this.JEb;
    }

    public String HFI() {
        return this.JXf;
    }

    public float JEb() {
        return this.NJ;
    }

    public float JXf() {
        return this.bzE / this.ed.uLe();
    }

    public int NJ() {
        return this.QgL;
    }

    public ed QgL() {
        return this.nZD;
    }

    public long TH() {
        return this.HFI;
    }

    public par VN() {
        return this.YF;
    }

    public int YF() {
        return this.cMH;
    }

    public String ZAy(String str) {
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(HFI());
        sbB.append("\n");
        ys ysVarZAy = this.ed.ZAy(TH());
        if (ysVarZAy != null) {
            sbB.append("\t\tParents: ");
            sbB.append(ysVarZAy.HFI());
            ys ysVarZAy2 = this.ed.ZAy(ysVarZAy.TH());
            while (ysVarZAy2 != null) {
                sbB.append("->");
                sbB.append(ysVarZAy2.HFI());
                ysVarZAy2 = this.ed.ZAy(ysVarZAy2.TH());
            }
            sbB.append(str);
            sbB.append("\n");
        }
        if (!cMH().isEmpty()) {
            sbB.append(str);
            sbB.append("\tMasks: ");
            sbB.append(cMH().size());
            sbB.append("\n");
        }
        if (YF() != 0 && uLe() != 0) {
            sbB.append(str);
            sbB.append("\tBackground: ");
            sbB.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(YF()), Integer.valueOf(uLe()), Integer.valueOf(NJ())));
        }
        if (!this.ZAy.isEmpty()) {
            sbB.append(str);
            sbB.append("\tShapes:\n");
            for (com.bytedance.adsdk.ed.JXf.ed.JXf jXf : this.ZAy) {
                sbB.append(str);
                sbB.append("\t\t");
                sbB.append(jXf);
                sbB.append("\n");
            }
        }
        return sbB.toString();
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.cMH blP() {
        return this.uLe;
    }

    public List<com.bytedance.adsdk.ed.JXf.ed.JXf> bzE() {
        return this.ZAy;
    }

    public List<com.bytedance.adsdk.ed.JXf.ed.CjQ> cMH() {
        return this.CjQ;
    }

    public float ed() {
        return this.TH;
    }

    public com.bytedance.adsdk.ed.JXf.ed.ZAy hjQ() {
        return this.hjQ;
    }

    public boolean lw() {
        return this.lw;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed nZD() {
        return this.blP;
    }

    public ZAy par() {
        return this.ys;
    }

    public List<com.bytedance.adsdk.ed.qQ.ZAy<Float>> pc() {
        return this.VN;
    }

    public String qQ() {
        return this.qQ;
    }

    public String toString() {
        return ZAy("");
    }

    public int uLe() {
        return this.par;
    }

    public com.bytedance.adsdk.ed.ys.cMH ycf() {
        return this.ycf;
    }

    public long ys() {
        return this.f17135pc;
    }

    public com.bytedance.adsdk.ed.qQ ZAy() {
        return this.ed;
    }
}
