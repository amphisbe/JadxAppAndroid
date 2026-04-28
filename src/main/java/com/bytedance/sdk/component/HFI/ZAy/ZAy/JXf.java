package com.bytedance.sdk.component.HFI.ZAy.ZAy;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.qQ;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements pc {
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy CjQ;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ys HFI;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy JEb;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ed JXf;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy QgL;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.pc ZAy;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy cMH;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy ed;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private qQ f18128pc;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy qQ;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.HFI ys;

    public JXf() {
        Context contextHFI = CjQ.qQ().HFI();
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy()) {
            this.qQ = CjQ.qQ().QgL();
            this.ZAy = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.pc(contextHFI, this.qQ);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys()) {
            if (CjQ.qQ().cMH() != null) {
                this.JEb = CjQ.qQ().cMH();
            } else {
                this.JEb = CjQ.qQ().TH();
            }
            this.JXf = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ed(contextHFI, this.JEb);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed()) {
            this.CjQ = CjQ.qQ().TH();
            this.ed = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy(contextHFI, this.CjQ);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf()) {
            this.cMH = CjQ.qQ().TH();
            this.f18128pc = new qQ(contextHFI, this.cMH);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc()) {
            this.par = CjQ.qQ().bzE();
            this.ys = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.HFI(contextHFI, this.par);
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI()) {
            this.QgL = CjQ.qQ().GEA();
            this.HFI = new com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ys(contextHFI, this.QgL);
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, int i7) {
        if (zAy == null) {
            return;
        }
        try {
            zAy.ed(System.currentTimeMillis());
            if (zAy.pc() == 0 && zAy.ys() == 1) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy()) {
                    this.ZAy.ZAy(zAy);
                    return;
                }
                return;
            }
            if (zAy.pc() == 3 && zAy.ys() == 2) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys()) {
                    this.JXf.ZAy(zAy);
                    return;
                }
                return;
            }
            if (zAy.pc() == 0 && zAy.ys() == 2) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed()) {
                    this.ed.ZAy(zAy);
                    return;
                }
                return;
            }
            if (zAy.pc() == 1 && zAy.ys() == 2) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf()) {
                    this.f18128pc.ZAy(zAy);
                }
            } else if (zAy.pc() == 1 && zAy.ys() == 3) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc()) {
                    this.ys.ZAy(zAy);
                }
            } else if (zAy.pc() == 2 && zAy.ys() == 3 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI()) {
                this.HFI.ZAy(zAy);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.uBq(), 1);
        }
    }

    public List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ed(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, int i7) {
        if (zAy.pc() == 0 && zAy.ys() == 1 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy()) {
            if (this.qQ.ed() <= i7) {
                return null;
            }
            List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy = this.ZAy.ZAy(this.qQ.ed() - i7, "_id");
            if (listZAy != null && listZAy.size() != 0) {
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.uH(), 1);
            }
            return listZAy;
        }
        if (zAy.pc() == 3 && zAy.ys() == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys()) {
            if (this.JEb.ed() > i7) {
                return this.JXf.ZAy(this.JEb.ed() - i7, "_id");
            }
        } else if (zAy.pc() == 0 && zAy.ys() == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed()) {
            if (this.CjQ.ed() > i7) {
                List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy2 = this.ed.ZAy(this.CjQ.ed() - i7, "_id");
                if (listZAy2 != null && listZAy2.size() != 0) {
                    com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.Ztl(), 1);
                }
                return listZAy2;
            }
        } else if (zAy.pc() == 1 && zAy.ys() == 2 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf()) {
            if (this.cMH.ed() > i7) {
                List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy3 = this.f18128pc.ZAy(this.cMH.ed() - i7, "_id");
                if (listZAy3 != null && listZAy3.size() != 0) {
                    com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.lU(), 1);
                }
                return listZAy3;
            }
        } else if (zAy.pc() == 1 && zAy.ys() == 3 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc()) {
            if (this.par.ed() > i7) {
                List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy4 = this.ys.ZAy(this.par.ed() - i7, "_id");
                if (listZAy4 != null && listZAy4.size() != 0) {
                    com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.RMZ(), 1);
                }
                return listZAy4;
            }
        } else if (zAy.pc() == 2 && zAy.ys() == 3 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI() && this.QgL.ed() > i7) {
            return this.HFI.ZAy(this.QgL.ed() - i7, "_id");
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public void ZAy(int i7, List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy = list.get(0);
        if (i7 == 200 || i7 == -1) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy zAy2 = com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc;
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy2.qld(), list.size());
            if (i7 != 200) {
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(zAy2.Zei(), list.size());
            }
            if (zAy.pc() == 0 && zAy.ys() == 1) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy()) {
                    this.ZAy.ed(list);
                    return;
                }
                return;
            }
            if (zAy.pc() == 3 && zAy.ys() == 2) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys()) {
                    this.JXf.ed(list);
                    return;
                }
                return;
            }
            if (zAy.pc() == 0 && zAy.ys() == 2) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed()) {
                    this.ed.ed(list);
                    return;
                }
                return;
            }
            if (zAy.pc() == 1 && zAy.ys() == 2) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf()) {
                    this.f18128pc.ed(list);
                }
            } else if (zAy.pc() == 1 && zAy.ys() == 3) {
                if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc()) {
                    this.ys.ed(list);
                }
            } else if (zAy.pc() == 2 && zAy.ys() == 3 && com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI()) {
                this.HFI.ed(list);
            }
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ZAy(int i7, int i9, List<String> list) {
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy()) {
            List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy = this.ZAy.ZAy("_id");
            if (ZAy(listZAy, list)) {
                listZAy.size();
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.hjQ(), 1);
                return listZAy;
            }
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys()) {
            List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy2 = this.JXf.ZAy("_id");
            if (ZAy(listZAy2, list)) {
                listZAy2.size();
                return listZAy2;
            }
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed()) {
            List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listZAy3 = this.ed.ZAy("_id");
            if (ZAy(listZAy3, list)) {
                listZAy3.size();
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.ycf(), 1);
                return listZAy3;
            }
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf()) {
            List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listEd = this.f18128pc.ed("_id");
            if (ZAy(listEd, list)) {
                listEd.size();
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.zJF(), 1);
                return listEd;
            }
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc()) {
            List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listEd2 = this.ys.ed("_id");
            if (ZAy(listEd2, list)) {
                listEd2.size();
                com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.Vgq(), 1);
                return listEd2;
            }
        }
        if (!com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI()) {
            return null;
        }
        List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> listEd3 = this.HFI.ed("_id");
        if (!ZAy(listEd3, list)) {
            return null;
        }
        listEd3.size();
        return listEd3;
    }

    private boolean ZAy(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.HFI.ZAy.pc.ZAy next = it.next();
                    if (next != null) {
                        String strJXf = next.JXf();
                        if (!TextUtils.isEmpty(strJXf) && list2.contains(strJXf)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public boolean ZAy(int i7, boolean z3) {
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ys ysVar;
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.HFI hfi;
        qQ qQVar;
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy zAy;
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ed edVar;
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.pc pcVar;
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy() && (pcVar = this.ZAy) != null && pcVar.ZAy(i7)) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.bzE(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ys() && (edVar = this.JXf) != null && edVar.ZAy(i7)) {
            return true;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ed() && (zAy = this.ed) != null && zAy.ZAy(i7)) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.GEA(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.JXf() && (qQVar = this.f18128pc) != null && qQVar.ZAy(i7)) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.NJ(), 1);
            return true;
        }
        if (!com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.pc() || (hfi = this.ys) == null || !hfi.ZAy(i7)) {
            return com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.HFI() && (ysVar = this.HFI) != null && ysVar.ZAy(i7);
        }
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.uLe(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.pc
    public void ZAy(int i7, long j) {
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.ZAy(i7, j);
        }
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ed edVar = this.JXf;
        if (edVar != null) {
            edVar.ZAy(i7, j);
        }
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy zAy = this.ed;
        if (zAy != null) {
            zAy.ZAy(i7, j);
        }
        qQ qQVar = this.f18128pc;
        if (qQVar != null) {
            qQVar.ZAy(i7, j);
        }
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.HFI hfi = this.ys;
        if (hfi != null) {
            hfi.ZAy(i7, j);
        }
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ys ysVar = this.HFI;
        if (ysVar != null) {
            ysVar.ZAy(i7, j);
        }
    }
}
