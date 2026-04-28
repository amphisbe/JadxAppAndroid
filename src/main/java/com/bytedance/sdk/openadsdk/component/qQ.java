package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.component.HFI;
import com.bytedance.sdk.openadsdk.core.CjQ;
import com.bytedance.sdk.openadsdk.core.VN;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.RMZ;
import com.bytedance.sdk.openadsdk.core.model.Vgq;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.nZD;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.OB;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements uH.ZAy {
    private int CjQ;
    private AdSlot HFI;
    private final HFI JXf;
    private final Context ZAy;
    private final lw<com.bytedance.sdk.openadsdk.pc.ZAy> ed;
    private PAGAppOpenAdLoadListener qQ;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AtomicBoolean f18411pc = new AtomicBoolean(false);
    private int ys = 0;
    private volatile int JEb = 0;
    private final RMZ cMH = new RMZ();

    public qQ(Context context) {
        if (context != null) {
            this.ZAy = context.getApplicationContext();
        } else {
            this.ZAy = uLe.ZAy();
        }
        this.ed = uLe.JXf();
        this.JXf = HFI.ZAy(this.ZAy);
    }

    private void JXf(final AdSlot adSlot) {
        final OB obEd = OB.ed();
        Vgq vgq = new Vgq();
        vgq.par = this.cMH;
        vgq.f18545pc = 1;
        vgq.JEb = 2;
        this.ed.ZAy(adSlot, vgq, 3, (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.component.qQ.1
            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
                qQ.this.JEb = 3;
                qQ.this.ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(2, 100, i7, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                qQ.this.ZAy(zAy, jXf, adSlot, obEd);
            }
        });
    }

    private void ed(AdSlot adSlot) {
        this.JEb = 1;
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            JXf(adSlot);
        } else {
            pc(adSlot);
        }
    }

    private void pc(final AdSlot adSlot) {
        final OB obEd = OB.ed();
        Vgq vgq = new Vgq();
        vgq.par = this.cMH;
        vgq.f18545pc = 1;
        vgq.JEb = 2;
        this.ed.ZAy(adSlot, vgq, 3, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.qQ.2
            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
                qQ.this.JEb = 3;
                qQ.this.ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(2, 100, i7, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                qQ.this.ZAy(zAy, jXf, adSlot, obEd);
            }
        });
    }

    public static qQ ZAy(Context context) {
        return new qQ(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        final OB obEd = OB.ed();
        Vgq vgq = new Vgq();
        vgq.par = this.cMH;
        vgq.f18545pc = 1;
        vgq.JEb = 2;
        this.JEb = 1;
        this.ed.ZAy(this.HFI, vgq, 3, (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.component.qQ.5
            boolean ZAy = false;

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public String ZAy() {
                return qQ.this.JXf.JXf(qQ.this.ys);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) throws Throwable {
                hjQ hjqHFI;
                if (zAy != null && zAy.ys() && (hjqHFI = zAy.HFI()) != null) {
                    boolean zYs = hjQ.ys(hjqHFI);
                    if (!hjqHFI.zJF() && zYs && TextUtils.isEmpty(qQ.this.JXf.ZAy(hjqHFI))) {
                        this.ZAy = false;
                        com.bytedance.sdk.openadsdk.component.pc.ZAy.ed(zAy.HFI());
                    } else {
                        this.ZAy = true;
                    }
                    com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy(hjqHFI);
                }
                return this.ZAy;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
                qQ.this.JEb = 3;
                qQ.this.ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(2, 100, i7, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (this.ZAy) {
                    qQ.this.ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 101, zAy.HFI(), (com.bytedance.sdk.openadsdk.core.model.ZAy) null));
                } else {
                    qQ qQVar = qQ.this;
                    qQVar.ZAy(zAy, jXf, qQVar.HFI, obEd);
                }
            }
        });
    }

    public void ZAy(AdSlot adSlot, com.bytedance.sdk.openadsdk.common.HFI hfi, int i7) {
        if (hfi == null) {
            return;
        }
        if (i7 <= 0) {
            i7 = 3500;
        }
        this.HFI = adSlot;
        this.cMH.ZAy = !TextUtils.isEmpty(adSlot.getBidAdm());
        if (hfi instanceof PAGAppOpenAdLoadListener) {
            this.qQ = (PAGAppOpenAdLoadListener) hfi;
        }
        this.ys = ZAy(this.HFI);
        this.CjQ = i7;
        this.cMH.ZAy(OB.ed());
        if (this.cMH.ZAy) {
            ed(this.HFI);
        } else {
            new uH(bzE.ed().getLooper(), this).sendEmptyMessageDelayed(1, i7);
            ZAy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf() throws Throwable {
        hjQ hjqPc = this.JXf.pc(this.ys);
        if (hjqPc != null) {
            if (hjqPc.qzz() == null) {
                hjqPc.ZAy(this.HFI);
            }
            com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy(hjqPc);
            boolean zYs = hjQ.ys(hjqPc);
            if (!hjqPc.zJF() && zYs) {
                if (TextUtils.isEmpty(this.JXf.ZAy(hjqPc))) {
                    ZAy(false);
                    com.bytedance.sdk.openadsdk.component.pc.ZAy.ed(hjqPc);
                    return;
                } else {
                    ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 101, hjqPc, (com.bytedance.sdk.openadsdk.core.model.ZAy) null));
                    return;
                }
            }
            ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 101, hjqPc, (com.bytedance.sdk.openadsdk.core.model.ZAy) null));
            return;
        }
        ZAy(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf, AdSlot adSlot, OB ob2) {
        this.JEb = 2;
        if (zAy != null && zAy.pc() != null && zAy.pc().size() != 0) {
            final hjQ hjq = zAy.pc().get(0);
            long jDh = hjq.Dh();
            this.cMH.ed = jDh;
            boolean zQQ = hjQ.qQ(hjq);
            if (hjq.zJF()) {
                ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 100, hjq, zAy));
                return;
            }
            if (!zQQ && !hjq.PU()) {
                if (hjQ.ys(hjq)) {
                    int iCMH = uLe.pc().cMH();
                    if (iCMH != 1 && iCMH != 3) {
                        ZAy(hjq, adSlot, !this.cMH.ZAy, zAy);
                        if (this.cMH.ZAy) {
                            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(hjq, ob2.pc());
                            if (jDh == 0) {
                                this.cMH.ZAy(2);
                                ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 100, hjq, zAy));
                                return;
                            } else {
                                bzE.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.qQ.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        qQ.this.cMH.ZAy(2);
                                        qQ.this.ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 100, hjq, zAy));
                                    }
                                }, jDh);
                                return;
                            }
                        }
                        return;
                    }
                    RMZ rmz = this.cMH;
                    rmz.ed = -1L;
                    rmz.ZAy(3);
                    ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 100, hjq, zAy));
                    ZAy(hjq, adSlot, false, zAy);
                    return;
                }
                RMZ rmz2 = this.cMH;
                rmz2.ed = -1L;
                rmz2.ZAy(3);
                ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 100, hjq, zAy));
                ZAy(hjq, false, zAy);
                return;
            }
            ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(1, 100, hjq, zAy));
            if (hjQ.ys(hjq)) {
                ZAy(hjq, adSlot, false, zAy);
                return;
            } else {
                ZAy(hjq, false, zAy);
                return;
            }
        }
        this.JEb = 3;
        ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(2, 100, 20001, CjQ.ZAy(20001)));
        jXf.ZAy(-3);
        jXf.JXf(3);
        com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
    }

    private void ZAy() {
        Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.qQ.4
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
                    qQ.this.ed();
                } else {
                    qQ.this.JXf();
                }
            }
        });
    }

    private void ZAy(boolean z3) {
        if (z3) {
            this.JXf.HFI(this.ys);
        }
        ed(this.HFI);
    }

    private void ZAy(final hjQ hjq, AdSlot adSlot, final boolean z3, final com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        this.JXf.ZAy(hjq, adSlot, this.cMH, new HFI.ed() { // from class: com.bytedance.sdk.openadsdk.component.qQ.6
            @Override // com.bytedance.sdk.openadsdk.component.HFI.ed
            public void ZAy() {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: video load success");
                if (z3) {
                    qQ.this.JEb = 4;
                    com.bytedance.sdk.openadsdk.component.ys.ed edVar = new com.bytedance.sdk.openadsdk.component.ys.ed(1, 100, hjq, zAy);
                    edVar.ZAy(true);
                    qQ.this.ZAy(edVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.HFI.ed
            public void ZAy(int i7, String str) {
                if (z3) {
                    qQ.this.JEb = 5;
                    qQ.this.ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(2, 100, 10003, CjQ.ZAy(10003)));
                }
            }
        });
    }

    private void ZAy(final hjQ hjq, final boolean z3, final com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        this.JXf.ZAy(hjq, this.cMH, new HFI.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.qQ.7
            @Override // com.bytedance.sdk.openadsdk.component.HFI.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy.ed edVar) {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: image load success");
                if (z3) {
                    qQ.this.JEb = 4;
                    com.bytedance.sdk.openadsdk.component.ys.ed edVar2 = new com.bytedance.sdk.openadsdk.component.ys.ed(1, 100, hjq, zAy);
                    edVar2.ZAy(true);
                    qQ.this.ZAy(edVar2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.HFI.ZAy
            public void ZAy() {
                Log.d("TTAppOpenAdLoadManager", "preLoadFail: image load fail");
                if (z3) {
                    qQ.this.JEb = 5;
                    qQ.this.ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(2, 100, 10003, CjQ.ZAy(10003)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.component.ys.ed edVar) {
        int iEd = edVar.ed();
        int iJXf = edVar.JXf();
        if (this.f18411pc.get()) {
            return;
        }
        if (iEd != 1) {
            if (iEd == 2 || iEd == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.qQ;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(edVar.ys(), edVar.HFI());
                }
                this.f18411pc.set(true);
                if (iEd == 3) {
                    com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(this.JEb, this.CjQ);
                    return;
                }
                return;
            }
            return;
        }
        if (iJXf == 100 && !this.cMH.ZAy) {
            this.JXf.ZAy(new com.bytedance.sdk.openadsdk.component.ys.ZAy(this.ys, edVar.pc(), edVar.ZAy()));
        }
        if (this.qQ != null) {
            this.qQ.onAdLoaded(new pc(this.ZAy, edVar.pc(), iJXf == 101, this.HFI));
        }
        this.f18411pc.set(true);
        if (iJXf == 101) {
            com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(edVar.pc(), this.cMH.ZAy().pc());
        } else if (iJXf == 100) {
            com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(edVar.pc(), 0, this.cMH);
        }
    }

    public int ZAy(AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        if (message.what != 1 || this.f18411pc.get()) {
            return;
        }
        ZAy(new com.bytedance.sdk.openadsdk.component.ys.ed(3, 102, 10002, CjQ.ZAy(10002)));
    }
}
