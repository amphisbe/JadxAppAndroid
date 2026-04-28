package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.webkit.DownloadListener;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    public static int JXf = 2;
    public static int ZAy = 0;
    public static int ed = 1;
    private JEb HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final boolean f18428pc;
    private cMH ys;

    public CjQ(ZAy zAy, hjQ hjq) {
        boolean zPYM = hjq.PYM();
        this.f18428pc = zPYM;
        if (zPYM) {
            this.ys = Ztl.HFI(hjq) ? new qQ(zAy) : new cMH(zAy);
        } else {
            this.HFI = new JEb(zAy);
        }
    }

    public void CjQ() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ed();
        }
    }

    public void GEA() {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                cmh.ZAy();
                return;
            }
            return;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy();
        }
    }

    public void HFI() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.qQ();
        }
    }

    public long JEb() {
        if (this.HFI != null) {
            return r0.JEb();
        }
        return 0L;
    }

    public boolean JXf() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            return jEb.NJ();
        }
        return true;
    }

    public void NJ() {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                cmh.ys();
                return;
            }
            return;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.QgL();
        }
    }

    public void QgL() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.pc();
        }
    }

    public void TH() {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                cmh.pc();
                return;
            }
            return;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.par();
        }
    }

    public void YF() {
        cMH cmh = this.ys;
        if (cmh != null) {
            cmh.JXf();
        }
    }

    public boolean ZAy() {
        JEb jEb = this.HFI;
        return jEb != null && jEb.uLe();
    }

    public void bzE() {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                cmh.CjQ();
                return;
            }
            return;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.TH();
        }
    }

    public void cMH() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ys();
        }
    }

    public float ed() {
        if (this.HFI != null) {
            return r0.cMH();
        }
        return 0.0f;
    }

    public com.bytedance.sdk.openadsdk.QgL.ys par() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            return jEb.bzE();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.VN.CjQ pc() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            return jEb.YF();
        }
        return null;
    }

    public boolean qQ() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            return jEb.GEA();
        }
        return false;
    }

    public void uLe() {
        cMH cmh = this.ys;
        if (cmh != null) {
            cmh.par();
        }
    }

    public void ys() {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.HFI();
        }
    }

    public void ZAy(int i7) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(i7);
        }
    }

    public boolean CjQ(int i7) {
        if (this.f18428pc && i7 == ed) {
            cMH cmh = this.ys;
            if (cmh != null) {
                return cmh.cMH();
            }
            return false;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            return jEb.CjQ();
        }
        return false;
    }

    public void HFI(int i7) {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                cmh.ZAy(i7);
                return;
            }
            return;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ys(i7);
        }
    }

    public void JXf(int i7) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ed(i7);
        }
    }

    public int ed(int i7) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            return jEb.JXf(i7);
        }
        return 0;
    }

    public void pc(boolean z3) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.pc(z3);
        }
    }

    public void qQ(int i7) {
        cMH cmh;
        if (this.f18428pc && i7 != JXf && (cmh = this.ys) != null) {
            cmh.HFI();
            return;
        }
        JEb jEb = this.HFI;
        if (jEb == null || i7 == ed) {
            return;
        }
        jEb.JXf();
    }

    public void ys(boolean z3) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ys(z3);
        }
    }

    public void ZAy(boolean z3) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ed(z3);
        }
    }

    public void JXf(boolean z3) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(z3);
        }
    }

    public void ed(boolean z3) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.HFI(z3);
        }
    }

    public boolean pc(int i7) {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                return cmh.JEb();
            }
        } else {
            JEb jEb = this.HFI;
            if (jEb != null && jEb.JEb() - this.HFI.cMH() >= i7) {
                return true;
            }
        }
        return false;
    }

    public void ys(int i7) {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                cmh.ZAy(i7);
                return;
            }
            return;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(i7);
        }
    }

    public void ZAy(JSONObject jSONObject) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(jSONObject);
        }
    }

    public void JXf(String str) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(str);
        }
    }

    public void ed(String str) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ed(str);
        }
    }

    public void HFI(boolean z3) {
        cMH cmh = this.ys;
        if (cmh != null) {
            cmh.JXf(z3);
        }
    }

    public void ZAy(int i7, hjQ hjq, boolean z3) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(i7, hjq, z3);
        }
    }

    public void ZAy(DownloadListener downloadListener) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(downloadListener);
        }
    }

    public void ZAy(String str) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.JXf(str);
        }
    }

    public void ZAy(int i7, String str, String str2) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(i7, str, str2);
        }
    }

    public void ZAy(boolean z3, String str, int i7) {
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(z3, str, i7);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ys ysVar) {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                cmh.ZAy(ysVar);
                return;
            }
            return;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(ysVar);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.QgL.HFI hfi, boolean z3) {
        if (this.f18428pc) {
            cMH cmh = this.ys;
            if (cmh != null) {
                cmh.ed(z3);
                return;
            }
            return;
        }
        JEb jEb = this.HFI;
        if (jEb != null) {
            jEb.ZAy(hfi, z3);
        }
    }
}
