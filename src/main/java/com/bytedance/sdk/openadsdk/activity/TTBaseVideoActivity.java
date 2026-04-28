package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.component.reward.TH;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.par;
import com.bytedance.sdk.openadsdk.component.reward.view.cMH;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.lU;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.ed;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.GEA;
import com.bytedance.sdk.openadsdk.utils.gp;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements uH.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed {
    private final QgL.ed GEA;
    int HFI;
    protected gp JEb;
    protected com.bytedance.sdk.openadsdk.component.reward.ed.ed JXf;
    private final AtomicBoolean NJ;
    protected com.bytedance.sdk.openadsdk.QgL.HFI QgL;
    private boolean TH;
    public final String ZAy;
    private int bzE;
    int cMH;
    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ed;
    protected boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final uH f18347pc;
    boolean qQ;
    protected IListenerManager ys;

    public static class ZAy implements Runnable {
        boolean ZAy;
        AdSlot ed;

        public ZAy(boolean z3, AdSlot adSlot) {
            this.ZAy = z3;
            this.ed = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ZAy) {
                TH.ZAy(uLe.ZAy()).ZAy(this.ed);
            } else {
                com.bytedance.sdk.openadsdk.component.reward.ys.ZAy(uLe.ZAy()).ZAy(this.ed);
            }
        }
    }

    public TTBaseVideoActivity() {
        this.ZAy = hjQ() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.f18347pc = new uH(Looper.getMainLooper(), this);
        this.TH = false;
        this.bzE = 0;
        this.cMH = 1;
        this.GEA = new QgL.ed();
        this.par = false;
        this.NJ = new AtomicBoolean(false);
        this.QgL = new com.bytedance.sdk.openadsdk.QgL.HFI() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.QgL.HFI
            public void ZAy() {
                TTBaseVideoActivity.this.blP();
            }
        };
    }

    private void Vgq() {
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        this.JXf.ZAy(this.QgL);
        this.HFI = (int) this.ed.hjQ.Dvk();
        lw();
        ys();
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = this.ed.ed.AM();
        if (pcVarAM == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
            return;
        }
        pcVarZAy.ZAy(0L);
    }

    private boolean lU() {
        if (this.ed.cMH.get() && this.ed.qQ) {
            return false;
        }
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.ed.cMH.get();
        }
        return true;
    }

    private void uH() {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar;
        if (this.ed == null || (edVar = this.JXf) == null) {
            super.onBackPressed();
        } else {
            edVar.hjQ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public View GEA() {
        return this.ed.hjQ.pOH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public final void JEb() {
        if (this.NJ.compareAndSet(false, true)) {
            VN.ZAy("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            QgL();
        }
    }

    public void JXf() {
        setContentView(this.ed.pOH);
        this.ed.pOH.ZAy(this.JXf);
        this.JXf.ZAy(this, this.f18347pc);
        this.JXf.par();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void NJ() {
        if (!this.ed.bzE.getAndSet(true) || Ztl.JXf(this.ed.ed)) {
            this.ed.Ztl.ZAy();
        }
    }

    public abstract void QgL();

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void SEt() {
        this.par = true;
    }

    public void TH() {
        if (ycf() && !this.TH) {
            this.TH = true;
            getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = tTBaseVideoActivity.ed;
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.HFI hfi = zAy.lU;
                    float[] fArrZAy = zAy.uH.ZAy(tTBaseVideoActivity.cMH);
                    TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                    hfi.ZAy(fArrZAy, tTBaseVideoActivity2, tTBaseVideoActivity2.JXf);
                    TTBaseVideoActivity.this.YF();
                }
            });
        }
    }

    public void VN() {
        Message message = new Message();
        message.what = 400;
        if (hjQ()) {
            ZAy(10000);
        }
        this.f18347pc.sendMessageDelayed(message, 2000L);
    }

    public void YF() {
    }

    public void ZAy(Intent intent) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public List<hjQ> Ztl() {
        return this.ed.ed.OEd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void bzE() {
        this.ed.hjQ.OB();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void ed() {
        uH();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.ed == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.uH.ys()) {
            DZJ.ed((Activity) this);
        }
        if (Ztl.qQ(this.ed.ed) && !this.ed.cMH.get()) {
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        } else {
            if (!Ztl.ys(this.ed.ed) || this.ed.zJF.CjQ(com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ.ed)) {
                return;
            }
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        }
    }

    public abstract boolean hjQ();

    public abstract void lw();

    public void nZD() {
        this.f18347pc.removeMessages(400);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null) {
            return;
        }
        zAy.uH.ZAy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        uH();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy;
        super.onCreate(bundle);
        VN.ZAy("BVA", "onCreate ".concat(String.valueOf(this)));
        uLe.ed(getApplicationContext());
        if (!bzE.ys()) {
            finish();
            return;
        }
        hjQ hjqZAy = com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(getIntent(), bundle, this);
        if (hjqZAy == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.ed.ZAy(hjqZAy);
        this.cMH = hjqZAy.lAz();
        ZAy(hjqZAy, bundle);
        if (bundle != null) {
            if (hjqZAy.ms()) {
                this.NJ.set(true);
            }
            if (hjqZAy.OB() && (zAy = this.ed) != null) {
                zAy.TH.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ed;
            if (zAy2 != null) {
                zAy2.Ztl.qQ();
            }
        }
        try {
            JXf();
            Vgq();
        } catch (Throwable th) {
            VN.ZAy("TTAD.BVA", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.GEA.JXf.ed();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        VN.ZAy("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || this.JXf == null) {
            return;
        }
        if (zAy.zEM > 0 && zAy.TH.get()) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.ed.zEM);
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ed;
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(strValueOf, zAy2.ed, this.ZAy, zAy2.hjQ.ys());
            this.ed.zEM = 0L;
        }
        this.ed.RMZ.ed();
        this.f18347pc.removeCallbacksAndMessages(null);
        this.JXf.lw();
        com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.ed.ed);
        com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ed(this.ed.ed);
        AdSlot adSlotQzz = this.ed.ed.qzz();
        if (!this.ed.hjQ.gp() && adSlotQzz != null && TextUtils.isEmpty(adSlotQzz.getBidAdm()) && !this.ed.ed.PU()) {
            bzE.ed().post(new ZAy(hjQ(), adSlotQzz));
        }
        GEA.ZAy();
        gp gpVar = this.JEb;
        if (gpVar != null) {
            gpVar.ys();
            this.JEb = null;
        }
        this.GEA.ZAy(this);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        VN.ZAy("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.VN();
    }

    @Override // android.app.Activity
    public void onRestart() {
        hjQ hjq;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || (hjq = zAy.ed) == null) {
            return;
        }
        if (this.CjQ && !hjq.Ri() && !TextUtils.isEmpty(hjQ.ZAy(this, hjq))) {
            finish();
        }
        if (hjq.Ri()) {
            hjq.par(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar;
        super.onResume();
        VN.ZAy("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.ed == null || (edVar = this.JXf) == null) {
            return;
        }
        edVar.uLe();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        zAy.RW = true;
        this.GEA.ZAy(this, zAy.Al, zAy.iXK);
        if (lU()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ed;
            zAy2.SEt.ZAy(zAy2.ed.PSH());
        }
        this.ed.OB.GEA();
        this.ed.ms.lw();
        this.ed.zJF.TH();
        if (this.JXf.ed()) {
            this.ed.hjQ.ZAy(this.JXf);
            this.ed.hjQ.ZAy(false, this, this.bzE != 0);
        }
        this.bzE++;
        TH();
        cMH cmh = this.ed.Vgq;
        if (cmh != null) {
            cmh.qQ();
        }
        this.ed.uH.ZAy(this.f18347pc);
        this.JXf.blP();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (zAy.TH.get()) {
            this.ed.ed.qQ(true);
        }
        if (this.NJ.get()) {
            this.ed.ed.gp();
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(this.ed, bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        VN.ZAy("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null) {
            return;
        }
        zAy.ms.ms();
        com.bytedance.sdk.openadsdk.utils.pc.ZAy(this, this.ed.ed);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        VN.ZAy("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.nZD();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z3) {
        par parVar;
        super.onWindowFocusChanged(z3);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || (parVar = zAy.Ztl) == null) {
            return;
        }
        parVar.ed(z3);
        this.ed.Ztl.JXf(z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void par() {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.TH();
    }

    public abstract void pc();

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void pc(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void qQ() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void uLe() {
    }

    public boolean ycf() {
        return false;
    }

    public void ys() {
        if (Ztl.JXf(this.ed.ed)) {
            ZAy(false, ed.C0150ed.JXf);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar != null) {
            edVar.ZAy(this.ed.OB.HFI());
            this.JXf.Vgq();
        }
    }

    public void zJF() {
        hjQ hjq;
        lU lUVarLB;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy == null || (hjq = zAy.ed) == null || (lUVarLB = hjq.lB()) == null) {
            return;
        }
        if (lUVarLB.ed() == 1 || lUVarLB.ed() == 2) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ed;
            gp gpVar = new gp(zAy2, zAy2.ed);
            this.JEb = gpVar;
            NJ nj = this.ed.hjQ;
            if (nj != null) {
                nj.ZAy(gpVar);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(Bundle bundle) {
    }

    public IListenerManager ed(int i7) {
        if (this.ys == null) {
            this.ys = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy().ZAy(i7));
        }
        return this.ys;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean ZAy() {
        return true;
    }

    private void ZAy(hjQ hjq, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = new com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy(this, this.f18347pc, hjq, this, 0);
        this.ed = zAy;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(zAy, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            ZAy(intent);
            hjq.ZAy(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.ed.gon) {
            pc();
        }
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVarZAy = com.bytedance.sdk.openadsdk.component.reward.ed.HFI.ZAy(this.ed);
        this.JXf = edVarZAy;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ed;
        zAy2.cA = edVarZAy;
        GEA.ZAy(zAy2);
        Objects.toString(this.JXf);
    }

    public void ZAy(boolean z3, int i7) {
        ZAy(z3, false, i7);
    }

    public void ZAy(boolean z3, boolean z7, int i7) {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.ZAy(z3, z7, false, i7);
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.ZAy(message);
    }
}
