package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.JEb;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public final uH Bc;
    public final Activity DZJ;
    public boolean Dh;
    public final ys Dvk;
    public com.bytedance.sdk.openadsdk.component.reward.top.JXf Gse;
    public final int HFI;
    public final boolean JXf;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    public com.bytedance.sdk.openadsdk.common.TH f18436Ka;
    public final com.bytedance.sdk.openadsdk.core.QgL.pc.ed NK;
    public final com.bytedance.sdk.openadsdk.component.reward.view.QgL OB;
    public final JXf RMZ;
    public boolean Re;
    public final TH SEt;
    public com.bytedance.sdk.openadsdk.component.reward.par TGa;
    public final com.bytedance.sdk.openadsdk.component.reward.view.cMH Vgq;
    public final boolean XC;
    public final int ZAy;
    public boolean Zei;
    public final par Ztl;
    public String Zv;
    public boolean aM;
    public final Context bE;
    public int bkN;
    public com.bytedance.sdk.openadsdk.component.reward.ed.ed cA;
    public hjQ ed;
    public boolean gon;
    public com.bytedance.sdk.openadsdk.QgL.JEb gp;
    public final NJ hjQ;
    public float iXK;
    public boolean jPh;
    public boolean ju;
    public final HFI lU;
    public final uLe ms;
    public boolean mtK;
    public boolean nEt;
    private long pNG;
    public final com.bytedance.sdk.openadsdk.component.reward.view.JEb pOH;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public final boolean f18437pc;
    public final boolean qQ;
    public int qld;
    private long qzz;
    public com.bytedance.sdk.openadsdk.utils.bzE th;
    public final bzE uBq;
    public final QgL uH;
    public int uk;
    public boolean yZ;
    public final pc ycf;
    public final String ys;
    public final CjQ zJF;
    public int CjQ = 0;
    public int JEb = 0;
    public final AtomicBoolean cMH = new AtomicBoolean(false);
    public final AtomicBoolean par = new AtomicBoolean(false);
    public final AtomicBoolean QgL = new AtomicBoolean(false);
    public final AtomicBoolean TH = new AtomicBoolean(false);
    public final AtomicBoolean bzE = new AtomicBoolean(false);
    public final AtomicBoolean GEA = new AtomicBoolean(false);
    public final AtomicBoolean NJ = new AtomicBoolean(false);
    public final AtomicBoolean uLe = new AtomicBoolean(false);
    public final AtomicBoolean YF = new AtomicBoolean(false);
    public final AtomicBoolean blP = new AtomicBoolean(false);
    public final AtomicBoolean VN = new AtomicBoolean(false);
    public final AtomicBoolean nZD = new AtomicBoolean(false);
    public final AtomicBoolean lw = new AtomicBoolean(false);
    public boolean RW = false;
    public int Al = 1;
    public long zEM = 0;
    public com.bytedance.sdk.openadsdk.activity.CjQ Yh = null;
    public boolean igG = true;

    public ZAy(Activity activity, uH uHVar, hjQ hjq, com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar, int i7) {
        this.DZJ = activity;
        this.NK = edVar;
        Context contextZAy = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        this.bE = contextZAy;
        this.ed = hjq;
        this.ZAy = i7;
        this.Re = i7 == 0 || i7 == 1;
        this.XC = i7 == 0 || i7 == 2;
        this.Bc = uHVar;
        boolean z3 = hjq.qzz().getDurationSlotType() == 7;
        this.f18437pc = z3;
        this.ys = z3 ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.nEt = hjq.ys();
        this.qQ = VN.cMH(hjq);
        int iMwh = hjq.mwh();
        this.HFI = iMwh;
        this.yZ = com.bytedance.sdk.openadsdk.core.uLe.pc().NJ(String.valueOf(iMwh));
        this.JXf = com.bytedance.sdk.openadsdk.core.settings.TH.JA().TH(String.valueOf(iMwh));
        this.uH = new QgL(this);
        this.OB = i7 == 2 ? new com.bytedance.sdk.openadsdk.component.reward.view.TH(this) : hjq.ys() ? new com.bytedance.sdk.openadsdk.component.reward.view.QgL(this) : new com.bytedance.sdk.openadsdk.component.reward.view.par(this);
        this.pOH = new com.bytedance.sdk.openadsdk.component.reward.view.JEb(this);
        this.hjQ = new NJ(this);
        this.ycf = new pc(this);
        this.zJF = new CjQ(this, hjq);
        this.Vgq = new com.bytedance.sdk.openadsdk.component.reward.view.cMH(this);
        this.ms = new uLe(this);
        this.uBq = new bzE(this);
        this.SEt = new TH(this);
        this.Dvk = new ys(this);
        this.Ztl = new par(this);
        this.lU = new HFI(this);
        this.RMZ = new JXf(this);
        this.gp = new com.bytedance.sdk.openadsdk.QgL.JEb(contextZAy);
        this.th = com.bytedance.sdk.openadsdk.utils.JEb.ZAy(activity, new JEb.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy.1
            @Override // com.bytedance.sdk.openadsdk.utils.JEb.ZAy
            public View ZAy() {
                com.bytedance.sdk.openadsdk.component.reward.view.QgL qgL = ZAy.this.OB;
                if (qgL != null) {
                    return qgL.cMH();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.JEb.ZAy
            public void ed() {
                TH th = ZAy.this.SEt;
                if (th != null) {
                    th.ys();
                }
            }
        });
    }

    public long JXf() {
        return (SystemClock.elapsedRealtime() - this.qzz) + this.pNG;
    }

    public void ZAy(boolean z3) {
        this.gon = z3;
        this.SEt.pc(z3);
    }

    public void ed() {
        if (this.qzz <= 0) {
            this.qzz = SystemClock.elapsedRealtime();
        }
        this.pNG = (SystemClock.elapsedRealtime() - this.qzz) + this.pNG;
    }

    public boolean pc() {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        return !this.ju || (cjQ = this.Yh) == null || !(cjQ instanceof com.bytedance.sdk.openadsdk.activity.ys) || ((com.bytedance.sdk.openadsdk.activity.ys) cjQ).ZAy;
    }

    public void ZAy() {
        this.qzz = SystemClock.elapsedRealtime();
    }
}
