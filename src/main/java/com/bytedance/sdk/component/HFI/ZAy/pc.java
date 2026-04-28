package com.bytedance.sdk.component.HFI.ZAy;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.nZD;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static final pc ZAy = new pc();

    private boolean JXf() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    private void ed(ZAy zAy, Context context) {
        JXf.ZAy(context, "context == null");
        JXf.ZAy(zAy, "AdLogConfig == null");
        JXf.ZAy(zAy.pc(), "AdLogDepend ==null");
    }

    public void ZAy(ZAy zAy, Context context) {
        ed(zAy, context);
        CjQ.qQ().ZAy(context);
        CjQ.qQ().ZAy(zAy.cMH());
        CjQ.qQ().ed(zAy.qQ());
        CjQ.qQ().JXf(zAy.CjQ());
        CjQ.qQ().ZAy(zAy.ed());
        CjQ.qQ().pc(zAy.JEb());
        CjQ.qQ().ys(zAy.HFI());
        CjQ.qQ().ZAy(zAy.ZAy() == null ? com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ys.ZAy : zAy.ZAy());
        CjQ.qQ().ed(zAy.par());
        CjQ.qQ().ZAy(zAy.pc());
        CjQ.qQ().ZAy(zAy.JXf());
        CjQ.qQ().ZAy(zAy.ys());
        com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf.ZAy(zAy.TH());
        com.bytedance.sdk.component.HFI.ZAy.ed.JXf.JXf.ed(zAy.QgL());
        ZAy(zAy);
    }

    public void ed() {
        final ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ == null || CjQ.qQ().HFI() == null || ysVarNJ.pc() == null) {
            return;
        }
        if (CjQ.qQ().ed()) {
            if (ZAy(CjQ.qQ().HFI(), ysVarNJ)) {
                CjQ.qQ().par();
                return;
            } else if (JXf()) {
                ysVarNJ.pc().execute(new com.bytedance.sdk.component.HFI.ZAy.ys.ys("stop") { // from class: com.bytedance.sdk.component.HFI.ZAy.pc.3
                    @Override // java.lang.Runnable
                    public void run() {
                        pc.this.ed(ysVarNJ.HFI());
                    }
                });
                return;
            } else {
                ed(ysVarNJ.HFI());
                return;
            }
        }
        CjQ.qQ().par();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(int i7) {
        if (i7 == 0) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ZAy.ed();
        } else if (i7 == 1) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed.ed();
        }
    }

    private void ed(final com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        final ys ysVarNJ = CjQ.qQ().NJ();
        if (zAy == null || ysVarNJ == null || CjQ.qQ().HFI() == null || ysVarNJ.pc() == null) {
            return;
        }
        if (CjQ.qQ().ed()) {
            if (ZAy(CjQ.qQ().HFI(), ysVarNJ)) {
                CjQ.qQ().ZAy(zAy);
                return;
            }
            JXf();
            if (JXf()) {
                ysVarNJ.pc().execute(new com.bytedance.sdk.component.HFI.ZAy.ys.ys("dispatchEvent") { // from class: com.bytedance.sdk.component.HFI.ZAy.pc.4
                    @Override // java.lang.Runnable
                    public void run() {
                        pc.this.ZAy(zAy, ysVarNJ.HFI());
                    }
                });
                return;
            } else {
                ZAy(zAy, ysVarNJ.HFI());
                return;
            }
        }
        CjQ.qQ().ZAy(zAy);
    }

    private void ZAy(ZAy zAy) {
        Executor executorYs;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ed()) {
            com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy();
            return;
        }
        ys ysVarPc = zAy.pc();
        if (ysVarPc == null || !com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ed() || (executorYs = ysVarPc.ys()) == null) {
            return;
        }
        executorYs.execute(new Runnable() { // from class: com.bytedance.sdk.component.HFI.ZAy.pc.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy();
            }
        });
    }

    public void ZAy(boolean z3) {
        CjQ.qQ().ZAy(z3);
    }

    private boolean ZAy(Context context, ys ysVar) {
        if (context == null || ysVar == null) {
            return false;
        }
        if (ysVar.HFI() == 2) {
            return true;
        }
        if (ysVar.HFI() == 1) {
            return ysVar.bzE();
        }
        try {
            return nZD.ZAy(context);
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    public void ZAy() {
        final ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ == null || CjQ.qQ().HFI() == null || ysVarNJ.pc() == null) {
            return;
        }
        if (CjQ.qQ().ed()) {
            if (ZAy(CjQ.qQ().HFI(), ysVarNJ)) {
                CjQ.qQ().JEb();
                return;
            } else if (JXf()) {
                ysVarNJ.pc().execute(new com.bytedance.sdk.component.HFI.ZAy.ys.ys("start") { // from class: com.bytedance.sdk.component.HFI.ZAy.pc.2
                    @Override // java.lang.Runnable
                    public void run() {
                        pc.this.ZAy(ysVarNJ.HFI());
                    }
                });
                return;
            } else {
                ZAy(ysVarNJ.HFI());
                return;
            }
        }
        CjQ.qQ().JEb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7) {
        if (i7 == 0) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ZAy.ZAy();
        } else if (i7 == 1) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed.ZAy();
        }
    }

    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        ed(zAy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy, int i7) {
        if (i7 == 0) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ZAy.ZAy(zAy);
        } else if (i7 == 1) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed.ZAy(zAy);
        }
    }

    public void ZAy(final String str, final List<String> list, final boolean z3, Map<String, String> map, final int i7, final String str2) {
        final ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ == null || CjQ.qQ().HFI() == null || ysVarNJ.pc() == null) {
            return;
        }
        if (ysVarNJ.CjQ()) {
            if (ysVarNJ.HFI() == 1) {
                if (list == null || list.isEmpty()) {
                    return;
                }
            } else if (ysVarNJ.HFI() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
                return;
            }
            if (CjQ.qQ().ed() && !ZAy(CjQ.qQ().HFI(), ysVarNJ)) {
                if (JXf()) {
                    ysVarNJ.pc().execute(new com.bytedance.sdk.component.HFI.ZAy.ys.ys("trackFailed") { // from class: com.bytedance.sdk.component.HFI.ZAy.pc.5
                        @Override // java.lang.Runnable
                        public void run() {
                            pc.this.ZAy(str, (List<String>) list, z3, ysVarNJ.HFI(), i7, str2);
                        }
                    });
                    return;
                } else {
                    ZAy(str, list, z3, ysVarNJ.HFI(), i7, str2);
                    return;
                }
            }
            CjQ.qQ().ZAy(str, list, z3, map, i7, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str, List<String> list, boolean z3, int i7, int i9, String str2) {
        if (i7 == 0) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ZAy.ZAy(str, list, z3);
        } else if (i7 == 1) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed.ZAy(str, list, z3, i9, str2);
        }
    }

    public void ZAy(final String str, final boolean z3) {
        final ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ == null || CjQ.qQ().HFI() == null || ysVarNJ.pc() == null || !ysVarNJ.CjQ()) {
            return;
        }
        if (ysVarNJ.HFI() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (CjQ.qQ().ed() && !ZAy(CjQ.qQ().HFI(), ysVarNJ)) {
            if (JXf()) {
                ysVarNJ.pc().execute(new com.bytedance.sdk.component.HFI.ZAy.ys.ys("trackFailed") { // from class: com.bytedance.sdk.component.HFI.ZAy.pc.6
                    @Override // java.lang.Runnable
                    public void run() {
                        pc.this.ZAy(str, ysVarNJ.HFI(), z3);
                    }
                });
                return;
            } else {
                ZAy(str, ysVarNJ.HFI(), z3);
                return;
            }
        }
        CjQ.qQ().ZAy(str, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str, int i7, boolean z3) {
        if (i7 == 0) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ZAy.ZAy(str);
        } else if (i7 == 1) {
            com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed.ZAy(str, z3);
        }
    }
}
