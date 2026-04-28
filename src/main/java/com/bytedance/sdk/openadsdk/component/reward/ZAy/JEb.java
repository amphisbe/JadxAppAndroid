package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.VN.qQ;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JEb implements Handler.Callback {
    private static final qQ.ZAy cMH = new qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.1
    };
    private boolean CjQ;
    private final ZAy GEA;
    private boolean JEb;
    private final Activity QgL;
    private final hjQ TH;
    private boolean Vgq;
    private com.bytedance.sdk.openadsdk.core.widget.cMH blP;
    private final String bzE;
    private boolean hjQ;
    private com.bytedance.sdk.openadsdk.VN.CjQ lw;
    private HomeWatcherReceiver nZD;
    private volatile boolean par;
    private uLe uLe;
    private volatile boolean ycf;
    private boolean zJF;
    protected final AtomicBoolean ZAy = new AtomicBoolean(false);
    private final Handler NJ = new Handler(this);
    boolean ed = false;
    boolean JXf = false;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    long f18430pc = 0;
    int ys = 0;
    int HFI = 0;
    int qQ = 0;
    private int YF = 1;
    private boolean VN = true;
    private final com.bytedance.sdk.openadsdk.QgL.ys uH = new com.bytedance.sdk.openadsdk.QgL.ys() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.8
        @Override // com.bytedance.sdk.openadsdk.QgL.ys
        public void ZAy() {
            if (!JEb.this.GEA.DZJ.isFinishing() && JEb.this.GEA.ed.Bkt() && Ztl.GEA(JEb.this.GEA.ed)) {
                JEb.this.NJ.removeMessages(800);
                JEb.this.NJ.sendMessage(JEb.ZAy(1, 0));
            }
        }
    };

    public JEb(ZAy zAy) {
        this.CjQ = true;
        this.GEA = zAy;
        this.QgL = zAy.DZJ;
        this.bzE = zAy.ys;
        hjQ hjq = zAy.ed;
        this.TH = hjq;
        this.CjQ = Ztl.qQ(hjq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.VN.pc VN() {
        String strHFI = com.bytedance.sdk.openadsdk.common.ed.HFI();
        strHFI.getClass();
        switch (strHFI) {
            case "2g":
                return com.bytedance.sdk.openadsdk.VN.pc.TYPE_2G;
            case "3g":
                return com.bytedance.sdk.openadsdk.VN.pc.TYPE_3G;
            case "4g":
                return com.bytedance.sdk.openadsdk.VN.pc.TYPE_4G;
            case "5g":
                return com.bytedance.sdk.openadsdk.VN.pc.TYPE_5G;
            case "wifi":
                return com.bytedance.sdk.openadsdk.VN.pc.TYPE_WIFI;
            default:
                return com.bytedance.sdk.openadsdk.VN.pc.TYPE_UNKNOWN;
        }
    }

    private String hjQ() {
        String strHjQ = com.bytedance.sdk.openadsdk.core.uLe.pc().hjQ();
        if (TextUtils.isEmpty(strHjQ) || this.TH.VR() == null) {
            return strHjQ;
        }
        String strEd = this.TH.VR().ed();
        double dPc = this.TH.VR().pc();
        int iYs = this.TH.VR().ys();
        String strZAy = (this.TH.DX() == null || TextUtils.isEmpty(this.TH.DX().ZAy())) ? "" : this.TH.DX().ZAy();
        String strDsM = this.TH.dsM();
        String strJXf = this.TH.VR().JXf();
        String strZAy2 = this.TH.VR().ZAy();
        String strEd2 = this.TH.VR().ed();
        String strBVN = this.TH.BVN();
        StringBuilder sb2 = new StringBuilder("appname=");
        sb2.append(URLEncoder.encode(strEd));
        sb2.append("&stars=");
        sb2.append(dPc);
        sb2.append("&comments=");
        sb2.append(iYs);
        sb2.append("&icon=");
        sb2.append(URLEncoder.encode(strZAy));
        sb2.append("&downloading=true&id=");
        sb2.append(URLEncoder.encode(strDsM));
        sb2.append("&packageName=");
        sb2.append(URLEncoder.encode(strJXf));
        sb2.append("&downloadUrl=");
        sb2.append(URLEncoder.encode(strZAy2));
        sb2.append("&name=");
        sb2.append(URLEncoder.encode(strEd2));
        sb2.append("&orientation=");
        sb2.append(this.YF == 1 ? "portrait" : "landscape");
        sb2.append("&apptitle=");
        sb2.append(URLEncoder.encode(strBVN));
        return strHjQ + "?" + ((Object) sb2);
    }

    private boolean lw() {
        if (this.blP == null) {
            return false;
        }
        if (this.TH.Bkt() && Ztl.uLe(this.TH)) {
            this.blP.ed(this.TH, this.YF);
            return true;
        }
        this.blP.JXf();
        return false;
    }

    private void nZD() {
        if (this.CjQ) {
            this.blP = (com.bytedance.sdk.openadsdk.core.widget.cMH) this.GEA.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.oS);
        }
    }

    public boolean CjQ() {
        return this.par;
    }

    public boolean GEA() {
        return this.ycf;
    }

    public int JEb() {
        return this.HFI;
    }

    public boolean NJ() {
        return this.zJF;
    }

    public void QgL() {
        if (this.CjQ) {
            com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
            if (cjQ != null) {
                cjQ.JXf(false);
            }
            this.NJ.removeMessages(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);
        }
    }

    public void TH() {
        if (this.CjQ) {
            this.NJ.removeMessages(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);
            this.NJ.removeMessages(600);
        }
    }

    public com.bytedance.sdk.openadsdk.VN.CjQ YF() {
        return this.lw;
    }

    public com.bytedance.sdk.openadsdk.QgL.ys bzE() {
        return this.uH;
    }

    public int cMH() {
        return this.ys;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        com.bytedance.sdk.openadsdk.core.widget.cMH cmh;
        uLe ule;
        int i7 = message.what;
        if (i7 == 900) {
            if (!this.par || !Ztl.uLe(this.GEA.ed)) {
                return true;
            }
            int i9 = message.arg1;
            if (i9 > 0) {
                this.GEA.SEt.pc(true);
                int iEd = this.GEA.zJF.ed(i9);
                if (iEd == i9) {
                    this.GEA.SEt.ZAy(String.valueOf(i9), null);
                } else if (iEd > 0) {
                    this.GEA.SEt.ZAy(String.valueOf(i9), String.format(com.bytedance.sdk.component.utils.hjQ.ZAy(this.GEA.DZJ.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(iEd)));
                } else if (!Ztl.CjQ(this.TH) || GEA()) {
                    this.GEA.blP.set(true);
                    this.GEA.cA.GEA();
                } else {
                    this.GEA.SEt.ZAy(String.valueOf(i9), com.bytedance.sdk.component.utils.hjQ.ZAy(this.GEA.DZJ.getApplicationContext(), "tt_reward_screen_skip_tx"));
                    this.GEA.SEt.ys(true);
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = AVMDLDataLoader.KeyIsMaxIpCountEachDomain;
                messageObtain.arg1 = i9 - 1;
                this.NJ.sendMessageDelayed(messageObtain, 1000L);
                pc(i9);
            } else {
                if (!Ztl.CjQ(this.TH) || (Ztl.lw(this.TH) && this.GEA.zJF.qQ())) {
                    this.GEA.SEt.pc(false);
                    this.GEA.blP.set(true);
                    this.GEA.cA.GEA();
                } else {
                    this.GEA.SEt.JXf();
                    this.GEA.SEt.ys(true);
                }
                if (!this.JEb) {
                    this.zJF = true;
                }
            }
            this.GEA.NK.blP();
        } else {
            if (i7 != 800 || ((cmh = this.blP) != null && (!cmh.isShown() || this.blP.pc()))) {
                return true;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i10 = message.arg2;
                if (i10 != 0) {
                    jSONObject.put("remove_loading_page_reason", i10);
                }
                String strQgL = Ztl.QgL(this.TH);
                ZAy zAy = this.GEA;
                if (zAy != null && (ule = zAy.ms) != null) {
                    String strZJF = ule.zJF();
                    if (!TextUtils.isEmpty(strZJF)) {
                        strQgL = strZJF;
                    }
                }
                jSONObject.put("playable_url", strQgL);
                com.bytedance.sdk.openadsdk.core.widget.cMH cmh2 = this.blP;
                displayDuration = cmh2 != null ? cmh2.getDisplayDuration() : 0L;
                jSONObject.put("duration", displayDuration);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.RFPM", "handleMessage json error", e2);
            }
            long j = displayDuration;
            ZAy zAy2 = this.GEA;
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(zAy2.ed, zAy2.ys, "remove_loading_page", jSONObject, j);
            this.NJ.removeMessages(800);
            if (!this.QgL.isFinishing()) {
                this.GEA.zJF.ys();
            }
        }
        return true;
    }

    public void par() {
        if (this.CjQ && this.lw != null && DZJ.pc(this.GEA.ms.cMH())) {
            this.lw.JXf(true);
        }
    }

    public void qQ() {
        if (this.CjQ && !this.blP.isShown()) {
            com.bytedance.sdk.openadsdk.core.widget.cMH cmh = this.blP;
            if (cmh != null) {
                cmh.ed(this.TH, this.YF);
                this.blP.setProgress(this.GEA.ms.cMH() != null ? this.GEA.ms.cMH().getProgress() : 0);
            }
            com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
            if (cjQ != null) {
                cjQ.RMZ();
            }
        }
    }

    public boolean uLe() {
        com.bytedance.sdk.openadsdk.core.widget.cMH cmh = this.blP;
        return cmh != null && cmh.isShown();
    }

    public void HFI() {
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ;
        com.bytedance.sdk.openadsdk.utils.bzE bze;
        if (this.CjQ) {
            if (!Ztl.CjQ(this.TH) && this.blP.isShown() && (bze = this.GEA.th) != null) {
                bze.ZAy(JEb() * 1000);
            }
            if (Ztl.YF(this.TH) && this.blP.isShown()) {
                ZAy zAy = this.GEA;
                zAy.Dvk.ed(zAy.cA);
            }
            com.bytedance.sdk.openadsdk.core.widget.cMH cmh = this.blP;
            if (cmh != null) {
                cmh.JXf();
            }
            if (this.ZAy.getAndSet(true)) {
                return;
            }
            if (this.GEA.ms.OB() && (cjQ = this.lw) != null) {
                cjQ.ZAy(1);
            }
            if (Ztl.qQ(this.TH) && Ztl.lw(this.TH)) {
                uLe ule = this.GEA.ms;
                if (ule == null || ule.OB()) {
                    ZAy zAy2 = this.GEA;
                    zAy2.Dvk.ZAy(zAy2.cA);
                    return;
                }
                int i7 = !this.GEA.ms.YF() ? 2 : 3;
                com.bytedance.sdk.openadsdk.VN.CjQ cjQ2 = this.lw;
                if (cjQ2 != null) {
                    cjQ2.ZAy(i7);
                }
                if (Ztl.uLe(this.GEA.ed)) {
                    ZAy zAy3 = this.GEA;
                    int i9 = zAy3.HFI;
                    hjQ hjq = zAy3.ed;
                    ZAy(i9, hjq, hjq.Cxj());
                    ys();
                    this.GEA.NK.NJ();
                }
                this.GEA.Dvk.ZAy(false);
                this.GEA.ms.Dvk();
                this.ycf = true;
                this.GEA.SEt.JXf(false);
                this.GEA.zJF.ys(true);
                this.GEA.yZ = true;
                if (Ztl.YF(this.TH)) {
                    this.NJ.removeMessages(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);
                    this.GEA.SEt.pc(false);
                    uH uHVar = this.GEA.Bc;
                    if (uHVar != null) {
                        uHVar.removeMessages(1);
                        this.GEA.Bc.sendEmptyMessageDelayed(600, 1000L);
                    }
                }
                com.bytedance.sdk.openadsdk.VN.CjQ cjQ3 = this.lw;
                if (cjQ3 != null) {
                    cjQ3.JXf(true);
                }
            }
        }
    }

    public void JXf() {
        if (this.CjQ && !this.Vgq) {
            this.Vgq = true;
            JXf(false);
            ZAy(this.QgL.getApplicationContext());
            com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
            if (cjQ != null) {
                cjQ.Dvk();
            }
            this.NJ.removeCallbacksAndMessages(null);
        }
    }

    public void ed() {
        if (this.CjQ && !this.ZAy.getAndSet(true)) {
            this.uLe.SEt();
            if (Ztl.CjQ(this.TH)) {
                this.uLe.qQ();
            }
        }
    }

    public void pc() {
        if (this.CjQ) {
            try {
                HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
                this.nZD = homeWatcherReceiver;
                homeWatcherReceiver.ZAy(new HomeWatcherReceiver.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.7
                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.ZAy
                    public void ZAy() {
                        JEb.this.JXf = true;
                    }

                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.ZAy
                    public void ed() {
                        JEb.this.JXf = true;
                    }
                });
                this.QgL.getApplicationContext().registerReceiver(this.nZD, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Throwable unused) {
            }
        }
    }

    public void ys() {
        if (this.CjQ && this.f18430pc <= 0) {
            this.f18430pc = System.currentTimeMillis();
            Handler handler = this.NJ;
            handler.sendMessage(handler.obtainMessage(AVMDLDataLoader.KeyIsMaxIpCountEachDomain, JEb(), 0));
            JXf(true);
        }
    }

    public static Message ZAy(int i7, int i9) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 800;
        messageObtain.arg1 = i7;
        if (i7 == 3) {
            messageObtain.arg2 = i9;
        }
        return messageObtain;
    }

    public void ZAy(int i7) {
        if (this.CjQ) {
            if (i7 == 5) {
                this.JEb = true;
                if (Ztl.lw(this.TH)) {
                    this.NJ.removeMessages(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);
                    this.GEA.Bc.sendEmptyMessage(600);
                }
            }
            this.NJ.sendMessage(ZAy(i7, 0));
        }
    }

    public void ed(boolean z3) {
        if (this.CjQ) {
            if (z3) {
                try {
                    if (!TextUtils.isEmpty(this.uLe.zJF()) && this.uLe.hjQ() != 0) {
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy(this.uLe.zJF(), this.uLe.hjQ(), this.uLe.ycf());
                    }
                } catch (Throwable unused) {
                }
            }
            if (z3) {
                try {
                    if (TextUtils.isEmpty(this.uLe.zJF())) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ed(this.uLe.zJF());
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void pc(int i7) {
        this.ys = i7 - 1;
    }

    public void ys(int i7) {
        this.ys = i7;
    }

    public void pc(boolean z3) {
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ;
        if (this.CjQ && (cjQ = this.lw) != null) {
            cjQ.JXf(z3);
        }
    }

    public void ys(boolean z3) {
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ;
        if (this.CjQ && (cjQ = this.lw) != null) {
            cjQ.ZAy(z3);
        }
    }

    public void JXf(boolean z3) {
        if (this.CjQ) {
            this.par = z3;
            if (z3) {
                return;
            }
            this.NJ.removeMessages(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);
        }
    }

    public void ed(int i7) {
        com.bytedance.sdk.openadsdk.core.widget.cMH cmh;
        if (this.CjQ && (cmh = this.blP) != null) {
            cmh.setProgress(i7);
        }
    }

    public int JXf(int i7) {
        return this.qQ - (this.HFI - i7);
    }

    public void ZAy() {
        if (this.CjQ && !this.hjQ) {
            this.hjQ = true;
            ZAy zAy = this.GEA;
            this.uLe = zAy.ms;
            this.YF = zAy.Al;
            nZD();
            if (lw() && Ztl.uLe(this.TH) && Ztl.GEA(this.TH)) {
                Handler handler = this.NJ;
                handler.sendMessageDelayed(handler.obtainMessage(800, 2, Ztl.ZAy(2)), Ztl.blP(this.TH) * 1000);
            }
        }
    }

    public void JXf(String str) {
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
        if (cjQ == null || !this.CjQ) {
            return;
        }
        cjQ.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(this.TH));
        this.lw.CjQ(str);
    }

    public void ed(String str) {
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
        if (cjQ != null) {
            if (!this.CjQ) {
                return;
            }
            cjQ.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(this.TH));
            this.lw.JEb(str);
        }
        if (GEA()) {
            this.GEA.ms.ys(true);
            this.GEA.gp.ZAy(true);
            this.GEA.yZ = true;
        }
    }

    public void ZAy(final com.bytedance.sdk.openadsdk.QgL.HFI hfi, boolean z3) {
        com.bytedance.sdk.openadsdk.GEA.ed edVar;
        com.bytedance.sdk.component.ZAy.uLe uleEd;
        com.bytedance.sdk.openadsdk.VN.CjQ cjQYs;
        if (this.CjQ && Ztl.qQ(this.TH) && this.GEA.XC) {
            if (com.bytedance.sdk.openadsdk.core.JEb.ed().uLe()) {
                com.bytedance.sdk.openadsdk.VN.qQ.ZAy(cMH);
            }
            com.bytedance.sdk.openadsdk.VN.ZAy zAy = new com.bytedance.sdk.openadsdk.VN.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.2
                @Override // com.bytedance.sdk.openadsdk.VN.ZAy
                public void ZAy(int i7, String str) {
                    super.ZAy(i7, str);
                    if (JEb.this.blP == null || !JEb.this.blP.isShown()) {
                        return;
                    }
                    JEb.this.NJ.sendMessage(JEb.ZAy(3, Ztl.ZAy(i7)));
                }

                @Override // com.bytedance.sdk.openadsdk.VN.ZAy
                public void ed() {
                    JEb.this.GEA.ms.QgL().JXf(true);
                    com.bytedance.sdk.openadsdk.QgL.HFI hfi2 = hfi;
                    if (hfi2 != null) {
                        hfi2.ZAy();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.VN.ZAy
                public com.bytedance.sdk.openadsdk.VN.pc ZAy() {
                    return JEb.VN();
                }

                @Override // com.bytedance.sdk.openadsdk.VN.ZAy
                public void ZAy(JSONObject jSONObject) {
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(JEb.this.TH, JEb.this.bzE, "playable_track", jSONObject);
                }
            };
            com.bytedance.sdk.openadsdk.VN.JXf jXf = new com.bytedance.sdk.openadsdk.VN.JXf() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.3
                @Override // com.bytedance.sdk.openadsdk.VN.JXf
                public void ZAy(String str, JSONObject jSONObject) {
                    JEb.this.GEA.ms.QgL().ZAy(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BidResponsedEx.KEY_CID, this.TH.dsM());
                jSONObject.put("log_extra", this.TH.ae());
                cjQYs = com.bytedance.sdk.openadsdk.VN.CjQ.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), this.GEA.ms.cMH().getWebView(), jXf, zAy).qQ(this.GEA.ms.zJF()).ys(com.bytedance.sdk.openadsdk.common.ed.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).ZAy(com.bytedance.sdk.openadsdk.common.ed.ZAy()).JXf(jSONObject).ZAy("sdkEdition", com.bytedance.sdk.openadsdk.common.ed.JXf()).ed(com.bytedance.sdk.openadsdk.common.ed.ys()).pc(com.bytedance.sdk.openadsdk.common.ed.pc()).pc(false).ZAy(z3).ZAy(Ztl.blP(this.TH)).ed(Ztl.blP(this.TH)).ys(Ztl.uLe(this.TH));
                this.lw = cjQYs;
            } catch (Exception unused) {
                if (this.lw == null) {
                    edVar = new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.4
                        @Override // com.bytedance.sdk.openadsdk.GEA.ed
                        public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("PlayablePlugin_init").ed(jSONObject2.toString());
                        }
                    };
                }
            } catch (Throwable th) {
                if (this.lw == null) {
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("PlayablePlugin_init", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.4
                        @Override // com.bytedance.sdk.openadsdk.GEA.ed
                        public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("PlayablePlugin_init").ed(jSONObject2.toString());
                        }
                    });
                }
                throw th;
            }
            if (cjQYs == null) {
                edVar = new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.4
                    @Override // com.bytedance.sdk.openadsdk.GEA.ed
                    public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("PlayablePlugin_is_null", true);
                        return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("PlayablePlugin_init").ed(jSONObject2.toString());
                    }
                };
                com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("PlayablePlugin_init", false, edVar);
            }
            if (this.lw != null && !TextUtils.isEmpty(Ztl.par(this.TH))) {
                this.lw.JXf(Ztl.par(this.TH));
            }
            com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
            if (cjQ != null) {
                Set<String> setPar = cjQ.par();
                final WeakReference weakReference = new WeakReference(this.lw);
                for (String str : setPar) {
                    if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (uleEd = this.GEA.ms.QgL().ed()) != null) {
                        uleEd.ZAy(str, new com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.5
                            @Override // com.bytedance.sdk.component.ZAy.ys
                            public JSONObject ZAy(JSONObject jSONObject2, com.bytedance.sdk.component.ZAy.HFI hfi2) {
                                try {
                                    com.bytedance.sdk.openadsdk.VN.CjQ cjQ2 = (com.bytedance.sdk.openadsdk.VN.CjQ) weakReference.get();
                                    if (cjQ2 == null) {
                                        return null;
                                    }
                                    return cjQ2.pc(ZAy(), jSONObject2);
                                } catch (Throwable unused2) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public void HFI(boolean z3) {
        if (this.CjQ && z3 && !this.GEA.zJF.qQ()) {
            com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
            if (cjQ != null) {
                cjQ.ZAy(1);
            }
            boolean zULe = Ztl.uLe(this.TH);
            if ((zULe || Ztl.lw(this.TH)) && this.TH.Bkt() && !Ztl.GEA(this.TH)) {
                Handler handler = this.NJ;
                handler.sendMessageDelayed(handler.obtainMessage(800, 0, 0), 1000L);
            }
            if (zULe) {
                this.GEA.zJF.CjQ();
                this.GEA.ms.ed(true);
                this.GEA.ms.JXf(true);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), this.GEA.ed, this.bzE, "py_loading_success");
            }
        }
    }

    public void ZAy(DownloadListener downloadListener) {
        com.bytedance.sdk.component.JEb.HFI hfiPar;
        if (this.CjQ && (hfiPar = this.uLe.par()) != null) {
            String strHjQ = hjQ();
            if (TextUtils.isEmpty(strHjQ)) {
                return;
            }
            hfiPar.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(this.QgL, this.uLe.TH(), this.TH.dsM(), null, false) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.JEb.6
                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    if (JEb.this.VN) {
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), JEb.this.TH, JEb.this.bzE, "loading_h5_success");
                    }
                    super.onPageFinished(webView, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    JEb.this.VN = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    JEb.this.VN = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i7, String str, String str2) {
                    super.onReceivedError(webView, i7, str, str2);
                    JEb.this.VN = false;
                }
            });
            hfiPar.a_(strHjQ);
            hfiPar.setDisplayZoomControls(false);
            hfiPar.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.uLe.TH(), this.uLe.bzE()));
            hfiPar.setDownloadListener(downloadListener);
        }
    }

    public void ZAy(boolean z3) {
        if (this.CjQ && z3) {
            this.uLe.cMH().setDomStorageEnabled(true);
        }
    }

    private void ZAy(Context context) {
        if (this.CjQ) {
            try {
                this.nZD.ZAy(null);
                context.getApplicationContext().unregisterReceiver(this.nZD);
            } catch (Throwable unused) {
            }
        }
    }

    public void ZAy(String str) {
        if (this.CjQ && this.JXf) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", System.currentTimeMillis() - this.f18430pc);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.RFPM", "sendPlayableEvent error", e2);
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ed(this.TH, this.bzE, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.JXf = false;
            }
        }
    }

    public void ZAy(JSONObject jSONObject) {
        if (this.CjQ && jSONObject != null) {
            try {
                jSONObject.put("duration", System.currentTimeMillis() - this.f18430pc);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.RFPM", "endShow json error", e2);
            }
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ys ysVar) {
        com.bytedance.sdk.openadsdk.core.widget.cMH cmh;
        if (!this.CjQ || (cmh = this.blP) == null || cmh.getDownloadButton() == null) {
            return;
        }
        if (Ztl.uLe(this.TH) || Ztl.lw(this.TH)) {
            this.blP.getDownloadButton().setOnClickListener(ysVar);
            this.blP.getDownloadButton().setOnTouchListener(ysVar);
        }
    }

    public void ZAy(int i7, hjQ hjq, boolean z3) {
        if (this.CjQ && hjq != null) {
            this.HFI = hjq.QTp();
            this.qQ = com.bytedance.sdk.openadsdk.core.uLe.pc().ZAy(String.valueOf(i7), z3);
        }
    }

    public void ZAy(int i7, String str, String str2) {
        if (this.CjQ) {
            try {
                com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
                if (cjQ != null) {
                    cjQ.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(this.TH));
                    this.lw.ZAy(i7, str, str2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void ZAy(boolean z3, String str, int i7) {
        if (this.CjQ) {
            try {
                com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.lw;
                if (cjQ != null) {
                    cjQ.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(this.TH));
                    this.lw.ZAy(z3, str, i7);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void ZAy(long j) {
        if (this.CjQ) {
            Message messageObtain = Message.obtain();
            messageObtain.what = AVMDLDataLoader.KeyIsMaxIpCountEachDomain;
            messageObtain.arg1 = cMH();
            this.NJ.sendMessageDelayed(messageObtain, j);
        }
    }
}
