package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.R;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.component.adexpress.pc.JEb;
import com.bytedance.sdk.openadsdk.core.Dvk;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.ed.ed;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI;
import com.bytedance.sdk.openadsdk.pc.JXf;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.blP;
import com.bytedance.sdk.openadsdk.utils.nZD;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class uLe implements com.bytedance.sdk.openadsdk.QgL.CjQ {
    protected com.bytedance.sdk.openadsdk.pc.pc.ys CjQ;
    private boolean DZJ;
    private ILoader Dh;
    private int GEA;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private boolean f18441Ka;
    private com.bytedance.sdk.component.JEb.HFI NJ;
    private boolean NK;
    private com.bytedance.sdk.openadsdk.core.widget.ZAy.ys OB;
    private int QgL;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy SEt;
    private final boolean TH;
    private boolean VN;
    private float Vgq;
    private long XC;
    ms ZAy;
    private HFI.ZAy Zei;
    private boolean bE;
    private boolean bkN;
    private int bzE;
    ms ed;
    private com.bytedance.sdk.openadsdk.common.pc gon;
    private View hjQ;
    private boolean lw;
    private com.bytedance.sdk.openadsdk.common.TH ms;
    private boolean mtK;
    private boolean nZD;
    private boolean pOH;
    private final String par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected String f18442pc;
    private boolean uBq;
    private long uH;
    private com.bytedance.sdk.component.JEb.HFI uLe;
    private String uk;
    private int yZ;
    private View ycf;
    com.bytedance.sdk.openadsdk.pc.QgL ys;
    private String zEM;
    private float zJF;
    protected boolean JXf = true;
    private boolean YF = false;
    private final AtomicBoolean blP = new AtomicBoolean(true);
    int HFI = 0;
    String qQ = "";
    boolean JEb = false;
    private SparseArray<JXf.ZAy> Ztl = new SparseArray<>();
    private boolean lU = true;
    private float RMZ = -1.0f;
    private float gp = -1.0f;
    private boolean Dvk = false;
    private long Bc = -1;
    private volatile int Zv = 0;
    private int RW = -1;
    private volatile int Al = 0;
    private volatile int iXK = 0;
    private long qld = 0;
    public boolean cMH = false;
    private int nEt = -1;

    public static class JXf implements com.bytedance.sdk.openadsdk.QgL.cMH {
        private final com.bytedance.sdk.component.JEb.HFI ZAy;

        @Override // com.bytedance.sdk.openadsdk.QgL.cMH
        public void ZAy() {
            com.bytedance.sdk.component.JEb.HFI hfi = this.ZAy;
            if (hfi == null) {
                return;
            }
            hfi.GEA();
        }

        @Override // com.bytedance.sdk.openadsdk.QgL.cMH
        public void ed() {
            com.bytedance.sdk.component.JEb.HFI hfi = this.ZAy;
            if (hfi == null) {
                return;
            }
            hfi.YF();
        }

        private JXf(com.bytedance.sdk.component.JEb.HFI hfi) {
            this.ZAy = hfi;
        }
    }

    public static class ed implements com.bytedance.sdk.openadsdk.QgL.ZAy {
        private final View ZAy;

        public ed(View view) {
            this.ZAy = view;
        }

        @Override // com.bytedance.sdk.openadsdk.QgL.ZAy
        public int ZAy() {
            View view = this.ZAy;
            int measuredHeight = view != null ? view.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? DZJ.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy()) : measuredHeight;
        }

        @Override // com.bytedance.sdk.openadsdk.QgL.ZAy
        public int ed() {
            View view = this.ZAy;
            int measuredWidth = view != null ? view.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? DZJ.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy()) : measuredWidth;
        }
    }

    public interface pc {
        void ZAy(WebView webView, int i7);

        void ZAy(WebView webView, String str);

        void ZAy(WebView webView, String str, Bitmap bitmap);
    }

    public uLe(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.SEt = zAy;
        this.par = zAy.ys;
        this.TH = zAy.f18437pc;
    }

    public static /* synthetic */ int GEA(uLe ule) {
        int i7 = ule.iXK;
        ule.iXK = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int NJ(uLe ule) {
        int i7 = ule.Zv;
        ule.Zv = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int TH(uLe ule) {
        int i7 = ule.Al;
        ule.Al = i7 + 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void XC() {
        this.pOH = true;
        this.f18441Ka = false;
        this.SEt.Bc.removeMessages(600);
        this.SEt.Bc.removeMessages(700);
        this.SEt.Bc.removeMessages(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);
        this.SEt.SEt.pc(false);
        this.SEt.blP.set(true);
        this.SEt.cA.GEA();
        hjQ hjq = this.SEt.ed;
        hjq.xt();
        if (hjq.xt() || !pOH.CjQ(Ztl.ZAy(hjq))) {
            return;
        }
        View viewCMH = this.SEt.OB.cMH();
        View.OnClickListener onClickListener = (View.OnClickListener) viewCMH.getTag(viewCMH.getId());
        if (onClickListener != null) {
            ZAy zAy = new ZAy(this.SEt, viewCMH, onClickListener);
            viewCMH.setOnClickListener(zAy);
            viewCMH.setOnTouchListener(zAy);
        }
    }

    private void Zv() {
        this.ed.ZAy("showPlayableEndCardOverlay", (JSONObject) null);
        this.SEt.Bc.sendEmptyMessageDelayed(600, 1000L);
        this.SEt.Bc.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.5
            @Override // java.lang.Runnable
            public void run() {
                uLe.this.XC();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.bzE bze = this.SEt.th;
        if (bze != null) {
            bze.ZAy(0L);
        }
    }

    private com.bytedance.sdk.openadsdk.pc.pc.ys yZ() {
        hjQ hjq = this.SEt.ed;
        return new com.bytedance.sdk.openadsdk.pc.YF(Ztl.qQ(hjq) ? 3 : 2, this.TH ? "rewarded_video" : "fullscreen_interstitial_ad", hjq);
    }

    public boolean Bc() {
        return this.cMH;
    }

    public boolean DZJ() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.NJ;
        return hfi == null || hfi.getWebView() == null;
    }

    public void Dvk() {
        DZJ.ZAy((View) this.uLe, 8);
    }

    public void NK() {
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ys;
        if (qgL != null) {
            qgL.ys();
        }
    }

    public boolean OB() {
        return this.VN && this.blP.get();
    }

    public void SEt() {
        DZJ.ZAy((View) this.NJ, 0);
        DZJ.ZAy((View) this.uLe, 8);
    }

    public boolean bE() {
        return this.pOH;
    }

    public void ms() {
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.CjQ;
        if (ysVar != null) {
            ysVar.cMH();
        }
    }

    public boolean pOH() {
        return this.f18441Ka;
    }

    public boolean uBq() {
        ms msVar = this.ZAy;
        if (msVar == null) {
            return false;
        }
        return msVar.JEb();
    }

    public void GEA() {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        hjQ hjq = this.SEt.ed;
        String strHFI = hjq.HFI();
        if (!TextUtils.isEmpty(strHFI) && (cjQ = this.SEt.Yh) != null && (cjQ.OB() || this.SEt.Yh.pOH().nZD())) {
            this.f18442pc = strHFI;
        } else if (Ztl.ys(hjq)) {
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
            if (edVarJA != null) {
                this.f18442pc = edVarJA.QgL();
            }
        } else {
            this.f18442pc = Ztl.TH(hjq);
        }
        String strZAy = ZAy(this.f18442pc, hjq, this.QgL, this.GEA, this.bzE);
        this.f18442pc = strZAy;
        if (TextUtils.isEmpty(strZAy)) {
            return;
        }
        this.DZJ = this.f18442pc.contains("use_second_endcard=1");
    }

    public void JEb() {
        this.ZAy.ZAy("showPlayableEndCardOverlay", (JSONObject) null);
        this.SEt.Bc.sendEmptyMessageDelayed(600, 1000L);
        this.SEt.Bc.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.6
            @Override // java.lang.Runnable
            public void run() {
                uLe.this.XC();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.bzE bze = this.SEt.th;
        if (bze != null) {
            bze.ZAy(0L);
        }
    }

    public void NJ() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.NJ;
        if (hfi != null) {
            Dvk.ZAy(hfi.getWebView());
        }
        com.bytedance.sdk.component.JEb.HFI hfi2 = this.uLe;
        if (hfi2 != null) {
            Dvk.ZAy(hfi2.getWebView());
        }
        hjQ hjq = this.SEt.ed;
        long j = this.XC;
        if (j > 0) {
            if (this.Bc > 0) {
                this.XC = (SystemClock.elapsedRealtime() - this.Bc) + j;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", hjQ.JXf(hjq) ? 7 : 0);
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.SEt.ed, this.par, "second_endcard_duration", jSONObject, this.XC);
        }
        this.NJ = null;
        if (this.CjQ != null && !VN.pc(hjq) && !VN.ys(hjq) && !hjQ.JXf(hjq)) {
            this.CjQ.ZAy(true);
            this.CjQ.QgL();
        }
        ms msVar = this.ZAy;
        if (msVar != null) {
            msVar.QgL();
        }
        ms msVar2 = this.ed;
        if (msVar2 != null) {
            msVar2.QgL();
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ys;
        if (qgL != null) {
            qgL.pc(hjq.RUe() || Ztl.qQ(hjq));
        }
        DeviceUtils.AudioInfoReceiver.ed(this);
    }

    public ms QgL() {
        return this.ZAy;
    }

    public boolean RMZ() {
        return this.JEb;
    }

    public ms TH() {
        return this.ed;
    }

    public void VN() {
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.CjQ;
        if (ysVar != null) {
            ysVar.JEb();
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ys;
        if (qgL != null) {
            qgL.CjQ();
        }
    }

    public boolean Vgq() {
        return hjQ.JXf(this.SEt.ed) ? this.DZJ && !this.NK && this.SEt.uBq.QgL() : this.DZJ && !this.NK && this.blP.get() && this.VN;
    }

    public boolean YF() {
        return this.blP.get();
    }

    public void Ztl() {
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.CjQ;
        if (ysVar != null) {
            ysVar.qQ();
        }
    }

    public boolean blP() {
        return this.VN;
    }

    public com.bytedance.sdk.openadsdk.pc.QgL bzE() {
        return this.ys;
    }

    public com.bytedance.sdk.component.JEb.HFI cMH() {
        return this.NJ;
    }

    public void gp() {
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.CjQ;
        if (ysVar != null) {
            ysVar.JXf();
            this.CjQ.pc();
        }
    }

    public int hjQ() {
        return this.HFI;
    }

    public void lU() {
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ys;
        if (qgL != null) {
            qgL.ZAy(System.currentTimeMillis());
        }
    }

    public void lw() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.NJ;
        if (hfi != null) {
            hfi.TH();
        }
        com.bytedance.sdk.component.JEb.HFI hfi2 = this.uLe;
        if (hfi2 != null) {
            hfi2.TH();
        }
        if (this.Bc == 0) {
            this.Bc = SystemClock.elapsedRealtime();
        }
        hjQ hjq = this.SEt.ed;
        ms msVar = this.ZAy;
        if (msVar != null) {
            msVar.par();
            com.bytedance.sdk.component.JEb.HFI hfi3 = this.NJ;
            if (hfi3 != null) {
                if (hfi3.getVisibility() == 0) {
                    this.ZAy.ed(true);
                    ed(this.ZAy, true);
                    ZAy(this.ZAy, false, true);
                    if (Ztl.cMH(hjq) && !this.pOH && this.SEt.ed.xt()) {
                        JEb();
                    }
                } else {
                    this.ZAy.ed(false);
                    ed(this.ZAy, false);
                    ZAy(this.ZAy, true, false);
                }
            }
        }
        if (this.ed != null && Ztl.CjQ(hjq)) {
            this.ed.par();
            com.bytedance.sdk.component.JEb.HFI hfi4 = this.uLe;
            if (hfi4 != null) {
                if (hfi4.getVisibility() == 0) {
                    this.ed.ed(true);
                    ed(this.ed, true);
                    ZAy(this.ed, false, true);
                    if (!this.pOH && this.SEt.ed.xt()) {
                        Zv();
                    }
                } else {
                    this.ed.ed(false);
                    ed(this.ed, false);
                    ZAy(this.ed, true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ys;
        if (qgL != null) {
            qgL.qQ();
        }
    }

    public void nZD() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.NJ;
        if (hfi != null) {
            hfi.GEA();
        }
        com.bytedance.sdk.component.JEb.HFI hfi2 = this.uLe;
        if (hfi2 != null) {
            hfi2.GEA();
        }
        if (this.Bc > 0) {
            this.XC = (SystemClock.elapsedRealtime() - this.Bc) + this.XC;
            this.Bc = 0L;
        }
        ms msVar = this.ZAy;
        if (msVar != null) {
            msVar.ed(false);
            ed(this.ZAy, false);
            ZAy(this.ZAy, true, false);
        }
        if (this.ed == null || !Ztl.CjQ(this.SEt.ed)) {
            return;
        }
        this.ed.ed(false);
        ed(this.ed, false);
        ZAy(this.ed, true, false);
    }

    public com.bytedance.sdk.component.JEb.HFI par() {
        return this.uLe;
    }

    public void uH() {
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.CjQ;
        if (ysVar != null) {
            ysVar.CjQ();
        }
    }

    public boolean uLe() {
        String str = this.f18442pc;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public String ycf() {
        return this.qQ;
    }

    public String zJF() {
        return this.f18442pc;
    }

    public void CjQ() {
        if (this.NJ == null) {
            return;
        }
        this.blP.set(this.nZD);
        if (this.uLe.getVisibility() == 0 && this.nZD) {
            Zv();
            return;
        }
        this.SEt.SEt.JXf(false);
        this.SEt.zJF.qQ(CjQ.JXf);
        ZAy(this.ZAy, true, false);
        ed(this.ZAy, false);
        ZAy(this.ZAy, false);
        this.NJ.NJ();
        if (this.nZD) {
            this.uLe.setVisibility(0);
            ZAy(this.ed, this.SEt.yZ, true);
            ed(this.ed, true);
            ZAy(this.ed, true);
            this.SEt.Bc.removeMessages(600);
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.SEt;
            if (!zAy.Dvk.JXf(zAy.cA)) {
                this.SEt.cA.ycf();
            }
        } else {
            if (this.SEt.zJF.ZAy()) {
                this.SEt.zJF.ZAy(5);
            }
            this.SEt.Dvk.pc();
            this.SEt.th.ZAy(r0.CjQ);
        }
        this.f18441Ka = true;
    }

    public void HFI() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.SEt;
        hjQ hjq = zAy.ed;
        if (TextUtils.isEmpty(hjQ.ZAy(zAy.bE, hjq))) {
            if (hjq != null && !hjq.uH() && this.Dh == null && uLe()) {
                this.uk = hjq.HhT();
                this.Dh = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ed();
                int iZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(this.Dh, this.uk);
                this.yZ = iZAy;
                this.RW = iZAy > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.uk)) {
                    com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ys;
                    if (qgL != null) {
                        qgL.ZAy(this.RW);
                    }
                    JXf.ZAy.ZAy(this.qld, hjq, "landingpage_endcard", this.Dh, this.uk);
                }
            }
            if ((TextUtils.isEmpty(this.f18442pc) || !this.f18442pc.contains("play.google.com/store")) && !VN.HFI(hjq) && !VN.ys(hjq)) {
                Log.d("TTAD.RFWVM", "preLoadEndCardForce: return mShouldPreloadEndCard " + this.JXf + ",webViewIsLoading " + this.mtK);
                if (this.JXf) {
                    boolean z3 = this.SEt.aM;
                    if (this.NJ != null && ((z3 || !TextUtils.isEmpty(this.f18442pc)) && hjQ.ed(hjq))) {
                        if (this.mtK) {
                            return;
                        }
                        String strI = e.i(new StringBuilder(), this.f18442pc, "&is_pre_render=1");
                        com.bytedance.sdk.openadsdk.pc.QgL qgL2 = this.ys;
                        if (qgL2 != null) {
                            qgL2.pc();
                        }
                        if (Ztl.qQ(hjq)) {
                            com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ed(hjq);
                        }
                        nZD.ZAy(this.NJ, strI);
                        this.SEt.zJF.ZAy(strI);
                        this.mtK = true;
                        return;
                    }
                    if (hjQ.JXf(hjq)) {
                        this.SEt.uBq.JXf();
                        return;
                    }
                    return;
                }
                return;
            }
            this.JEb = true;
        }
    }

    public void qQ() {
        hjQ hjq = this.SEt.ed;
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
        if (edVarJA == null) {
            return;
        }
        String strQgL = edVarJA.QgL();
        this.zEM = strQgL;
        if (TextUtils.isEmpty(strQgL)) {
            return;
        }
        this.zEM = ZAy(this.zEM, hjq, this.QgL, this.GEA, this.bzE);
        this.uLe.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), this.ed, hjq.dsM(), this.ys, hjq.RUe() || Ztl.qQ(hjq)) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = uLe.this.CjQ;
                if (ysVar != null) {
                    ysVar.HFI();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = uLe.this.CjQ;
                if (ysVar != null) {
                    ysVar.ys();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i7, String str, String str2) {
                if (uLe.this.ZAy(str2)) {
                    return;
                }
                uLe.this.nZD = false;
                uLe ule = uLe.this;
                ule.HFI = i7;
                ule.qQ = str;
                if (ule.CjQ != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Module.ResponseKey.Code, i7);
                        jSONObject.put("msg", str);
                        uLe.this.CjQ.ZAy(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i7, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    uLe.this.nZD = false;
                    if (webResourceResponse != null) {
                        uLe.this.HFI = webResourceResponse.getStatusCode();
                        uLe.this.qQ = "onReceivedHttpError";
                    }
                }
                if (uLe.this.CjQ != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (webResourceResponse != null) {
                            jSONObject.put(Module.ResponseKey.Code, webResourceResponse.getStatusCode());
                            jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        }
                        uLe.this.CjQ.ZAy(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (webResourceRequest != null) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !uLe.this.ZAy(webResourceRequest.getUrl().toString())) {
                    uLe.this.nZD = false;
                    if (uLe.this.CjQ != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (webResourceError != null) {
                                jSONObject.put(Module.ResponseKey.Code, webResourceError.getErrorCode());
                                jSONObject.put("msg", webResourceError.getDescription());
                            }
                            uLe.this.CjQ.ZAy(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceError != null) {
                        uLe.this.HFI = webResourceError.getErrorCode();
                        uLe.this.qQ = String.valueOf(webResourceError.getDescription());
                    }
                    if (webResourceRequest == null) {
                        return;
                    }
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }
        });
        this.uLe.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.ed, this.ys) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i7) {
                super.onProgressChanged(webView, i7);
                if (!uLe.this.SEt.qQ || uLe.this.SEt.f18436Ka == null) {
                    return;
                }
                uLe.this.SEt.f18436Ka.ZAy(webView, i7, uLe.this.Zei);
            }
        });
        nZD.ZAy(this.uLe, this.zEM);
        this.nZD = true;
    }

    public void ys() {
        if (Ztl.ys(this.SEt.ed) && this.SEt.igG) {
            return;
        }
        HFI();
    }

    public boolean JXf() {
        return this.bE;
    }

    public void ed() {
        com.bytedance.sdk.openadsdk.common.TH th;
        this.hjQ = this.SEt.DZJ.findViewById(R.id.content);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.SEt;
        boolean z3 = zAy.qQ;
        this.uBq = z3;
        if (z3 && (th = this.ms) != null) {
            this.NJ = th.pc();
        } else {
            com.bytedance.sdk.component.JEb.HFI hfi = (com.bytedance.sdk.component.JEb.HFI) zAy.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.bzE);
            this.NJ = hfi;
            if (hfi != null && hjQ.ed(this.SEt.ed)) {
                this.NJ.ys();
            } else {
                DZJ.ZAy((View) this.NJ, 8);
            }
        }
        com.bytedance.sdk.component.JEb.HFI hfi2 = (com.bytedance.sdk.component.JEb.HFI) this.SEt.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.NJ);
        this.uLe = hfi2;
        if (hfi2 != null && Ztl.qQ(this.SEt.ed) && Ztl.CjQ(this.SEt.ed)) {
            this.uLe.ys();
            this.uLe.setDisplayZoomControls(false);
        } else {
            DZJ.ZAy((View) this.uLe, 8);
        }
        com.bytedance.sdk.component.JEb.HFI hfi3 = this.NJ;
        if (hfi3 != null) {
            hfi3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (uLe.this.NJ == null || uLe.this.NJ.getViewTreeObserver() == null) {
                        return;
                    }
                    uLe.this.NJ.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = uLe.this.NJ.getMeasuredWidth();
                    int measuredHeight = uLe.this.NJ.getMeasuredHeight();
                    if (uLe.this.NJ.getVisibility() == 0) {
                        uLe.this.ZAy(measuredWidth, measuredHeight);
                    }
                }
            });
        }
        com.bytedance.sdk.component.JEb.HFI hfi4 = this.uLe;
        if (hfi4 != null) {
            hfi4.setLandingPage(true);
            this.uLe.setTag(Ztl.qQ(this.SEt.ed) ? this.par : "landingpage_endcard");
            this.uLe.setWebViewClient(new HFI.ZAy());
            this.uLe.setMaterialMeta(this.SEt.ed.mqH());
        }
    }

    public boolean pc() {
        return this.NK;
    }

    public void JXf(boolean z3) {
        ed(this.ZAy, z3);
    }

    public void pc(boolean z3) {
        if (Ztl.ed(this.SEt.ed)) {
            return;
        }
        ys(z3);
    }

    public void ys(boolean z3) {
        if (this.ZAy == null || this.SEt.DZJ.isFinishing()) {
            return;
        }
        this.SEt.zJF.ys(z3);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z3);
            this.ZAy.ZAy("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static class ZAy extends com.bytedance.sdk.openadsdk.core.ed.ZAy implements ed.ZAy {
        private final View.OnClickListener JXf;
        private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ZAy;
        private final View ed;

        public ZAy(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy, View view, View.OnClickListener onClickListener) {
            super(zAy.DZJ, zAy.ed, zAy.ys, zAy.f18437pc ? 7 : 5);
            this.ZAy = zAy;
            this.ed = view;
            this.JXf = onClickListener;
            HashMap map = new HashMap();
            map.put("close_auto_click", Boolean.TRUE);
            map.put("click_scence", 2);
            ZAy(map);
            ZAy(zAy.ycf.JXf());
            ZAy(this);
        }

        @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy, com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
        public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
            if (!this.ZAy.ed.xt()) {
                super.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
                this.ZAy.NK.e_();
            } else {
                this.JXf.onClick(view);
                this.ed.setOnTouchListener(null);
                this.ed.setOnClickListener(this.JXf);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
        public void ZAy(View view, int i7) {
            this.ed.setOnTouchListener(null);
            this.ed.setOnClickListener(this.JXf);
        }
    }

    public void ZAy() {
        if (this.lw) {
            return;
        }
        this.lw = true;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.SEt;
        this.QgL = zAy.Al;
        this.bzE = zAy.qld;
        this.GEA = zAy.bkN;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ed();
        this.qld = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    public void qQ(boolean z3) {
        this.f18441Ka = z3;
    }

    public void ZAy(String str, final com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        ZAy(str, new pc() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.12
            @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.pc
            public void ZAy(WebView webView, String str2) {
                if (uLe.this.SEt.DZJ.isFinishing()) {
                    return;
                }
                uLe.this.SEt.zJF.ed(uLe.this.YF());
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.pc
            public void ZAy(WebView webView, String str2, Bitmap bitmap) {
                if (uLe.this.Dvk || !Ztl.uLe(uLe.this.SEt.ed)) {
                    return;
                }
                uLe.this.Dvk = true;
                uLe.this.SEt.zJF.ZAy(uLe.this.SEt.HFI, uLe.this.SEt.ed, uLe.this.SEt.ed.Cxj());
                if (!Ztl.CjQ(uLe.this.SEt.ed)) {
                    uLe.this.SEt.Bc.sendEmptyMessageDelayed(600, uLe.this.SEt.zJF.JEb() * 1000);
                }
                uLe.this.SEt.zJF.cMH();
                uLe.this.SEt.NK.NJ();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.pc
            public void ZAy(WebView webView, int i7) {
                try {
                    if (!Ztl.uLe(uLe.this.SEt.ed) || !uLe.this.SEt.ed.Bkt() || uLe.this.SEt.DZJ.isFinishing()) {
                        if (!uLe.this.SEt.qQ || uLe.this.SEt.f18436Ka == null) {
                            return;
                        }
                        uLe.this.SEt.f18436Ka.ZAy(webView, i7, uLe.this.Zei);
                        return;
                    }
                    uLe.this.SEt.zJF.JXf(i7);
                } catch (Exception unused) {
                }
            }
        });
        if (Ztl.uLe(this.SEt.ed)) {
            ZAy(this.uLe);
            this.SEt.zJF.ZAy(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.13
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                    uLe.this.SEt.ycf.ed();
                    com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar2 = edVar;
                    if (edVar2 != null) {
                        edVar2.HFI();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.SEt;
        zAy.zJF.JXf(zAy.mtK);
        ZAy(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.14
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                uLe.this.SEt.ycf.ed();
                com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar2 = edVar;
                if (edVar2 != null) {
                    edVar2.HFI();
                }
            }
        });
    }

    public void ZAy(com.bytedance.sdk.openadsdk.QgL.HFI hfi, String str, final com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        if (this.NJ == null) {
            return;
        }
        HashMap map = new HashMap();
        final hjQ hjq = this.SEt.ed;
        if (Ztl.qQ(hjq)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 2);
        }
        this.CjQ = yZ();
        ms msVar = new ms(this.SEt.DZJ);
        this.ZAy = msVar;
        msVar.ZAy(this.SEt.NK);
        String strYt = hjq.yt();
        this.ZAy.ed(this.NJ).ZAy(hjq).ZAy(com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy(hjq)).JXf(hjq.dsM()).pc(hjq.ae()).ed(hjq.Cxj() ? 7 : 5).ZAy(new ed(this.NJ)).ys(strYt).ZAy(this.NJ).ed(uLe() ? "landingpage_endcard" : str).ZAy(map).ZAy(this.CjQ).ZAy(new com.bytedance.sdk.openadsdk.core.widget.ys() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.16
            @Override // com.bytedance.sdk.openadsdk.core.widget.ys
            public void ZAy() {
                if (uLe.this.OB != null) {
                    uLe.this.OB.JXf();
                }
                com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar2 = edVar;
                if (edVar2 != null) {
                    edVar2.HFI();
                }
            }
        }).ZAy(new ms.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.15
            @Override // com.bytedance.sdk.openadsdk.core.ms.ZAy
            public void ZAy() {
                uLe.this.XC();
            }
        });
        HashMap map2 = new HashMap();
        if (Ztl.CjQ(hjq)) {
            map2.put("click_scence", 2);
        }
        ms msVar2 = new ms(this.SEt.DZJ);
        this.ed = msVar2;
        msVar2.ZAy(this.SEt.NK);
        ms msVarYs = this.ed.ed(this.uLe).ZAy(hjq).ZAy(com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy(hjq)).JXf(hjq.dsM()).pc(hjq.ae()).ed(hjq.Cxj() ? 7 : 5).ZAy(new ed(this.uLe)).ZAy(this.uLe).ys(strYt);
        if (uLe()) {
            str = "landingpage_endcard";
        }
        msVarYs.ed(str).ZAy(map2).ZAy(this.CjQ).ZAy(new com.bytedance.sdk.openadsdk.core.widget.ys() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.18
            @Override // com.bytedance.sdk.openadsdk.core.widget.ys
            public void ZAy() {
                if (uLe.this.OB != null) {
                    uLe.this.OB.JXf();
                }
            }
        }).ZAy(new ms.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.17
            @Override // com.bytedance.sdk.openadsdk.core.ms.ZAy
            public void ZAy() {
                uLe.this.XC();
            }
        });
        this.ZAy.ZAy(new JXf(this.NJ));
        this.ed.ZAy(new JXf(this.uLe));
        this.ZAy.ZAy(this.SEt.OB.cMH()).ZAy(this.SEt.mtK).ZAy(hfi).ZAy(this.SEt.zJF.par()).ZAy(new com.bytedance.sdk.openadsdk.QgL.JXf() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.19
            @Override // com.bytedance.sdk.openadsdk.QgL.JXf
            public void ZAy(boolean z3, int i7, String str2) {
                if (z3) {
                    uLe ule = uLe.this;
                    ule.cMH = true;
                    if (ule.bkN) {
                        uLe.this.bkN = false;
                        uLe ule2 = uLe.this;
                        ule2.ZAy(ule2.SEt.yZ, true);
                    }
                }
                if (!hjQ.pc(hjq) || Ztl.qQ(hjq)) {
                    return;
                }
                uLe.this.ZAy(z3, i7, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.QgL.JXf
            public void ZAy() {
                uLe.this.bE = true;
                uLe.this.SEt.OB.cMH().performClick();
            }
        });
        this.ZAy.ys(this.DZJ);
        this.ed.ZAy(this.SEt.OB.cMH()).ZAy(new com.bytedance.sdk.openadsdk.QgL.JXf() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.2
            @Override // com.bytedance.sdk.openadsdk.QgL.JXf
            public void ZAy(boolean z3, int i7, String str2) {
            }

            @Override // com.bytedance.sdk.openadsdk.QgL.JXf
            public void ZAy() {
                uLe.this.bE = true;
                uLe.this.SEt.OB.cMH().performClick();
            }
        });
    }

    public void ed(boolean z3) {
        ZAy(this.ZAy, z3);
    }

    public void ed(ms msVar, boolean z3) {
        try {
            this.SEt.zJF.pc(z3);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z3 ? 1 : 0);
            msVar.ZAy("viewableChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.QgL.CjQ
    public void ed(int i7) {
        int i9 = this.nEt;
        if (i9 <= 0 && i7 > 0) {
            pc(false);
        } else if (i9 > 0 && i7 == 0) {
            pc(true);
        }
        this.nEt = i7;
    }

    public void HFI(boolean z3) {
        this.NK = true;
        JSONObject jSONObject = new JSONObject();
        hjQ hjq = this.SEt.ed;
        try {
            jSONObject.put("endcard_overlay_render_type", hjQ.JXf(hjq) ? 7 : 0);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, this.par, "use_second_endcard", jSONObject);
        this.Bc = SystemClock.elapsedRealtime();
        try {
            if (!hjQ.JXf(hjq)) {
                this.ZAy.ZAy("click_endcard_close", (JSONObject) null);
            } else if (z3) {
                this.SEt.uBq.CjQ();
                com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, this.par, "endcard_close_skip", jSONObject);
            }
        } catch (Exception unused2) {
        }
        this.SEt.th.ZAy(r5.CjQ);
    }

    public void ZAy(int i7, int i9) {
        if (this.ZAy == null || this.SEt.DZJ.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i7);
            jSONObject.put("height", i9);
            this.ZAy.ZAy("resize", jSONObject);
        } catch (Exception e2) {
            Log.e("TTAD.RFWVM", "", e2);
        }
    }

    public void ZAy(boolean z3) {
        this.JXf = z3;
    }

    private static String ZAy(String str, hjQ hjq, int i7, int i9, int i10) {
        String strConcat;
        String strConcat2;
        float fZy = hjq.zy();
        if (!TextUtils.isEmpty(str)) {
            if (i7 == 1) {
                if (str.contains("?")) {
                    strConcat2 = str.concat("&");
                } else {
                    strConcat2 = str.concat("?");
                }
                str = AbstractC3879d.m(strConcat2, "orientation=portrait");
            }
            if (str.contains("?")) {
                strConcat = str.concat("&");
            } else {
                strConcat = str.concat("?");
            }
            str = strConcat + "height=" + i9 + "&width=" + i10 + "&aspect_ratio=" + fZy;
        }
        return !Ztl.qQ(hjq) ? com.bytedance.sdk.openadsdk.utils.HFI.ZAy(str) : str;
    }

    public void ZAy(int i7) {
        DZJ.ZAy((View) this.NJ, i7);
        com.bytedance.sdk.component.JEb.HFI hfi = this.NJ;
        if (hfi != null) {
            DZJ.ZAy((View) hfi.getWebView(), i7);
        }
        hjQ hjq = this.SEt.ed;
        if (this.NJ != null && (hjq.RUe() || Ztl.qQ(hjq))) {
            this.NJ.setLandingPage(true);
            this.NJ.setTag(Ztl.qQ(hjq) ? this.par : "landingpage_endcard");
            this.NJ.setMaterialMeta(hjq.mqH());
        }
        if (i7 == 0 && Ztl.CjQ(hjq)) {
            qQ();
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.common.TH th) {
        this.ms = th;
    }

    public void ZAy(float f5) {
        DZJ.ZAy(this.NJ, f5);
    }

    public void ZAy(ms msVar, boolean z3) {
        if (this.ZAy == null || this.SEt.DZJ.isFinishing()) {
            return;
        }
        msVar.ed(z3);
    }

    private void ZAy(String str, final pc pcVar) {
        com.bytedance.sdk.component.JEb.HFI hfi;
        final hjQ hjq = this.SEt.ed;
        com.bytedance.sdk.component.JEb.HFI hfi2 = this.NJ;
        if (hfi2 == null || hfi2.getWebView() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgLEd = new com.bytedance.sdk.openadsdk.pc.QgL(hjq, this.NJ.getWebView(), new com.bytedance.sdk.openadsdk.pc.par() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.7
            @Override // com.bytedance.sdk.openadsdk.pc.par
            public void ZAy(int i7) {
                if (TextUtils.isEmpty(uLe.this.uk)) {
                    return;
                }
                JXf.ZAy.ZAy(uLe.this.yZ, uLe.this.Zv, uLe.this.iXK, uLe.this.Al - uLe.this.iXK, hjq, "landingpage_endcard", i7);
            }
        }, this.RW).ed(true);
        this.ys = qgLEd;
        this.Zei = qgLEd.ZAy;
        qgLEd.ZAy(uLe() ? "landingpage_endcard" : str);
        this.ys.ed(this.par);
        this.ys.JXf(true);
        this.NJ.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.8
            @Override // android.view.View.OnScrollChangeListener
            public void onScrollChange(View view, int i7, int i9, int i10, int i11) {
                com.bytedance.sdk.openadsdk.pc.QgL qgL = uLe.this.ys;
                if (qgL != null) {
                    qgL.ed(i9);
                }
            }
        });
        CjQ cjQ = this.SEt.zJF;
        if (cjQ != null) {
            this.ys.ZAy(cjQ.pc());
        }
        com.bytedance.sdk.openadsdk.common.pc pcVarZAy = pOH.ZAy(hjq, this.NJ, this.SEt.DZJ, this.par);
        this.gon = pcVarZAy;
        if (pcVarZAy != null) {
            if (uLe()) {
                str = "landingpage_endcard";
            }
            pcVarZAy.ZAy(str);
        }
        if (uLe()) {
            pOH.ZAy(hjq, this.NJ);
        }
        com.bytedance.sdk.openadsdk.core.widget.ZAy.ys ysVar = new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), this.ZAy, hjq.dsM(), this.gon, this.ys, hjq.RUe() || Ztl.qQ(hjq)) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.9
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                uLe.this.mtK = false;
                uLe.this.VN = true;
                if (uLe.this.SEt.ms.Vgq()) {
                    View viewCMH = uLe.this.SEt.OB.cMH();
                    if (viewCMH instanceof com.bytedance.sdk.openadsdk.core.ys.pc) {
                        ((com.bytedance.sdk.openadsdk.core.ys.pc) viewCMH).setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(uLe.this.SEt.bE, "tt_skip_btn"));
                    }
                }
                DeviceUtils.AudioInfoReceiver.ZAy(uLe.this);
                uLe.this.nEt = DeviceUtils.qQ();
                com.bytedance.sdk.openadsdk.pc.pc.ys ysVar2 = uLe.this.CjQ;
                if (ysVar2 != null) {
                    ysVar2.HFI();
                }
                uLe.this.SEt.zJF.ed(str2);
                pc pcVar2 = pcVar;
                if (pcVar2 != null) {
                    pcVar2.ZAy(webView, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
                com.bytedance.sdk.openadsdk.pc.pc.ys ysVar2 = uLe.this.CjQ;
                if (ysVar2 != null) {
                    ysVar2.ys();
                }
                pc pcVar2 = pcVar;
                if (pcVar2 != null) {
                    pcVar2.ZAy(webView, str2, bitmap);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i7, String str2, String str3) {
                super.onReceivedError(webView, i7, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                uLe.this.SEt.zJF.ZAy(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                if (webResourceRequest.getUrl() != null) {
                    Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                }
                if (webResourceRequest.isForMainFrame()) {
                    uLe.this.blP.set(false);
                    uLe.this.mtK = false;
                    uLe.this.HFI = webResourceResponse.getStatusCode();
                    uLe.this.qQ = "onReceivedHttpError";
                }
                if (uLe.this.CjQ != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Module.ResponseKey.Code, webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        uLe.this.CjQ.ZAy(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                if (Ztl.qQ(hjq)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    WebResourceResponse webResourceResponseZAy = com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(hjq.JA().TH(), Ztl.TH(hjq), str2);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (uLe.this.CjQ != null) {
                        JEb.ZAy ZAy2 = com.bytedance.sdk.component.adexpress.pc.JEb.ZAy(str2);
                        int i7 = webResourceResponseZAy != null ? 1 : 2;
                        if (ZAy2 == JEb.ZAy.HTML) {
                            uLe.this.CjQ.ZAy(str2, jCurrentTimeMillis, jCurrentTimeMillis2, i7);
                        } else if (ZAy2 == JEb.ZAy.JS) {
                            uLe.this.CjQ.ed(str2, jCurrentTimeMillis, jCurrentTimeMillis2, i7);
                        }
                    }
                    return webResourceResponseZAy != null ? webResourceResponseZAy : super.shouldInterceptRequest(webView, str2);
                }
                try {
                    if (TextUtils.isEmpty(uLe.this.uk)) {
                        return super.shouldInterceptRequest(webView, str2);
                    }
                    uLe.TH(uLe.this);
                    WebResourceResponseModel webResourceResponseModelZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(uLe.this.Dh, uLe.this.uk, str2);
                    if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getWebResourceResponse() != null) {
                        uLe.GEA(uLe.this);
                        return webResourceResponseModelZAy.getWebResourceResponse();
                    }
                    if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getMsg() == 2) {
                        uLe.NJ(uLe.this);
                    }
                    return super.shouldInterceptRequest(webView, str2);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.ZAy("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                    return super.shouldInterceptRequest(webView, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                }
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !uLe.this.ZAy(webResourceRequest.getUrl().toString())) {
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                        uLe.this.SEt.zJF.ZAy(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                    }
                    if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                        uLe.this.blP.set(false);
                        uLe.this.mtK = false;
                    }
                    if (uLe.this.CjQ != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (webResourceError != null) {
                                jSONObject.put(Module.ResponseKey.Code, webResourceError.getErrorCode());
                                jSONObject.put("msg", webResourceError.getDescription());
                            }
                            uLe.this.CjQ.ZAy(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceError != null) {
                        uLe.this.HFI = webResourceError.getErrorCode();
                        uLe.this.qQ = String.valueOf(webResourceError.getDescription());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.ZAy("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }
        };
        this.OB = ysVar;
        this.NJ.setWebViewClient(ysVar);
        this.OB.ZAy(hjq);
        this.OB.ZAy(this.TH ? "rewarded_video" : "fullscreen_interstitial_ad");
        if (hjq.RUe() && (hfi = this.NJ) != null && hfi.getWebView() != null) {
            this.NJ.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.10
                private final int JXf = com.bytedance.sdk.openadsdk.core.uLe.ed();

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int i7;
                    com.bytedance.sdk.openadsdk.pc.QgL qgL = uLe.this.ys;
                    if (qgL != null) {
                        qgL.ZAy(motionEvent);
                    }
                    if (uLe.this.gon != null) {
                        uLe.this.gon.ZAy(motionEvent);
                    }
                    try {
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked != 0) {
                            int i9 = 3;
                            if (actionMasked == 1) {
                                i7 = i9;
                            } else if (actionMasked != 2) {
                                i9 = actionMasked != 3 ? -1 : 4;
                                i7 = i9;
                            } else {
                                float rawX = motionEvent.getRawX();
                                float rawY = motionEvent.getRawY();
                                if (Math.abs(rawX - uLe.this.zJF) >= this.JXf || Math.abs(rawY - uLe.this.Vgq) >= this.JXf) {
                                    uLe.this.lU = false;
                                }
                                uLe.this.RMZ += Math.abs(motionEvent.getX() - uLe.this.zJF);
                                uLe.this.gp += Math.abs(motionEvent.getY() - uLe.this.Vgq);
                                int i10 = (System.currentTimeMillis() - uLe.this.uH <= 200 || (uLe.this.RMZ <= 8.0f && uLe.this.gp <= 8.0f)) ? 2 : 1;
                                if (uLe.this.uBq) {
                                    if (rawY - uLe.this.Vgq > 8.0f) {
                                        uLe.this.ms.ZAy();
                                    }
                                    if (rawY - uLe.this.Vgq < -8.0f) {
                                        uLe.this.ms.ed();
                                    }
                                }
                                i7 = i10;
                            }
                        } else {
                            uLe.this.lU = true;
                            uLe.this.Ztl = new SparseArray();
                            uLe.this.zJF = motionEvent.getRawX();
                            uLe.this.Vgq = motionEvent.getRawY();
                            uLe.this.uH = System.currentTimeMillis();
                            try {
                                long landingPageClickBegin = uLe.this.NJ.getLandingPageClickBegin();
                                if (landingPageClickBegin > 0 && landingPageClickBegin < uLe.this.uH) {
                                    uLe.this.uH = landingPageClickBegin;
                                    uLe.this.NJ.setLandingPageClickBegin(-1L);
                                }
                            } catch (Exception unused) {
                            }
                            uLe.this.RMZ = -1.0f;
                            uLe.this.gp = -1.0f;
                            i7 = 0;
                        }
                        uLe.this.Ztl.put(motionEvent.getActionMasked(), new JXf.ZAy(i7, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
                        if (motionEvent.getAction() != 1 || view.getVisibility() != 0 || Float.valueOf(view.getAlpha()).intValue() != 1) {
                            return false;
                        }
                        if ((uLe.this.YF && !VN.CjQ(hjq)) || !uLe.this.lU) {
                            return false;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("down_x", uLe.this.zJF);
                        jSONObject.put("down_y", uLe.this.Vgq);
                        jSONObject.put("down_time", uLe.this.uH);
                        jSONObject.put("up_x", motionEvent.getRawX());
                        jSONObject.put("up_y", motionEvent.getRawY());
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            long landingPageClickEnd = uLe.this.NJ.getLandingPageClickEnd();
                            if (landingPageClickEnd > 0 && landingPageClickEnd < jCurrentTimeMillis) {
                                try {
                                    uLe.this.NJ.setLandingPageClickEnd(-1L);
                                } catch (Exception unused2) {
                                }
                                jCurrentTimeMillis = landingPageClickEnd;
                            }
                        } catch (Exception unused3) {
                        }
                        jSONObject.put("up_time", jCurrentTimeMillis);
                        int[] iArr = new int[2];
                        if (uLe.this.uBq) {
                            uLe ule = uLe.this;
                            ule.ycf = ule.SEt.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.th);
                        } else {
                            uLe ule2 = uLe.this;
                            ule2.ycf = ule2.SEt.pOH.findViewById(520093713);
                        }
                        if (uLe.this.ycf != null) {
                            uLe.this.ycf.getLocationOnScreen(iArr);
                            jSONObject.put("button_x", iArr[0]);
                            jSONObject.put("button_y", iArr[1]);
                            jSONObject.put("button_width", uLe.this.ycf.getWidth());
                            jSONObject.put("button_height", uLe.this.ycf.getHeight());
                        }
                        if (uLe.this.hjQ != null) {
                            int[] iArr2 = new int[2];
                            uLe.this.hjQ.getLocationOnScreen(iArr2);
                            jSONObject.put("ad_x", iArr2[0]);
                            jSONObject.put("ad_y", iArr2[1]);
                            jSONObject.put("width", uLe.this.hjQ.getWidth());
                            jSONObject.put("height", uLe.this.hjQ.getHeight());
                        }
                        jSONObject.put("toolType", motionEvent.getToolType(0));
                        jSONObject.put("deviceId", motionEvent.getDeviceId());
                        jSONObject.put("source", motionEvent.getSource());
                        jSONObject.put("ft", com.bytedance.sdk.openadsdk.core.model.QgL.ZAy(uLe.this.Ztl, com.bytedance.sdk.openadsdk.core.JEb.ed().ZAy() ? 1 : 2));
                        jSONObject.put("user_behavior_type", uLe.this.lU ? 1 : 2);
                        jSONObject.put("click_scence", 2);
                        if (uLe.this.OB != null) {
                            uLe.this.OB.ZAy(jSONObject);
                        }
                        if (uLe.this.YF || VN.qQ(hjq)) {
                            return false;
                        }
                        if (uLe.this.TH) {
                            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, "rewarded_video", CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
                        } else {
                            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, "fullscreen_interstitial_ad", CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
                        }
                        uLe.this.YF = true;
                        return false;
                    } catch (Throwable th) {
                        Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th);
                        return false;
                    }
                }
            });
        }
        com.bytedance.sdk.component.JEb.HFI hfi3 = this.NJ;
        if (hfi3 != null) {
            hfi3.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.ZAy, this.ys, this.gon) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.uLe.11
                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i7) {
                    super.onProgressChanged(webView, i7);
                    pc pcVar2 = pcVar;
                    if (pcVar2 != null) {
                        pcVar2.ZAy(webView, i7);
                    }
                }
            });
        }
        ZAy(this.NJ);
        this.NJ.setLayerType(1, null);
        this.NJ.setBackgroundColor(-1);
        this.NJ.setDisplayZoomControls(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.SEt.ed.RUe() && str.endsWith(".mp4");
    }

    public void ZAy(DownloadListener downloadListener) {
        com.bytedance.sdk.component.JEb.HFI hfi = this.NJ;
        if (hfi == null || downloadListener == null) {
            return;
        }
        hfi.setDownloadListener(downloadListener);
    }

    public void ZAy(com.bytedance.sdk.component.JEb.HFI hfi) {
        if (hfi == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(this.SEt.DZJ).ZAy(false).ed(false).ZAy(hfi.getWebView());
        hfi.setUserAgentString(blP.ZAy(hfi.getWebView(), 7502));
        hfi.setMixedContentMode(0);
    }

    public void ZAy(boolean z3, boolean z7) {
        ZAy(this.ZAy, z3, z7);
    }

    public void ZAy(ms msVar, boolean z3, boolean z7) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z3);
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, z7);
            com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.SEt.Yh;
            if (cjQ != null) {
                jSONObject.put("multi_ads_show", cjQ.pOH().qQ());
            }
            msVar.ZAy("endcard_control_event", jSONObject);
            if (z7) {
                if (this.VN) {
                    return;
                }
                this.bkN = true;
                return;
            }
            this.bkN = false;
        } catch (Exception unused) {
        }
    }

    public void ZAy(boolean z3, int i7, String str) {
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.CjQ;
        if (ysVar == null) {
            return;
        }
        if (z3) {
            ysVar.ed();
        } else {
            ysVar.ZAy(i7, str);
        }
    }
}
