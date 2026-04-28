package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends cMH implements Handler.Callback {
    boolean HFI;
    int JXf;
    boolean ZAy;
    private final Handler blP;
    long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    int f18440pc;
    int ys;

    public qQ(ZAy zAy) {
        super(zAy);
        this.blP = new Handler(this);
        this.ZAy = false;
        this.ed = 0L;
        this.JXf = 0;
        this.f18440pc = 0;
        this.ys = 0;
        this.HFI = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void QgL() {
        boolean z3 = false;
        boolean z7 = (1.0f - (((float) this.JXf) / ((float) this.f18440pc))) * 100.0f >= ((float) com.bytedance.sdk.openadsdk.core.uLe.pc().zJF(String.valueOf(this.par.HFI)).HFI);
        int iZAy = com.bytedance.sdk.openadsdk.core.uLe.pc().ZAy(String.valueOf(this.par.HFI));
        if (iZAy == 0) {
            com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.uLe;
            boolean zHFI = zAy != null ? zAy.HFI() : false;
            if (this.bzE) {
                zHFI = true;
            }
            if (z7 && zHFI) {
                z3 = true;
            }
        } else if (iZAy == 1) {
            z3 = z7;
        }
        if (z3) {
            this.par.NK.ed(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void CjQ() {
        if (this.TH) {
            this.blP.removeMessages(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);
            this.blP.removeMessages(600);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void HFI() {
        if (this.TH && !this.GEA) {
            super.HFI();
            this.blP.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public boolean JEb() {
        return this.HFI;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void JXf() {
        if (this.TH) {
            this.qQ = true;
            this.uLe.ZAy();
            if (Ztl.cMH(this.JEb)) {
                this.par.ms.HFI();
            }
            this.f18440pc = this.JEb.QTp();
            this.ys = com.bytedance.sdk.openadsdk.core.uLe.pc().ZAy(String.valueOf(this.par.HFI), this.JEb.Cxj());
            this.ed = System.currentTimeMillis();
            if (!this.par.ju) {
                Handler handler = this.blP;
                handler.sendMessage(handler.obtainMessage(AVMDLDataLoader.KeyIsMaxIpCountEachDomain, this.f18440pc, 0));
            }
            this.par.NK.NJ();
            com.bytedance.sdk.openadsdk.component.reward.par parVar = this.par.TGa;
            if (parVar != null) {
                parVar.ZAy(this.f18440pc);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public com.bytedance.sdk.openadsdk.QgL.HFI ed() {
        return new com.bytedance.sdk.openadsdk.QgL.HFI() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.qQ.1
            @Override // com.bytedance.sdk.openadsdk.QgL.HFI
            public void ZAy() {
                qQ.this.QgL();
            }
        };
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900 && this.qQ && Ztl.JXf(this.par.ed) && !this.YF.get()) {
            int i7 = message.arg1;
            if (i7 > 0) {
                this.par.SEt.pc(true);
                int i9 = this.ys - (this.f18440pc - i7);
                if (i9 == i7) {
                    this.par.SEt.ZAy(String.valueOf(i7), null);
                } else if (i9 > 0) {
                    this.par.SEt.ZAy(String.valueOf(i7), String.format(hjQ.ZAy(this.par.DZJ.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(i9)));
                } else {
                    this.HFI = true;
                    if (Ztl.cMH(this.par.ed)) {
                        this.par.SEt.JXf();
                        this.par.SEt.ys(true);
                    } else {
                        this.par.blP.set(true);
                        this.par.cA.GEA();
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = AVMDLDataLoader.KeyIsMaxIpCountEachDomain;
                int i10 = i7 - 1;
                messageObtain.arg1 = i10;
                this.blP.sendMessageDelayed(messageObtain, 1000L);
                this.JXf = i10;
            } else {
                this.HFI = true;
                if (!Ztl.cMH(this.JEb) || (Ztl.lw(this.JEb) && this.uLe.ys())) {
                    this.par.SEt.pc(false);
                    this.par.blP.set(true);
                    this.par.cA.GEA();
                } else {
                    this.par.SEt.JXf();
                    this.par.SEt.ys(true);
                }
                com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.uLe;
                if (zAy == null || zAy.ys()) {
                    this.bzE = true;
                }
            }
            QgL();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void pc() {
        com.bytedance.sdk.openadsdk.core.widget.ed edVar;
        if (this.TH) {
            super.pc();
            if (DeviceUtils.qQ() == 0) {
                this.par.yZ = true;
            }
            ZAy zAy = this.par;
            if (zAy.yZ) {
                zAy.SEt.ed(true);
                JXf(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar2 = this.par.cA;
            if ((edVar2 == null || (edVar = edVar2.TH) == null || !edVar.isShowing()) && qQ() > 0) {
                ZAy(0L);
            }
        }
    }

    public int qQ() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void ys() {
        if (this.TH) {
            super.ys();
            if (Ztl.JXf(this.par.ed)) {
                this.par.Bc.removeMessages(600);
            }
            this.blP.removeMessages(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void ZAy() {
        if (this.TH && !this.QgL) {
            super.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void ZAy(boolean z3) {
        if (this.NJ != null) {
            try {
                com.bytedance.sdk.openadsdk.VN.ZAy.ed edVarZAy = com.bytedance.sdk.openadsdk.VN.ZAy.pc.ZAy().ZAy(this.JEb, this.NJ, ed());
                this.uLe = edVarZAy;
                edVarZAy.ZAy(this.par.NK);
            } catch (Throwable th) {
                VN.JXf("RVIVPlayableNewManager", "PreRender injection exception" + th.getMessage());
            }
            if (this.uLe == null) {
                super.ZAy(z3);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void ZAy(int i7) {
        this.JXf = i7;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.cMH
    public void ZAy(long j) {
        if (this.TH && this.qQ && !this.par.par.get()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = AVMDLDataLoader.KeyIsMaxIpCountEachDomain;
            messageObtain.arg1 = qQ();
            this.blP.sendMessageDelayed(messageObtain, j);
        }
    }
}
