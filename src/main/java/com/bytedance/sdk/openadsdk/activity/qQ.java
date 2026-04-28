package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.activity.ed;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.cMH;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.ed;
import com.bytedance.sdk.openadsdk.utils.GEA;
import com.bytedance.sdk.openadsdk.utils.bzE;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends ZAy {
    private static String hjQ;
    private static String lw;
    private static String nZD;
    private static String ycf;
    private static String zJF;
    int CjQ;
    protected int HFI;
    private String Vgq;
    private int Ztl;
    private boolean lU;
    protected int qQ;
    private String uH;

    public qQ(ed edVar, hjQ hjq, int i7, int i9, boolean z3) {
        super(edVar, hjq, i7, i9, z3);
        this.Ztl = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Dh() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r0 = r0.hjQ
            r0.RMZ()
            com.bytedance.sdk.openadsdk.pc.ys.ed.GEA$ZAy r0 = new com.bytedance.sdk.openadsdk.pc.ys.ed.GEA$ZAy
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            long r1 = r1.QgL()
            r0.ed(r1)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            long r1 = r1.zJF()
            r0.pc(r1)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            long r1 = r1.NJ()
            r0.JXf(r1)
            r1 = 3
            r0.JXf(r1)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            int r1 = r1.ycf()
            r0.pc(r1)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            long r1 = r1.ed()
            r0.ZAy(r1)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy r1 = r1.CjQ()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r2 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r2 = r2.hjQ
            com.bytedance.sdk.openadsdk.pc.qQ r2 = r2.ys()
            com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(r1, r0, r2)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            int r0 = r0.HFI
            com.bytedance.sdk.openadsdk.core.Vgq.JXf(r0)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r0 = r0.hjQ
            java.lang.String r1 = "skip"
            r2 = 0
            r0.ZAy(r1, r2)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            boolean r0 = r0.JXf
            if (r0 == 0) goto L8a
            r0 = 1
            r1 = 4
            r3.ZAy(r0, r1)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            com.bytedance.sdk.openadsdk.core.model.hjQ r0 = r0.ed
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.VN.ZAy(r0)
            if (r0 == 0) goto L8d
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.NJ
            boolean r0 = r0.get()
            if (r0 != 0) goto L8d
        L8a:
            r3.NK()
        L8d:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            com.bytedance.sdk.openadsdk.core.model.hjQ r0 = r0.ed
            com.bytedance.sdk.openadsdk.core.model.pc r0 = r0.AM()
            if (r0 == 0) goto Lab
            com.bytedance.sdk.openadsdk.core.par.pc r0 = r0.ZAy()
            if (r0 == 0) goto Lab
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r3.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            long r1 = r1.QgL()
            r0.HFI(r1)
            r0.ys(r1)
        Lab:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r3.JXf
            com.bytedance.sdk.openadsdk.core.model.hjQ r0 = r0.ed
            r1 = 5
            com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.qQ.Dh():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void Dvk() {
        super.Dvk();
        this.lU = false;
        this.JXf.Vgq.ed(false);
        this.JXf.hjQ.bE();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public String b_() {
        return "rewarded_video";
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.activity.CjQ, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void blP() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.model.hjQ r0 = r8.JEb
            boolean r0 = r0.Cxj()
            if (r0 != 0) goto L9
            return
        L9:
            com.bytedance.sdk.openadsdk.core.settings.HFI r0 = com.bytedance.sdk.openadsdk.core.uLe.pc()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.JXf
            int r1 = r1.HFI
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.ed r0 = r0.zJF(r1)
            int r0 = r0.HFI
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.JXf
            com.bytedance.sdk.openadsdk.core.model.hjQ r1 = r1.ed
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.Ztl.YF(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L40
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r1 = r1.hjQ
            double r4 = r1.Dvk()
            int r1 = r8.CjQ
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L91
        L3e:
            r2 = r3
            goto L91
        L40:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.JXf
            com.bytedance.sdk.openadsdk.core.model.hjQ r1 = r1.ed
            int r1 = r1.QTp()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r4 = r8.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ r4 = r4.zJF
            float r4 = r4.ed()
            float r1 = (float) r1
            float r4 = r4 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r4
            r4 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L5f
            r0 = r3
            goto L60
        L5f:
            r0 = r2
        L60:
            com.bytedance.sdk.openadsdk.core.settings.HFI r1 = com.bytedance.sdk.openadsdk.core.uLe.pc()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r4 = r8.JXf
            int r4 = r4.HFI
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.ZAy(r4)
            if (r1 != 0) goto L8e
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r8.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe r1 = r1.ms
            com.bytedance.sdk.openadsdk.core.ms r1 = r1.QgL()
            boolean r1 = r1.HFI()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r4 = r8.JXf
            com.bytedance.sdk.openadsdk.component.reward.ZAy.CjQ r4 = r4.zJF
            boolean r4 = r4.JXf()
            if (r4 == 0) goto L89
            r1 = r3
        L89:
            if (r0 == 0) goto L91
            if (r1 == 0) goto L91
            goto L3e
        L8e:
            if (r1 != r3) goto L91
            r2 = r0
        L91:
            if (r2 == 0) goto L96
            r8.Zv()
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.qQ.blP():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy
    public void cMH() {
        Bc();
        if (this.JEb.ys()) {
            this.JXf.Vgq.QgL();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void c_() {
        this.JXf.RMZ.ZAy(((ZAy) this).ed);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public boolean d_() {
        return this.JXf.yZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void e_() {
        XC();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ed(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void f_() {
        pc(2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void uLe() {
        Zv();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy
    public void ys() {
        final View viewCMH = this.JXf.OB.cMH();
        if (viewCMH != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.qQ.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (qQ.this.JXf.ms.Vgq() && qQ.this.JXf.cMH.get()) {
                        boolean zTH = qQ.this.JXf.uBq.TH();
                        qQ.this.JXf.ms.HFI(zTH);
                        qQ.this.JXf.OB.HFI(8);
                        qQ.this.JXf.Bc.sendEmptyMessageDelayed(600, 5000L);
                        if (!hjQ.JXf(qQ.this.JXf.ed)) {
                            return;
                        }
                        if (hjQ.JXf(qQ.this.JXf.ed) && zTH) {
                            return;
                        }
                    }
                    qQ.this.JXf.ms.uH();
                    qQ.this.JXf.uBq.par();
                    qQ.this.JXf.Ztl.HFI();
                    if (Ztl.pc(qQ.this.JXf.ed)) {
                        qQ.this.ZAy(true, true, (Runnable) null);
                    } else {
                        qQ.this.NK();
                    }
                }
            };
            viewCMH.setOnClickListener(onClickListener);
            viewCMH.setTag(viewCMH.getId(), onClickListener);
        }
        this.JXf.SEt.ZAy(new com.bytedance.sdk.openadsdk.component.reward.top.ed() { // from class: com.bytedance.sdk.openadsdk.activity.qQ.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void JXf(View view) {
                View view2 = viewCMH;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view) {
                qQ qQVar = qQ.this;
                qQVar.ZAy(Ztl.JXf(qQVar.JXf.ed), false, (Runnable) null);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ed(View view) {
                qQ.this.c_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void pc(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view, String str) {
                qQ.this.ZAy(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy
    public void ed() {
        this.JXf.SEt.ZAy(null, TTAdDislikeToast.getSkipText());
        this.JXf.SEt.ys(true);
    }

    public void ed(long j, long j9) {
        if (j9 <= 0) {
            return;
        }
        if (this.Ztl == -1) {
            this.Ztl = Math.min(100, this.JEb.Ka());
        }
        if (((j / 1000.0f) / j9) * 100.0f >= this.Ztl) {
            Zv();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(Activity activity, ed.ys ysVar) {
        ed edVar;
        super.ZAy(activity, ysVar);
        if (activity.isFinishing()) {
            return;
        }
        Intent intent = activity.getIntent();
        this.uH = intent.getStringExtra("media_extra");
        this.Vgq = intent.getStringExtra(TTVideoEngineInterface.PLAY_API_KEY_USERID);
        try {
            if (ycf == null) {
                ycf = com.bytedance.sdk.component.utils.hjQ.ZAy(this.JXf.bE, "tt_reward_msg");
                nZD = com.bytedance.sdk.component.utils.hjQ.ZAy(this.JXf.bE, "tt_msgPlayable");
                hjQ = com.bytedance.sdk.component.utils.hjQ.ZAy(this.JXf.bE, "tt_negtiveBtnBtnText");
                zJF = com.bytedance.sdk.component.utils.hjQ.ZAy(this.JXf.bE, "tt_postiveBtnText");
                lw = com.bytedance.sdk.component.utils.hjQ.ZAy(this.JXf.bE, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            VN.JXf("TTAD.RewardAdScene", th.getMessage());
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        if (zAy == null || (edVar = this.cMH) == null) {
            return;
        }
        zAy.TGa = edVar.ZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.CjQ
    public void ZAy(String str) {
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = ((ZAy) this).ed;
        if (edVar != null && edVar.pc() != null) {
            ((ZAy) this).ed.pc().ZAy(this.JXf.yZ);
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        zAy.yZ = !zAy.yZ;
        cMH cmh = zAy.Vgq;
        if (cmh != null && cmh.ZAy() != null) {
            this.JXf.Vgq.ZAy().setSoundMute(this.JXf.yZ);
        }
        StringBuilder sb2 = new StringBuilder("will set is Mute ");
        sb2.append(this.JXf.yZ);
        sb2.append(" mLastVolume=");
        sb2.append(this.JXf.gp.ZAy());
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.JXf;
        zAy2.hjQ.ZAy(zAy2.yZ, str);
        if (!Ztl.YF(this.JXf.ed) || this.JXf.cMH.get()) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = this.JXf;
            zAy3.ms.ys(zAy3.yZ);
            hjQ hjq = this.JXf.ed;
            if (hjq == null || (pcVarAM = hjq.AM()) == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = this.JXf;
            if (zAy4.yZ) {
                pcVarZAy.CjQ(zAy4.hjQ.QgL());
            } else {
                pcVarZAy.JEb(zAy4.hjQ.QgL());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(int i7) {
        if (i7 == 10000) {
            Zv();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public boolean ZAy(long j, boolean z3) {
        com.bytedance.sdk.openadsdk.pc.qQ qQVar;
        this.JXf.Vgq.ed(false);
        this.lU = false;
        if (this.JEb.ys()) {
            cMH cmh = this.JXf.Vgq;
            if (cmh != null && cmh.ZAy() != null) {
                qQVar = this.JXf.Vgq.ZAy().getAdShowTime();
            } else {
                qQVar = new com.bytedance.sdk.openadsdk.pc.qQ();
            }
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
            zAy.hjQ.ZAy(zAy.Vgq.ed(), qQVar);
            HashMap map = new HashMap();
            cMH cmh2 = this.JXf.Vgq;
            if (cmh2 != null) {
                map.put("dynamic_show_type", Integer.valueOf(cmh2.cMH()));
                JSONObject jSONObjectZAy = this.JXf.Vgq.ZAy((JSONObject) null);
                if (jSONObjectZAy != null) {
                    Iterator<String> itKeys = jSONObjectZAy.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            map.put(next, jSONObjectZAy.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            this.JXf.hjQ.ZAy(new JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.qQ.3
                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
                public void ZAy(long j9, int i7) {
                    if (qQ.this.lU) {
                        return;
                    }
                    qQ.this.lU = true;
                    ((ZAy) qQ.this).ZAy.removeMessages(300);
                    qQ.this.YF();
                    qQ.this.JXf.hjQ.ZAy(j9, j9);
                    qQ.this.JXf.Vgq.ed(true);
                    qQ.this.HFI = (int) (System.currentTimeMillis() / 1000);
                    qQ qQVar2 = qQ.this;
                    if (!qQVar2.JXf.ju) {
                        qQVar2.Zv();
                    }
                    if (qQ.this.JXf.ed.iXK() == 36) {
                        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = qQ.this.JXf;
                        if (zAy2.JXf) {
                            zAy2.ycf.JXf().JXf(qQ.this.JXf.ed);
                            GEA.ed();
                        }
                    }
                    if (qQ.this.JXf.ed.iXK() == 21 && !qQ.this.JXf.ed.bzE()) {
                        qQ.this.JXf.ed.pc(true);
                        qQ.this.JXf.OB.uLe();
                    }
                    qQ qQVar3 = qQ.this;
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = qQVar3.JXf;
                    if (zAy3.ju) {
                        qQVar3.cMH.ZAy(qQVar3, qQVar3.ed(5));
                        return;
                    }
                    if (qQVar3.ys && zAy3.Vgq.par()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = qQ.this.JXf;
                    if (!zAy4.JXf) {
                        if (zAy4.ed.XC()) {
                            if (qQ.this.JXf.Vgq.cMH() == 1) {
                                qQ.this.JXf.SEt.JXf();
                                return;
                            }
                            return;
                        } else {
                            if (!hjQ.ys(qQ.this.JXf.ed)) {
                                qQ.this.JXf.hjQ.ZAy("skip", true);
                            }
                            qQ.this.NK();
                            return;
                        }
                    }
                    if (zAy4.ed.XC()) {
                        if (qQ.this.JXf.Vgq.cMH() == 1) {
                            qQ.this.JXf.SEt.JXf();
                        }
                    } else {
                        qQ.this.ZAy(false, 5);
                        if (hjQ.ys(qQ.this.JXf.ed)) {
                            return;
                        }
                        qQ.this.JXf.hjQ.ZAy("skip", true);
                    }
                }

                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
                public void ed(long j9, int i7) {
                    ((ZAy) qQ.this).ZAy.removeMessages(300);
                    com.bytedance.sdk.openadsdk.core.model.VN vn = qQ.this.JXf.OB.GEA;
                    if (vn != null) {
                        vn.cMH();
                    }
                    if (qQ.this.JXf.hjQ.HFI()) {
                        qQ.this.CjQ();
                        return;
                    }
                    qQ qQVar2 = qQ.this;
                    if (!qQVar2.JXf.ju) {
                        qQVar2.Zv();
                    }
                    qQ.this.JXf.hjQ.blP();
                    qQ.this.JXf.Vgq.ZAy(true);
                    qQ qQVar3 = qQ.this;
                    qQVar3.cMH.ZAy(qQVar3, qQVar3.ed(3));
                }

                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
                public void ZAy() {
                    ((ZAy) qQ.this).ZAy.removeMessages(300);
                    qQ.this.YF();
                    qQ qQVar2 = qQ.this;
                    if (!qQVar2.JXf.ju) {
                        qQVar2.Zv();
                    }
                    qQ qQVar3 = qQ.this;
                    qQVar3.cMH.ZAy(qQVar3, qQVar3.ed(6));
                }

                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
                public void ZAy(long j9, long j10) {
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = qQ.this.JXf;
                    if (!zAy2.RW && zAy2.hjQ.HFI()) {
                        qQ.this.JXf.hjQ.ed(true);
                    }
                    if (qQ.this.JXf.cMH.get()) {
                        return;
                    }
                    ((ZAy) qQ.this).ZAy.removeMessages(300);
                    if (j9 != qQ.this.JXf.hjQ.TH()) {
                        qQ.this.YF();
                    }
                    if (qQ.this.JXf.hjQ.HFI()) {
                        qQ.this.JXf.hjQ.ZAy(j9, j10);
                        int iTkq = qQ.this.JEb.Tkq();
                        boolean z7 = qQ.this.JXf.Vgq.JEb() && iTkq != -1 && iTkq >= 0;
                        qQ qQVar2 = qQ.this;
                        long j11 = j9 / 1000;
                        qQVar2.CjQ = (int) (qQVar2.JXf.hjQ.Dvk() - j11);
                        int i7 = (int) j11;
                        if ((qQ.this.JXf.VN.get() || qQ.this.JXf.par.get()) && qQ.this.JXf.hjQ.HFI()) {
                            qQ.this.JXf.hjQ.nZD();
                        }
                        qQ qQVar3 = qQ.this;
                        int i9 = qQVar3.CjQ;
                        if (i9 >= 0) {
                            qQVar3.JXf.SEt.ZAy(String.valueOf(i9), null);
                        }
                        qQ.this.JXf.OB.ys(i7);
                        qQ.this.ZAy(j9, j10);
                        cMH cmh3 = qQ.this.JXf.Vgq;
                        if (cmh3 != null && cmh3.ZAy() != null) {
                            qQ.this.JXf.Vgq.ZAy().setTime(String.valueOf(qQ.this.CjQ), i7, 0, false);
                            qQ.this.JXf.Vgq.ZAy().ZAy(j9, j10);
                        }
                        qQ.this.ZAy((j9 * 1.0f) / j10);
                        qQ qQVar4 = qQ.this;
                        if (qQVar4.CjQ > 0) {
                            if (z7 && i7 >= iTkq && qQVar4.JXf.ed.iXK() != 5) {
                                qQ.this.JXf.ZAy(true);
                                qQ qQVar5 = qQ.this;
                                qQVar5.JXf.SEt.ZAy(String.valueOf(qQVar5.CjQ), TTAdDislikeToast.getSkipText());
                                qQ.this.JXf.SEt.ys(true);
                                return;
                            }
                            qQ qQVar6 = qQ.this;
                            qQVar6.JXf.SEt.ZAy(String.valueOf(qQVar6.CjQ), null);
                        }
                    }
                }
            });
            boolean zZAy = this.JXf.hjQ.ZAy(j, z3, map, ((ZAy) this).ed);
            if (zZAy && !z3) {
                this.qQ = (int) (System.currentTimeMillis() / 1000);
            }
            return zZAy;
        }
        com.bytedance.sdk.openadsdk.pc.qQ qQVar2 = new com.bytedance.sdk.openadsdk.pc.qQ();
        qQVar2.ZAy(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.JXf;
        zAy2.hjQ.ZAy(zAy2.OB.HFI(), qQVar2);
        JXf.ZAy zAy3 = new JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.qQ.4
            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy(long j9, int i7) {
                bzE bze;
                if (qQ.this.lU) {
                    return;
                }
                qQ.this.lU = true;
                ((ZAy) qQ.this).ZAy.removeMessages(300);
                qQ.this.YF();
                qQ qQVar3 = qQ.this;
                if (!qQVar3.JXf.ju) {
                    qQVar3.Zv();
                }
                qQ.this.JXf.hjQ.ZAy(j9, j9);
                qQ.this.JXf.blP.set(true);
                if (qQ.this.JXf.ed.kKJ()) {
                    qQ.this.JXf.ed.bE(1);
                    qQ.this.JXf.OB.uLe();
                }
                if (qQ.this.JXf.ed.iXK() == 21 && !qQ.this.JXf.ed.bzE()) {
                    qQ.this.JXf.ed.pc(true);
                    qQ.this.JXf.OB.uLe();
                }
                qQ.this.HFI = (int) (System.currentTimeMillis() / 1000);
                qQ qQVar4 = qQ.this;
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = qQVar4.JXf;
                if (zAy4.ju) {
                    ed.ys ysVarEd = qQVar4.ed(5);
                    ysVarEd.ys = true;
                    qQ qQVar5 = qQ.this;
                    qQVar5.cMH.ZAy(qQVar5, ysVarEd);
                    return;
                }
                if (qQVar4.ys && zAy4.Vgq.par()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.VN.pc(qQ.this.JXf.ed) || com.bytedance.sdk.openadsdk.core.model.VN.ed(qQ.this.JXf.ed) || com.bytedance.sdk.openadsdk.core.model.VN.ys(qQ.this.JXf.ed)) {
                    qQ.this.ZAy(false, 5);
                    if (!com.bytedance.sdk.openadsdk.core.model.VN.ed(qQ.this.JXf.ed) || (bze = qQ.this.JXf.th) == null) {
                        return;
                    }
                    bze.ZAy(0L);
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.VN.ZAy(qQ.this.JXf.ed) && !qQ.this.JXf.NJ.get()) {
                    qQ.this.JXf.ZAy(true);
                    qQ.this.JXf.SEt.ys(true);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy5 = qQ.this.JXf;
                if (!zAy5.JXf) {
                    if (zAy5.ed.XC()) {
                        qQ.this.JXf.SEt.JXf();
                        return;
                    }
                    if (!hjQ.ys(qQ.this.JXf.ed)) {
                        qQ.this.JXf.hjQ.ZAy("skip", true);
                    }
                    qQ.this.NK();
                    return;
                }
                if (zAy5.ed.XC()) {
                    qQ.this.JXf.SEt.JXf();
                    return;
                }
                qQ.this.ZAy(false, 5);
                if (hjQ.ys(qQ.this.JXf.ed)) {
                    return;
                }
                qQ.this.JXf.hjQ.ZAy("skip", true);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ed(long j9, int i7) {
                ((ZAy) qQ.this).ZAy.removeMessages(300);
                com.bytedance.sdk.openadsdk.core.model.VN vn = qQ.this.JXf.OB.GEA;
                if (vn != null) {
                    vn.cMH();
                }
                if (qQ.this.JXf.hjQ.HFI()) {
                    qQ.this.CjQ();
                    return;
                }
                qQ.this.JXf.hjQ.blP();
                qQ qQVar3 = qQ.this;
                if (!qQVar3.JXf.ju) {
                    qQVar3.Zv();
                }
                qQ qQVar4 = qQ.this;
                qQVar4.cMH.ZAy(qQVar4, qQVar4.ed(3));
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy() {
                ((ZAy) qQ.this).ZAy.removeMessages(300);
                qQ.this.YF();
                qQ qQVar3 = qQ.this;
                if (!qQVar3.JXf.ju) {
                    qQVar3.Zv();
                }
                qQ qQVar4 = qQ.this;
                qQVar4.cMH.ZAy(qQVar4, qQVar4.ed(6));
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy(long j9, long j10) {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy4 = qQ.this.JXf;
                if (!zAy4.RW && zAy4.hjQ.HFI()) {
                    qQ.this.JXf.hjQ.ed(true);
                }
                if (qQ.this.JXf.cMH.get()) {
                    return;
                }
                ((ZAy) qQ.this).ZAy.removeMessages(300);
                if (j9 != qQ.this.JXf.hjQ.TH()) {
                    qQ.this.YF();
                }
                qQ.this.JXf.hjQ.ZAy(j9, j10);
                qQ qQVar3 = qQ.this;
                long j11 = j9 / 1000;
                double d9 = j11;
                qQVar3.CjQ = (int) (qQVar3.JXf.hjQ.Dvk() - d9);
                qQ qQVar4 = qQ.this;
                int i7 = qQVar4.CjQ;
                if (i7 >= 0) {
                    qQVar4.JXf.SEt.ZAy(String.valueOf(i7), null);
                }
                qQ qQVar5 = qQ.this;
                qQVar5.CjQ = (int) (qQVar5.JXf.hjQ.Dvk() - d9);
                int i9 = (int) j11;
                int iTkq = qQ.this.JEb.Tkq();
                boolean z7 = iTkq >= 0;
                if ((qQ.this.JXf.VN.get() || qQ.this.JXf.par.get()) && qQ.this.JXf.hjQ.HFI()) {
                    qQ.this.JXf.hjQ.nZD();
                }
                qQ.this.JXf.OB.ys(i9);
                qQ.this.ZAy(j9, j10);
                qQ.this.ZAy((j9 * 1.0f) / j10);
                qQ qQVar6 = qQ.this;
                if (qQVar6.CjQ > 0) {
                    qQVar6.JXf.SEt.pc(true);
                    if (z7 && i9 >= iTkq) {
                        qQ.this.JXf.ZAy(true);
                        qQ qQVar7 = qQ.this;
                        qQVar7.JXf.SEt.ZAy(String.valueOf(qQVar7.CjQ), TTAdDislikeToast.getSkipText());
                        qQ.this.JXf.SEt.ys(true);
                        return;
                    }
                    qQ qQVar8 = qQ.this;
                    qQVar8.JXf.SEt.ZAy(String.valueOf(qQVar8.CjQ), null);
                }
            }
        };
        this.JXf.hjQ.ZAy(zAy3);
        com.bytedance.sdk.openadsdk.core.model.VN vn = this.JXf.OB.GEA;
        if (vn != null) {
            vn.ZAy(zAy3);
        }
        boolean zZAy2 = this.JXf.hjQ.ZAy(j, z3, null, ((ZAy) this).ed);
        if (zZAy2 && !z3) {
            this.qQ = (int) (System.currentTimeMillis() / 1000);
        }
        return zZAy2;
    }

    public void ZAy(long j, long j9) {
        if (this.JXf.ju) {
            return;
        }
        hjQ hjq = this.JEb;
        if (hjq != null && hjq.Ka() >= 0 && this.JEb.Yb() >= 0) {
            ed(j, this.JEb.Yb());
            return;
        }
        if (j9 <= 0) {
            return;
        }
        long j10 = (((long) this.JXf.uk) * 1000) + j;
        if (this.Ztl == -1) {
            this.Ztl = uLe.pc().zJF(String.valueOf(this.JXf.HFI)).HFI;
        }
        if (j9 >= 30000 && j10 >= 27000) {
            Zv();
        } else if ((j10 * 100) / j9 >= this.Ztl) {
            Zv();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(final boolean z3, boolean z7, final Runnable runnable) {
        if (!z7 && this.cMH.JEb().getBoolean("user_has_give_up_reward", false) && (Ztl.CjQ(this.JXf.ed) || runnable != null)) {
            if (runnable == null) {
                Dh();
            }
            return false;
        }
        if (!uLe.pc().qQ(String.valueOf(this.JXf.HFI))) {
            if (runnable == null) {
                if (z3) {
                    NK();
                    return false;
                }
                Dh();
            }
            return false;
        }
        if (this.cMH.JEb().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (Ztl.CjQ(this.JXf.ed)) {
                    Dh();
                    return false;
                }
                if (z3) {
                    NK();
                    return false;
                }
                Dh();
            }
            return false;
        }
        this.JXf.VN.set(true);
        this.JXf.hjQ.nZD();
        if (z3) {
            this.JXf.zJF.bzE();
        }
        final com.bytedance.sdk.openadsdk.core.widget.ed edVar = new com.bytedance.sdk.openadsdk.core.widget.ed(DZJ());
        ((ZAy) this).ed.TH = edVar;
        if (z3) {
            edVar.ZAy(nZD).ed(lw).JXf(hjQ);
        } else {
            edVar.ZAy(ycf).ed(zJF).JXf(hjQ);
        }
        ((ZAy) this).ed.TH.ZAy(new ed.InterfaceC0140ed() { // from class: com.bytedance.sdk.openadsdk.activity.qQ.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.ed.InterfaceC0140ed
            public void ZAy() {
                qQ.this.JXf.hjQ.VN();
                if (z3) {
                    qQ.this.JXf.zJF.ys(1000);
                }
                edVar.dismiss();
                qQ.this.JXf.VN.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ed.InterfaceC0140ed
            public void ed() {
                edVar.dismiss();
                qQ.this.cMH.JEb().putBoolean("user_has_give_up_reward", true);
                qQ.this.JXf.VN.set(false);
                qQ.this.JXf.zJF.HFI(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                if (!z3) {
                    qQ.this.Dh();
                    return;
                }
                if (Ztl.CjQ(qQ.this.JXf.ed)) {
                    if (qQ.this.JXf.zJF.ZAy()) {
                        qQ.this.JXf.zJF.ZAy(5);
                        return;
                    } else {
                        qQ.this.Dh();
                        return;
                    }
                }
                qQ.this.JXf.Ztl.HFI();
                if (qQ.this.JXf.zJF.ZAy()) {
                    qQ.this.JXf.zJF.ZAy(4);
                }
                qQ.this.NK();
            }
        }).show();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && this.JXf.Yh != null && this.cMH.VN() == null && ZAy(Ztl.JXf(this.JXf.ed), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.qQ.6
            @Override // java.lang.Runnable
            public void run() {
                qQ.super.ZAy(str, jSONObject);
            }
        })) {
            return;
        }
        super.ZAy(str, jSONObject);
    }
}
