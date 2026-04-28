package com.bytedance.sdk.component.HFI.ZAy.ZAy;

import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.qQ;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements pc {
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy CjQ;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.JXf HFI;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy JEb;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ZAy JXf;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy QgL;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy TH;
    ys ZAy = CjQ.qQ().pc();
    private Queue<String> bzE;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy cMH;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ys ed;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ed f18127pc;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.HFI qQ;
    private qQ ys;

    public HFI(Queue<String> queue) {
        this.bzE = queue;
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy()) {
            com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAyQgL = CjQ.qQ().QgL();
            this.CjQ = zAyQgL;
            this.ed = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ys(zAyQgL, queue);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys()) {
            if (CjQ.qQ().cMH() != null) {
                this.cMH = CjQ.qQ().cMH();
            } else {
                this.cMH = CjQ.qQ().TH();
            }
            this.f18127pc = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ed(this.cMH, queue);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed()) {
            com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAyTH = CjQ.qQ().TH();
            this.JEb = zAyTH;
            this.JXf = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ZAy(zAyTH, queue);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf()) {
            com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAyTH2 = CjQ.qQ().TH();
            this.par = zAyTH2;
            this.ys = new qQ(zAyTH2, queue);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc()) {
            com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAyBzE = CjQ.qQ().bzE();
            this.QgL = zAyBzE;
            this.HFI = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.JXf(zAyBzE, queue);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI()) {
            com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAyGEA = CjQ.qQ().GEA();
            this.TH = zAyGEA;
            this.qQ = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.HFI(zAyGEA, queue);
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public void ZAy(int i7, long j) {
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, int i7) {
        try {
            byte bPc = zAy.pc();
            byte bYs = zAy.ys();
            if (bPc == 0 && bYs == 1 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy()) {
                this.ed.ZAy(zAy);
                return;
            }
            if (bPc == 3 && bYs == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys()) {
                this.f18127pc.ZAy(zAy);
                return;
            }
            if (bPc == 0 && bYs == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed()) {
                this.JXf.ZAy(zAy);
                return;
            }
            if (bPc == 1 && bYs == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf()) {
                this.ys.ZAy(zAy);
                return;
            }
            if (bPc == 1 && bYs == 3 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc()) {
                this.HFI.ZAy(zAy);
            } else if (bPc == 2 && bYs == 3 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI()) {
                this.qQ.ZAy(zAy);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public void ZAy(int i7, List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy = list.get(0);
        byte bYs = zAy.ys();
        byte bPc = zAy.pc();
        if (bPc == 0 && bYs == 1 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy()) {
            this.ed.ZAy(i7, list);
            return;
        }
        if (bPc == 3 && bYs == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys()) {
            this.f18127pc.ZAy(i7, list);
            return;
        }
        if (bPc == 0 && bYs == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed()) {
            this.JXf.ZAy(i7, list);
            return;
        }
        if (bPc == 1 && bYs == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf()) {
            this.ys.ZAy(i7, list);
            return;
        }
        if (bPc == 1 && bYs == 3 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc()) {
            this.HFI.ZAy(i7, list);
        } else if (bPc == 2 && bYs == 3 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI()) {
            this.qQ.ZAy(i7, list);
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ZAy(int i7, int i9, List<String> list) {
        List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy;
        List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy2;
        List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy3;
        List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy4;
        List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy5;
        List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy6;
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy() && this.ed.ed(i7, i9) && (listZAy6 = this.ed.ZAy(i7, i9)) != null && listZAy6.size() != 0) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.YF(), 1);
            return listZAy6;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys() && this.f18127pc.ed(i7, i9) && (listZAy5 = this.f18127pc.ZAy(i7, i9)) != null && listZAy5.size() != 0) {
            return listZAy5;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed() && this.JXf.ed(i7, i9) && (listZAy4 = this.JXf.ZAy(i7, i9)) != null && listZAy4.size() != 0) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.blP(), 1);
            return listZAy4;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf() && this.ys.ed(i7, i9) && (listZAy3 = this.ys.ZAy(i7, i9)) != null && listZAy3.size() != 0) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.VN(), 1);
            return listZAy3;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc() && this.HFI.ed(i7, i9) && (listZAy2 = this.HFI.ZAy(i7, i9)) != null && listZAy2.size() != 0) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.nZD(), 1);
            return listZAy2;
        }
        if (!com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI() || !this.qQ.ed(i7, i9) || (listZAy = this.qQ.ZAy(i7, i9)) == null || listZAy.size() == 0) {
            return null;
        }
        return listZAy;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public boolean ZAy(int i7, boolean z3) {
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.HFI hfi;
        com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy;
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.JXf jXf;
        com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy2;
        qQ qQVar;
        com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy3;
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ZAy zAy4;
        com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy5;
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ed edVar;
        com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy6;
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ed.ys ysVar;
        com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy7;
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy() && (ysVar = this.ed) != null && (zAy7 = this.CjQ) != null && ysVar.ed(i7, zAy7.ZAy())) {
            return true;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys() && (edVar = this.f18127pc) != null && (zAy6 = this.cMH) != null && edVar.ed(i7, zAy6.ZAy())) {
            return true;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed() && (zAy4 = this.JXf) != null && (zAy5 = this.JEb) != null && zAy4.ed(i7, zAy5.ZAy())) {
            return true;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf() && (qQVar = this.ys) != null && (zAy3 = this.par) != null && qQVar.ed(i7, zAy3.ZAy())) {
            return true;
        }
        if (!com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc() || (jXf = this.HFI) == null || (zAy2 = this.QgL) == null || !jXf.ed(i7, zAy2.ZAy())) {
            return com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI() && (hfi = this.qQ) != null && (zAy = this.TH) != null && hfi.ed(i7, zAy.ZAy());
        }
        return true;
    }
}
