package com.bytedance.sdk.component.adexpress.dynamic.ys;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.ys.ed;
import com.bytedance.sdk.component.adexpress.ed.TH;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ JXf;
    public com.bytedance.sdk.component.adexpress.dynamic.pc.ed ZAy;
    protected ed ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ZAy f18223pc;

    public static class ZAy {
        float JXf;
        float ZAy;
        float ed;
    }

    public ys(double d9, int i7, double d10, String str, TH th) {
        this.ed = new ed(d9, i7, d10, str, th);
    }

    public void ZAy(ZAy zAy) {
        this.f18223pc = zAy;
    }

    public void ZAy() {
        this.ed.ZAy();
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ, float f5, float f10) {
        if (cjQ != null) {
            this.JXf = cjQ;
        }
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ2 = this.JXf;
        float fCjQ = cjQ2.CjQ();
        float fJEb = cjQ2.JEb();
        float f11 = TextUtils.equals(cjQ2.cMH().ys().uH(), "fixed") ? fJEb : 65536.0f;
        this.ed.ZAy();
        this.ed.JXf(cjQ2, fCjQ, f11);
        ed.JXf jXfZAy = this.ed.ZAy(cjQ2);
        com.bytedance.sdk.component.adexpress.dynamic.pc.ed edVar = new com.bytedance.sdk.component.adexpress.dynamic.pc.ed();
        edVar.ZAy = f5;
        edVar.ed = f10;
        if (jXfZAy != null) {
            fCjQ = jXfZAy.ZAy;
        }
        edVar.JXf = fCjQ;
        if (jXfZAy != null) {
            fJEb = jXfZAy.ed;
        }
        edVar.f18216pc = fJEb;
        edVar.ys = "root";
        edVar.JEb = 1280.0f;
        edVar.HFI = cjQ2;
        cjQ2.JXf(f5);
        edVar.HFI.pc(edVar.ed);
        edVar.HFI.ys(edVar.JXf);
        edVar.HFI.HFI(edVar.f18216pc);
        com.bytedance.sdk.component.adexpress.dynamic.pc.ed edVarZAy = ZAy(edVar, 0.0f);
        this.ZAy = edVarZAy;
        ZAy(edVarZAy);
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.ed edVar) {
        if (edVar == null) {
            return;
        }
        edVar.HFI.cMH().ed();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.pc.ed>> list = edVar.qQ;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.pc.ed> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.pc.ed> it = list2.iterator();
                while (it.hasNext()) {
                    ZAy(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.component.adexpress.dynamic.pc.ed ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.ed r37, float r38) {
        /*
            Method dump skipped, instruction units count: 1013
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.ys.ys.ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.ed, float):com.bytedance.sdk.component.adexpress.dynamic.pc.ed");
    }

    private com.bytedance.sdk.component.adexpress.dynamic.pc.JEb ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfi, ed.JXf jXf, ed.JXf jXf2) {
        float fGse = hfi.Gse();
        float fTGa = hfi.TGa();
        float fYh = hfi.Yh();
        float fIgG = hfi.igG();
        boolean zMtK = hfi.mtK();
        boolean zZEM = hfi.zEM();
        boolean zKa = hfi.Ka();
        boolean zNEt = hfi.nEt();
        if (!zMtK) {
            if (zZEM) {
                float f5 = this.f18223pc.ZAy;
                fGse = ((f5 != 0.0f ? Math.min(f5, jXf.ZAy) : jXf.ZAy) - fYh) - jXf2.ZAy;
            } else {
                fGse = 0.0f;
            }
        }
        if (!zKa) {
            if (zNEt) {
                float f10 = this.f18223pc.ed;
                if (f10 == 0.0f) {
                    f10 = jXf.ed;
                }
                fTGa = (f10 - fIgG) - jXf2.ed;
            } else {
                fTGa = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.pc.JEb(fGse, fTGa);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.pc.JEb ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.ed edVar, com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfi, float f5, float f10) {
        float f11;
        float f12;
        float f13 = edVar.ZAy;
        float f14 = edVar.ed;
        float fGse = hfi.Gse();
        float fTGa = hfi.TGa();
        float fYh = hfi.Yh();
        float fIgG = hfi.igG();
        boolean zMtK = hfi.mtK();
        boolean zZEM = hfi.zEM();
        boolean zKa = hfi.Ka();
        boolean zNEt = hfi.nEt();
        String strGon = hfi.gon();
        float f15 = edVar.JXf;
        float f16 = edVar.f18216pc;
        if (TextUtils.equals(strGon, "0")) {
            if (zMtK) {
                f13 = edVar.ZAy + fGse;
            } else if (zZEM) {
                f13 = ((edVar.ZAy + f15) - fYh) - f5;
            }
            if (zKa) {
                f12 = edVar.ed;
                f14 = f12 + fTGa;
            } else if (zNEt) {
                f11 = edVar.ed;
                f14 = ((f11 + f16) - fIgG) - f10;
            }
        } else if (TextUtils.equals(strGon, "1")) {
            f13 = edVar.ZAy + ((f15 - f5) / 2.0f);
            if (zKa) {
                f12 = edVar.ed;
                f14 = f12 + fTGa;
            } else if (zNEt) {
                f11 = edVar.ed;
                f14 = ((f11 + f16) - fIgG) - f10;
            }
        } else if (TextUtils.equals(strGon, "2")) {
            f14 = edVar.ed + ((f16 - f10) / 2.0f);
            if (zMtK) {
                f13 = edVar.ZAy + fGse;
            } else if (zZEM) {
                f13 = ((edVar.ZAy + f15) - fYh) - f5;
            }
        } else if (TextUtils.equals(strGon, "3")) {
            f13 = edVar.ZAy + ((f15 - f5) / 2.0f);
            f14 = ((f16 - f10) / 2.0f) + edVar.ed;
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.pc.JEb(f13, f14);
    }
}
