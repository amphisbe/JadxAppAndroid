package com.bytedance.sdk.openadsdk.component.reward.ed;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.TH;
import com.bytedance.sdk.openadsdk.component.reward.view.QgL;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.cMH;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.YF;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.par;
import com.bytedance.sdk.openadsdk.pc.ed;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.bzE;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class ed extends com.bytedance.sdk.openadsdk.component.reward.ed.ZAy {
    private com.bytedance.sdk.openadsdk.QgL.HFI GEA;
    protected com.bytedance.sdk.openadsdk.core.ed.ys QgL;
    public com.bytedance.sdk.openadsdk.core.widget.ed TH;
    public LinearLayout bzE;
    protected String par;

    public interface ZAy {
        void ZAy(boolean z3);
    }

    public ed(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        super(zAy);
    }

    public RFEndCardBackUpLayout CjQ() {
        return new RFEndCardBackUpLayout(this.ZAy.bE);
    }

    public void GEA() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        if (!zAy.qQ && zAy.pc()) {
            this.ZAy.SEt.ys();
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
            if (zAy2.ju && (zAy2.Yh instanceof com.bytedance.sdk.openadsdk.activity.ZAy)) {
                return;
            }
            zAy2.OB.HFI(0);
        }
    }

    public abstract boolean HFI();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View JEb() {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ed.ed.JEb():android.view.View");
    }

    public void NJ() {
        this.cMH.removeMessages(300);
    }

    public void QgL() {
        LinearLayout linearLayout = (LinearLayout) this.ZAy.pOH.findViewById(NJ.TH);
        this.bzE = linearLayout;
        DZJ.ZAy((View) linearLayout, 8);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        zAy.f18436Ka = new TH(zAy.DZJ, zAy.ed, "landingpage_endcard");
        this.ZAy.f18436Ka.JXf().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ed.ed.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ed.this.ZAy.OB.cMH().performClick();
            }
        });
        this.bzE.addView(this.ZAy.f18436Ka.ys(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
        zAy2.ms.ZAy(zAy2.f18436Ka);
    }

    public void TH() {
    }

    public void VN() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        if (zAy == null) {
            return;
        }
        zAy.RW = false;
        boolean z3 = zAy.yZ;
        if (!zAy.par.get()) {
            this.ZAy.hjQ.GEA();
        }
        NJ();
        this.ZAy.ms.nZD();
        this.ZAy.zJF.NJ();
        this.ZAy.lw.set(true);
        if (this.ZAy.cMH.get()) {
            this.ZAy.nZD.set(true);
        }
        bzE bze = this.ZAy.th;
        if (bze != null) {
            bze.ed();
        }
        this.ZAy.ed();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Vgq() {
        /*
            r4 = this;
            boolean r0 = r4.HFI()
            if (r0 != 0) goto L16
            boolean r0 = r4 instanceof com.bytedance.sdk.openadsdk.component.reward.ed.qQ
            if (r0 != 0) goto Le
            boolean r0 = r4 instanceof com.bytedance.sdk.openadsdk.component.reward.ed.CjQ
            if (r0 == 0) goto L16
        Le:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r4.ZAy
            com.bytedance.sdk.openadsdk.component.reward.ZAy.par r0 = r0.Ztl
            r0.ed()
            return
        L16:
            com.bytedance.sdk.openadsdk.core.QgL.pc.ed r0 = r4.JEb
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r4.ys
            long r1 = r1.bzE()
            r3 = 0
            boolean r0 = r0.ZAy(r1, r3)
            if (r0 != 0) goto L4f
            com.bytedance.sdk.component.utils.uH r0 = r4.cMH
            r1 = 300(0x12c, float:4.2E-43)
            r0.removeMessages(r1)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r4.ZAy
            boolean r1 = r0.ju
            if (r1 == 0) goto L3e
            com.bytedance.sdk.openadsdk.activity.CjQ r0 = r0.Yh
            boolean r1 = r0 instanceof com.bytedance.sdk.openadsdk.activity.ZAy
            if (r1 == 0) goto L3e
            com.bytedance.sdk.openadsdk.activity.ZAy r0 = (com.bytedance.sdk.openadsdk.activity.ZAy) r0
            r0.zJF()
            goto L4f
        L3e:
            int r0 = com.bytedance.sdk.openadsdk.pc.ed.C0150ed.ZAy
            r4.ZAy(r0)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r0 = r4.ys
            boolean r1 = r0.SEt()
            r1 = r1 ^ 1
            r2 = 4
            r0.ZAy(r1, r2)
        L4f:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r4.ZAy
            if (r0 == 0) goto L6e
            com.bytedance.sdk.openadsdk.core.model.hjQ r1 = r0.ed
            if (r1 == 0) goto L6e
            com.bytedance.sdk.openadsdk.utils.bzE r0 = r0.th
            if (r0 == 0) goto L6e
            boolean r0 = r1.RU()
            if (r0 == 0) goto L6e
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r4.ZAy
            com.bytedance.sdk.openadsdk.utils.bzE r1 = r0.th
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r0 = r0.hjQ
            long r2 = r0.Vgq()
            r1.ZAy(r2)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ed.ed.Vgq():void");
    }

    public void YF() {
        int i7;
        if (this.ZAy.cMH.get()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            if (!zAy.qQ && zAy.nZD.getAndSet(false) && ((i7 = this.ZAy.CjQ) >= 0 || i7 == -1)) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
                messageObtain.arg1 = zAy2.CjQ;
                zAy2.Bc.sendMessage(messageObtain);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.ZAy;
        if (zAy3.JEb <= 0 || !zAy3.lw.getAndSet(false)) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = AVMDLDataLoader.KeyIsMaxIpCountEachDomain;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = this.ZAy;
        messageObtain2.arg1 = zAy4.JEb;
        zAy4.Bc.sendMessage(messageObtain2);
    }

    public abstract void ZAy(FrameLayout frameLayout);

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ZAy
    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar, uH uHVar) {
        super.ZAy(edVar, uHVar);
        if (this.ZAy.ed.ys()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            if (zAy.Re) {
                zAy.ms.ZAy(false);
            }
        }
        if (Ztl.uLe(this.ZAy.ed)) {
            this.ZAy.zJF.QgL();
        }
    }

    public boolean Ztl() {
        return true;
    }

    public void blP() {
    }

    public void bzE() {
        com.bytedance.sdk.openadsdk.core.widget.ed edVar = this.TH;
        if (edVar == null || !edVar.isShowing()) {
            return;
        }
        this.TH.dismiss();
    }

    public View cMH() {
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar;
        if (this.ed.TGa() != 5) {
            qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(this.ZAy.DZJ);
            qQVar.setId(NJ.ATA);
        } else {
            qQVar = null;
        }
        Objects.toString(qQVar);
        return qQVar;
    }

    public void hjQ() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ cjQ;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.TH th;
        if (uLe.pc().VN(String.valueOf(this.ZAy.HFI)) == 1) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            int iZAy = zAy.f18437pc ? Ztl.JXf(zAy.ed) ? uLe.pc().ZAy(String.valueOf(this.ZAy.HFI), true) : this.ZAy.ed.Tkq() : Ztl.JXf(zAy.ed) ? uLe.pc().ZAy(String.valueOf(this.ZAy.HFI), false) : this.ZAy.ed.Dr();
            QgL qgL = this.ZAy.OB;
            if (qgL != null && qgL.JEb()) {
                QgL qgL2 = this.ZAy.OB;
                if (qgL2 != null) {
                    qgL2.cMH().performClick();
                    return;
                }
                return;
            }
            if ((!this.ZAy.cMH.get() || Ztl.JXf(this.ZAy.ed)) && iZAy != -1) {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ nj = this.ZAy.hjQ;
                if (((nj == null || nj.TH() < ((long) iZAy) * 1000) && ((cjQ = this.ZAy.zJF) == null || !cjQ.pc(iZAy))) || (th = this.ZAy.SEt) == null) {
                    return;
                }
                th.pc();
            }
        }
    }

    public void lw() {
        cMH cmh = this.ZAy.Vgq;
        if (cmh != null) {
            cmh.HFI();
        }
        QgL qgL = this.ZAy.OB;
        if (qgL != null) {
            qgL.bzE();
        }
        this.ZAy.hjQ.ms();
        if (!ys()) {
            this.ZAy.cMH.get();
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe ule = this.ZAy.ms;
        if (ule != null) {
            ule.NJ();
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ cjQ = this.ZAy.zJF;
        if (cjQ != null) {
            cjQ.qQ(com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ.ZAy);
        }
        QgL qgL2 = this.ZAy.OB;
        if (qgL2 != null) {
            qgL2.QgL();
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ys ysVar = this.ZAy.Dvk;
        if (ysVar != null) {
            ysVar.JXf();
        }
        bzE bze = this.ZAy.th;
        if (bze != null) {
            bze.JXf();
        }
    }

    public void nZD() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        if (zAy == null) {
            return;
        }
        QgL qgL = zAy.OB;
        if (qgL != null) {
            qgL.NJ();
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
        boolean z3 = zAy2.yZ;
        zAy2.gp.ZAy();
        DeviceUtils.qQ();
        this.ZAy.ms.VN();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.ZAy;
        if (zAy3.yZ) {
            zAy3.DZJ.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ed.ed.2
                @Override // java.lang.Runnable
                public void run() {
                    if (ed.this.ZAy.gp.ZAy() > 0) {
                        ed.this.ZAy.gp.ZAy(false);
                    }
                }
            });
        }
    }

    public void par() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        zAy.uH.ZAy(zAy.f18437pc);
        this.ZAy.OB.ed();
        this.ZAy.Dvk.ZAy();
        if (!this.ZAy.ed.EuA()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
            if (zAy2.qQ && TextUtils.isEmpty(hjQ.ZAy(zAy2.bE, this.ed))) {
                QgL();
            }
            this.ZAy.ms.ZAy();
            this.ZAy.uBq.ZAy();
        }
        this.ZAy.zJF.GEA();
        this.ZAy.SEt.ZAy();
        if (Ztl.HFI(this.ZAy.ed)) {
            this.ZAy.OB.pc();
            DZJ.ZAy((View) this.ZAy.ms.cMH(), 4);
        }
        if (VN.pc(this.ZAy.ed) || VN.ed(this.ZAy.ed) || VN.ys(this.ZAy.ed)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.ZAy;
        zAy3.OB.ZAy(DZJ.ed(zAy3.bE, zAy3.qld), DZJ.ed(this.ZAy.bE, r2.bkN));
        this.ZAy.ycf.ZAy();
        if (Ztl.uLe(this.ZAy.ed)) {
            this.ZAy.ms.ZAy(true);
            this.ZAy.ms.ys();
            ZAy(false, false, false, ed.C0150ed.JXf);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = this.ZAy;
            if (zAy4.nEt) {
                zAy4.OB.ZAy(0);
            }
        }
    }

    public ZAy pc() {
        return null;
    }

    public abstract void qQ();

    public final void uH() {
        if (this.ZAy.DZJ.isFinishing()) {
            return;
        }
        this.ZAy.ms.GEA();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        String str = zAy.f18437pc ? "reward_endcard" : "fullscreen_endcard";
        zAy.ms.ZAy(this.GEA, str, zAy.NK);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
        if (zAy2.igG) {
            zAy2.zJF.ZAy(this.GEA, zAy2.yZ);
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.ZAy;
        zAy3.ms.ZAy(str, zAy3.NK);
        this.ZAy.ms.ys();
    }

    public void uLe() {
        if (this.ZAy.Yh != null || ((!Ztl.ed(this.ed) && !Ztl.JXf(this.ed)) || (Ztl.cMH(this.ed) && this.ZAy.ms.pOH() && !this.ZAy.ms.bE()))) {
            YF();
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        if (zAy == null) {
            return;
        }
        bzE bze = zAy.th;
        if (bze != null) {
            bze.ZAy();
        }
        this.ZAy.ZAy();
    }

    public void ycf() {
        this.ZAy.SEt.JXf();
        this.ZAy.SEt.ys(true);
    }

    public abstract boolean ys();

    public void zJF() {
        this.QgL = this.ZAy.Ztl.JXf();
    }

    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.view.JEb jEb) {
        ZAy(jEb, this.ZAy);
    }

    public void ZAy(boolean z3, boolean z7, boolean z10, int i7) {
        this.ZAy.Dvk.ZAy(z3, z7, z10, this, i7);
    }

    public void ZAy(int i7) {
        this.ys.blP();
        ZAy(false, true, false, i7);
        if (this.ZAy.f18437pc) {
            this.JEb.ZAy(10000);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.QgL.HFI hfi) {
        this.GEA = hfi;
        JXf();
        if (!this.ZAy.ed.EuA() && Ztl()) {
            uH();
        }
        if (Ztl()) {
            this.ZAy.Dvk.ed();
        }
        if (VN.pc(this.ZAy.ed) || VN.ys(this.ZAy.ed)) {
            this.cMH.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        zAy.OB.ZAy(zAy.iXK == 100.0f);
        zJF();
        qQ();
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(android.os.Message r13) {
        /*
            Method dump skipped, instruction units count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ed.ed.ZAy(android.os.Message):void");
    }

    private void ZAy(long j, long j9) {
        long j10 = j9 - j;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
        Activity activity = zAy.DZJ;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).ed(j10, j9);
            return;
        }
        com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar = zAy.NK;
        if (edVar instanceof com.bytedance.sdk.openadsdk.activity.qQ) {
            ((com.bytedance.sdk.openadsdk.activity.qQ) edVar).ZAy(j10, j9);
        }
    }

    public static void ZAy(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        final com.bytedance.sdk.openadsdk.core.ys.pc pcVar;
        Context context = frameLayout.getContext();
        if (zAy.Re) {
            com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
            jXf.setId(NJ.cMH);
            frameLayout.addView(jXf, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutZAy = ZAy(context);
            String strZAy = "";
            if (hjQ.ys(zAy.ed)) {
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = zAy.ed.JA();
                if (edVarJA != null) {
                    strZAy = edVarJA.cMH();
                }
            } else {
                List<YF> listSSc = zAy.ed.sSc();
                if (listSSc != null && !listSSc.isEmpty()) {
                    strZAy = listSSc.get(0).ZAy();
                }
            }
            if (TextUtils.isEmpty(strZAy)) {
                pcVar = null;
            } else {
                pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
                int i7 = NJ.Xs;
                pcVar.setId(i7);
                pcVar.setTag(i7, strZAy);
                pcVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
                frameLayoutZAy.addView(pcVar);
            }
            jXf.addView(frameLayoutZAy);
            jXf.addView(new par(context), new FrameLayout.LayoutParams(-1, -1));
            View ysVar = new com.bytedance.sdk.openadsdk.component.reward.view.ys(context);
            ysVar.setId(NJ.QgL);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(ysVar, layoutParams);
            ysVar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ed.ed.3
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                    int height = view.getHeight();
                    if (height <= 0) {
                        return;
                    }
                    View viewFindViewById = zAy.pOH.findViewById(520093757);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                        }
                    }
                    View viewFindViewById2 = zAy.pOH.findViewById(NJ.If);
                    if (viewFindViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                        }
                    }
                    View viewFindViewById3 = zAy.pOH.findViewById(NJ.RaE);
                    if (viewFindViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams4 = viewFindViewById3.getLayoutParams();
                        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = height;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = pcVar;
                    if (pcVar2 != null) {
                        ViewGroup.LayoutParams layoutParams5 = pcVar2.getLayoutParams();
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = height;
                            pcVar.setLayoutParams(layoutParams5);
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
            ysVar2.setId(NJ.TH);
            ysVar2.setOrientation(1);
            ysVar2.setVisibility(8);
            frameLayout.addView(ysVar2, new FrameLayout.LayoutParams(-1, -1));
        }
        if (zAy.XC) {
            View hfi = new com.bytedance.sdk.component.JEb.HFI(context, true);
            hfi.setId(NJ.bzE);
            hfi.setLayerType(2, null);
            hfi.setVisibility(4);
            frameLayout.addView(hfi, new FrameLayout.LayoutParams(-1, -1));
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(NJ.GEA);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (Ztl.ed(zAy.ed)) {
                View jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
                jXf2.setId(NJ.dGj);
                jXf2.setVisibility(4);
                frameLayout.addView(jXf2, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        View hfi2 = new com.bytedance.sdk.component.JEb.HFI(context, true);
        hfi2.setId(NJ.NJ);
        hfi2.setVisibility(8);
        frameLayout.addView(hfi2, new FrameLayout.LayoutParams(-1, -1));
    }

    public static FrameLayout ZAy(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf.setId(NJ.par);
        jXf.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        jXf.setLayoutParams(layoutParams);
        return jXf;
    }
}
