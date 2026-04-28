package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import Z1.a;
import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NJ {
    private final hjQ CjQ;
    com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf HFI;
    private FrameLayout JEb;
    boolean JXf;
    private long QgL;
    private boolean TH;
    private long YF;
    private ZAy.InterfaceC0117ZAy Ztl;
    private String blP;
    private boolean bzE;
    private final String cMH;
    private boolean hjQ;
    private com.bytedance.sdk.openadsdk.pc.qQ lU;
    private final ZAy lw;
    private boolean nZD;
    private long par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final boolean f18431pc;
    private final Activity qQ;
    private long uLe;
    protected boolean ZAy = false;
    boolean ed = false;
    protected boolean ys = false;
    private long GEA = -1;
    private int NJ = -1;
    private boolean ycf = false;
    private int zJF = 0;
    private float Vgq = 1.0f;
    private boolean uH = false;
    private HashSet<String> VN = new HashSet<>();

    public NJ(ZAy zAy) {
        this.lw = zAy;
        this.qQ = zAy.DZJ;
        this.CjQ = zAy.ed;
        this.f18431pc = zAy.f18437pc;
        this.cMH = zAy.ys;
    }

    private void Zv() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf == null || jXf.par() == null) {
            return;
        }
        this.par = this.HFI.HFI();
        if (this.HFI.par().JXf() || !this.HFI.par().ed()) {
            this.HFI.ed();
            this.HFI.pc();
            this.ZAy = true;
        }
    }

    public void Bc() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf == null || jXf.par() == null) {
            return;
        }
        this.par = this.HFI.HFI();
        blP();
        ZAy(true);
        this.TH = true;
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy CjQ() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            return jXf instanceof com.bytedance.sdk.openadsdk.component.reward.JXf ? ((com.bytedance.sdk.openadsdk.component.reward.JXf) jXf).uLe() : jXf.QgL();
        }
        return null;
    }

    public void DZJ() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) {
            ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) jXf).DZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double Dvk() {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.core.model.hjQ r0 = r5.CjQ
            com.bytedance.sdk.openadsdk.core.model.nZD r0 = r0.blP()
            com.bytedance.sdk.openadsdk.core.model.hjQ r1 = r5.CjQ
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.VN.pc(r1)
            if (r1 == 0) goto L16
            if (r0 == 0) goto L16
            long r0 = r0.ed()
        L14:
            double r0 = (double) r0
            goto L3b
        L16:
            com.bytedance.sdk.openadsdk.core.model.hjQ r1 = r5.CjQ
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.VN.ys(r1)
            if (r1 == 0) goto L25
            if (r0 == 0) goto L25
            long r0 = r0.pc()
            goto L14
        L25:
            com.bytedance.sdk.openadsdk.core.model.hjQ r0 = r5.CjQ
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed r0 = r0.JA()
            if (r0 == 0) goto L39
            double r1 = r0.HFI()
            int r0 = r0.lw()
            double r3 = (double) r0
            double r0 = r1 * r3
            goto L3b
        L39:
            r0 = 0
        L3b:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r2 = r5.lw
            com.bytedance.sdk.openadsdk.component.reward.par r2 = r2.TGa
            if (r2 == 0) goto L45
            long r3 = (long) r0
            r2.ZAy(r3)
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ.Dvk():double");
    }

    public void GEA() {
        try {
            if (HFI()) {
                this.HFI.ed();
            }
        } catch (Throwable th) {
            VN.JXf(a.n(new StringBuilder("RewardFullVideoPlayerManager onPause throw Exception :"), th), new Object[0]);
        }
    }

    public boolean HFI() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        return (jXf == null || jXf.par() == null || !this.HFI.par().HFI()) ? false : true;
    }

    public boolean JEb() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        return (jXf == null || jXf.par() == null || !this.HFI.par().qQ()) ? false : true;
    }

    public long NJ() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            return jXf.qQ();
        }
        return 0L;
    }

    public void NK() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) {
            ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) jXf).NK();
        }
    }

    public void OB() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) {
            ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) jXf).Dvk();
        }
    }

    public long QgL() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        return jXf != null ? jXf.HFI() : this.par;
    }

    public void RMZ() {
        int i7 = this.zJF;
        if (i7 == 1 || i7 == 2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("switch", 0);
                ZAy(jSONObject);
            } catch (Throwable th) {
                VN.ZAy("TTAD.RFVideoPlayerMag", "onStopPlaySpeed: ", th);
            }
        }
    }

    public boolean SEt() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf == null || jXf.par() == null) {
            return false;
        }
        return this.HFI.par().ZAy();
    }

    public long TH() {
        return this.QgL;
    }

    public void VN() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.JXf();
        }
    }

    public long Vgq() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            return jXf.JEb();
        }
        return 0L;
    }

    public boolean XC() {
        return this.TH;
    }

    public void YF() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf == null) {
            return;
        }
        jXf.pc();
        this.HFI = null;
    }

    public boolean Ztl() {
        return this.HFI != null;
    }

    public void bE() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ZAy();
        }
    }

    public void blP() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ys();
        }
    }

    public long bzE() {
        return this.par;
    }

    public boolean cMH() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        return jXf != null && jXf.bzE();
    }

    public boolean gp() {
        return this.JXf;
    }

    public int hjQ() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            return jXf.cMH();
        }
        return 0;
    }

    public boolean lU() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        return jXf != null && jXf.par() == null;
    }

    public long lw() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            return jXf.JEb();
        }
        return 0L;
    }

    public void ms() {
        this.ycf = false;
        YF();
    }

    public void nZD() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ed();
        }
    }

    public View pOH() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) {
            return (View) ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) jXf).pOH();
        }
        return null;
    }

    public boolean par() {
        return this.ZAy;
    }

    public boolean pc() {
        int i7;
        return this.uH ? this.ycf && this.zJF == 1 : this.ycf && ((i7 = this.zJF) == 2 || i7 == 1);
    }

    public boolean qQ() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        return jXf != null && jXf.TH();
    }

    public void uBq() {
        try {
            if (HFI()) {
                this.ys = true;
                nZD();
            }
        } catch (Exception e2) {
            VN.JXf("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e2.getMessage());
        }
    }

    public boolean uH() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            if (jXf.par() != null) {
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAyPar = this.HFI.par();
                if (zAyPar.qQ() || zAyPar.CjQ()) {
                    com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf2 = this.HFI;
                    if (jXf2 instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) jXf2).OB();
                    }
                    return true;
                }
            } else if (par()) {
                ZAy(false);
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf3 = this.HFI;
                if (jXf3 instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) jXf3).OB();
                }
                return true;
            }
        }
        return false;
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy uLe() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            return jXf.par();
        }
        return null;
    }

    public int ycf() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            return jXf.CjQ();
        }
        return 0;
    }

    public com.bytedance.sdk.openadsdk.pc.qQ ys() {
        return this.lU;
    }

    public long zJF() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf == null) {
            return 0L;
        }
        return this.HFI.qQ() + jXf.JEb();
    }

    public boolean JXf() {
        return this.ycf;
    }

    public long ZAy() {
        return this.GEA;
    }

    public long ed() {
        return this.uLe;
    }

    private void ed(long j, long j9) {
        int iAbs = (int) Math.abs(((long) this.NJ) - j);
        int i7 = this.NJ;
        if (i7 < 0 || iAbs > 500 || i7 > j9 || iAbs >= 500 || this.VN.contains(this.blP)) {
            return;
        }
        if (this.NJ > j) {
            com.bytedance.sdk.openadsdk.core.bzE.JXf().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ.1
                @Override // java.lang.Runnable
                public void run() {
                    NJ.this.uBq();
                    NJ.this.lw.Vgq.ZAy(NJ.this.NJ, NJ.this.blP);
                }
            }, iAbs);
        } else {
            uBq();
            this.lw.Vgq.ZAy(this.NJ, this.blP);
        }
        this.VN.add(this.blP);
    }

    public void JXf(boolean z3) {
        this.JXf = z3;
    }

    public void ZAy(long j) {
        this.GEA = j;
    }

    public void ZAy(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.pc.qQ qQVar) {
        if (this.nZD) {
            return;
        }
        this.nZD = true;
        this.JEb = frameLayout;
        if (this.CjQ.lB() != null) {
            this.zJF = this.CjQ.lB().ed();
            this.Vgq = this.CjQ.lB().ZAy();
        }
        this.lU = qQVar;
        if (hjQ.ys(this.CjQ)) {
            this.uH = true;
            this.HFI = new com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy(this.qQ, this.JEb, this.CjQ, qQVar);
            pc(this.hjQ);
            ZAy.InterfaceC0117ZAy interfaceC0117ZAy = this.Ztl;
            if (interfaceC0117ZAy != null) {
                ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) this.HFI).ZAy(interfaceC0117ZAy);
                return;
            }
            return;
        }
        this.uH = false;
        com.bytedance.sdk.openadsdk.component.reward.JXf jXf = new com.bytedance.sdk.openadsdk.component.reward.JXf(this.CjQ, qQVar);
        this.HFI = jXf;
        ZAy.InterfaceC0117ZAy interfaceC0117ZAy2 = this.Ztl;
        if (interfaceC0117ZAy2 != null) {
            jXf.ZAy(interfaceC0117ZAy2);
        }
    }

    public void pc(boolean z3) {
        this.hjQ = z3;
        if (this.HFI instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) {
            if (z3) {
                ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) this.HFI).ed(this.CjQ.JA().lw());
            } else {
                this.CjQ.JA().cMH(1);
                ((com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy) this.HFI).ed(1);
            }
        }
    }

    public void ed(long j) {
        this.par = j;
    }

    public void ed(boolean z3) {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ed();
            this.bzE = z3;
        }
    }

    public void ed(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        if (!uH() || edVar == null) {
            return;
        }
        edVar.ZAy(bzE(), true);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.pc.qQ qQVar) {
        this.lU = qQVar;
    }

    public void ZAy(long j, long j9) {
        this.QgL = j;
        ed(j, j9);
    }

    public void ZAy(int i7, String str) {
        this.NJ = i7;
        this.blP = str;
    }

    public void ZAy(boolean z3) {
        this.ZAy = z3;
    }

    public void ZAy(int i7, int i9) {
        if (this.HFI != null) {
            GEA.ZAy zAy = new GEA.ZAy();
            zAy.JXf(NJ());
            zAy.pc(zJF());
            zAy.ed(QgL());
            zAy.ZAy(i7);
            zAy.ed(i9);
            com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.pc(this.HFI.QgL(), zAy);
        }
    }

    public void ZAy(JXf.ZAy zAy) {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ZAy(zAy);
        }
    }

    public void ZAy(boolean z3, String str) {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.ZAy(z3, str);
        }
    }

    public void ZAy(String str, boolean z3) {
        if (this.HFI != null) {
            long jQgL = QgL();
            if (this.CjQ.XC()) {
                jQgL = this.lw.JXf();
            }
            long j = jQgL;
            JSONObject jSONObjectZAy = pOH.ZAy(this.CjQ, this.HFI.qQ(), this.HFI.par());
            try {
                jSONObjectZAy.put("auto_click", z3);
                if (!z3) {
                    ZAy zAy = this.lw;
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(jSONObjectZAy, zAy.f18437pc ? zAy.ed.Tkq() : zAy.ed.Dr(), (int) j);
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.CjQ, this.cMH, str, j, hjQ(), jSONObjectZAy, this.lU);
            zJF();
            hjQ();
        }
        DZJ();
    }

    public boolean ZAy(long j, boolean z3, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        boolean zZAy;
        boolean z7 = false;
        if (!Ztl()) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.VN.pc(this.lw.ed) || com.bytedance.sdk.openadsdk.core.model.VN.ys(this.lw.ed)) {
            return true;
        }
        if (!z3 || !lU()) {
            ZAy(edVar);
        }
        try {
            zZAy = ZAy(j, this.lw.yZ);
            try {
                this.TH = false;
            } catch (Exception e2) {
                e = e2;
                z7 = zZAy;
                Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
                zZAy = z7;
            }
        } catch (Exception e10) {
            e = e10;
        }
        if (zZAy && !z3) {
            this.lw.Ztl.ZAy(map);
        }
        return zZAy;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        if (this.lw.cMH.get()) {
            return;
        }
        ZAy zAy = this.lw;
        if (!zAy.RW || Ztl.JXf(zAy.ed)) {
            return;
        }
        if ((!hjQ.ys(this.lw.ed) && com.bytedance.sdk.openadsdk.core.uLe.pc().QgL(String.valueOf(this.lw.HFI)) == 1 && this.lw.Vgq.pc()) || com.bytedance.sdk.openadsdk.core.model.VN.pc(this.lw.ed) || com.bytedance.sdk.openadsdk.core.model.VN.ys(this.lw.ed) || this.ys || !edVar.HFI()) {
            return;
        }
        this.lw.Bc.removeMessages(300);
        Message messageObtain = Message.obtain();
        messageObtain.what = 300;
        this.lw.Bc.sendMessageDelayed(messageObtain, 5000L);
    }

    public boolean ZAy(JSONObject jSONObject) {
        int i7;
        if (this.HFI != null && jSONObject != null && ((i7 = this.zJF) == 1 || i7 == 2)) {
            int iOptInt = jSONObject.optInt("switch", 0);
            float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
            this.Vgq = fOptDouble;
            if (fOptDouble <= 0.0f && this.lw.ed.lB() != null) {
                this.Vgq = this.lw.ed.lB().ZAy();
            }
            if (iOptInt == 0) {
                this.Vgq = 1.0f;
                if (this.ycf) {
                    long jCurrentTimeMillis = (System.currentTimeMillis() - this.YF) + this.uLe;
                    this.uLe = jCurrentTimeMillis;
                    com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.HFI;
                    if (jXf != null) {
                        jXf.ZAy(jCurrentTimeMillis);
                    }
                    com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar = this.lw.NK;
                    if (edVar != null) {
                        edVar.pc(false);
                    }
                }
            } else if (iOptInt == 1 && !this.ycf) {
                this.YF = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar2 = this.lw.NK;
                if (edVar2 != null) {
                    edVar2.pc(true);
                }
            }
            this.ycf = iOptInt == 1;
            if (this.zJF == 1) {
                return true;
            }
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf2 = this.HFI;
            if (jXf2 == null) {
                return false;
            }
            return jXf2.ZAy(this.Vgq);
        }
        this.ycf = false;
        return false;
    }

    private boolean ZAy(long j, boolean z3) {
        if (this.HFI == null || this.CjQ.JA() == null) {
            return false;
        }
        String strZAy = CacheDirFactory.getICacheDir(this.CjQ.DI()).ZAy();
        File file = new File(strZAy, this.CjQ.JA().bzE());
        if (file.exists() && file.length() > 0) {
            this.ed = true;
        }
        com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(strZAy, this.CjQ);
        edVarZAy.ed(this.CjQ.dsM());
        edVarZAy.ed(this.JEb.getWidth());
        edVarZAy.JXf(this.JEb.getHeight());
        edVarZAy.JXf(this.CjQ.ae());
        edVarZAy.ZAy(j);
        edVarZAy.ZAy(z3);
        return this.HFI.ZAy(edVarZAy);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        try {
            this.ys = false;
            if (par()) {
                Zv();
                ed(edVar);
            } else if (JEb()) {
                VN();
            }
        } catch (Throwable th) {
            VN.JXf("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void ZAy(boolean z3, com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar, boolean z7) {
        if (this.bzE || !(!z7 || z3 || this.ys)) {
            if (JEb()) {
                VN();
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
            } else {
                Zv();
                ed(edVar);
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
            }
            this.bzE = false;
        }
    }

    public void ZAy(ZAy.InterfaceC0117ZAy interfaceC0117ZAy) {
        this.Ztl = interfaceC0117ZAy;
    }
}
