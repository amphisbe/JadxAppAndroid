package com.bytedance.sdk.openadsdk.core.CjQ;

import Z1.a;
import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.SEt;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ycf extends com.bytedance.sdk.component.adexpress.ys.ZAy {
    private Context CjQ;
    private final Map<String, com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI> GEA;
    private String JEb;
    private ms NJ;
    private com.bytedance.sdk.openadsdk.pc.pc.ys QgL;
    private String TH;
    private cMH VN;
    private hjQ.ZAy YF;
    private volatile int blP;
    private com.bytedance.sdk.openadsdk.pc.QgL bzE;
    private com.bytedance.sdk.openadsdk.core.model.hjQ cMH;
    private final Runnable lw;
    private final com.bytedance.sdk.component.CjQ.CjQ nZD;
    private JSONObject par;
    com.bytedance.sdk.openadsdk.utils.ZAy qQ;
    private com.bytedance.sdk.component.adexpress.ed.qQ uLe;

    public ycf(Context context, com.bytedance.sdk.component.adexpress.ed.TH th, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.openadsdk.pc.pc.ys ysVar, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        super(context, th, themeStatusBroadcastReceiver);
        this.GEA = a.s();
        this.blP = 0;
        this.nZD = new com.bytedance.sdk.component.CjQ.CjQ("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ycf.1
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.ys.ZAy) ycf.this).HFI.get()) {
                    return;
                }
                ycf ycfVar = ycf.this;
                ycfVar.par = ycfVar.par().JXf();
                ycf ycfVar2 = ycf.this;
                ycfVar2.ZAy(ycfVar2.par);
                if (ycf.this.blP == 0) {
                    ycf.this.uLe();
                }
                com.bytedance.sdk.openadsdk.core.bzE.JXf().post(ycf.this.lw);
            }
        };
        this.lw = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ycf.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.ys.ZAy) ycf.this).HFI.get() || ycf.this.uLe == null) {
                    return;
                }
                ycf.this.QgL();
                ycf ycfVar = ycf.this;
                ycf.super.ZAy(ycfVar.uLe);
            }
        };
        if (this.f18231pc == null) {
            return;
        }
        this.CjQ = context;
        this.JEb = th.pc();
        this.cMH = hjq;
        this.QgL = ysVar;
        themeStatusBroadcastReceiver.ZAy(this);
        uLe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YF() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.f18231pc;
        if (hfi == null || hfi.getWebView() == null || this.blP == 2) {
            return;
        }
        this.TH = ZAy(this.cMH);
        this.f18231pc.setDisplayZoomControls(false);
        ZAy(SEt.ZAy(this.TH));
        TH();
        ms msVar = new ms(this.CjQ);
        this.NJ = msVar;
        msVar.pc(true);
        bzE();
        this.blP = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uLe() {
        if (this.f18231pc.getWebView() == null || !Dvk.HFI()) {
            this.blP = 1;
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ycf.3
                @Override // java.lang.Runnable
                public void run() {
                    ycf.this.YF();
                }
            });
        } else {
            YF();
        }
        if (!bzE.ed(this.cMH) || this.ed) {
            return;
        }
        bzE.ZAy(this.cMH);
    }

    public cMH GEA() {
        return this.VN;
    }

    public ms NJ() {
        return this.NJ;
    }

    public void QgL() {
        ms msVar;
        com.bytedance.sdk.component.JEb.HFI hfi = this.f18231pc;
        if (hfi == null || hfi.getWebView() == null || (msVar = this.NJ) == null) {
            return;
        }
        msVar.ed(this.f18231pc).ZAy(this.cMH).JXf(this.cMH.dsM()).pc(this.cMH.ae()).ed(pOH.ZAy(this.JEb)).ys(this.cMH.yt()).ZAy(this).ZAy(this.par).ZAy(this.f18231pc).ZAy(this.QgL);
    }

    public void TH() {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.cMH;
        if (hjq == null || hjq.Tw() == null) {
            return;
        }
        this.YF = this.cMH.Tw();
    }

    public void bzE() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.f18231pc;
        if (hfi == null || hfi.getWebView() == null) {
            return;
        }
        this.f18231pc.setBackgroundColor(0);
        this.f18231pc.setBackgroundResource(R.color.transparent);
        ZAy(this.f18231pc);
        if (ZAy() != null) {
            this.bzE = new com.bytedance.sdk.openadsdk.pc.QgL(this.cMH, ZAy().getWebView()).ed(false);
        }
        this.bzE.ZAy(this.QgL);
        cMH cmh = new cMH(this.CjQ, this.NJ, this.cMH, this.bzE, par());
        this.VN = cmh;
        this.f18231pc.setWebViewClient(cmh);
        this.f18231pc.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.NJ, this.bzE));
        com.bytedance.sdk.component.adexpress.ys.ys.ZAy().ZAy(this.f18231pc, this.NJ);
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy
    public void cMH() {
        super.cMH();
        com.bytedance.sdk.openadsdk.utils.ZAy zAy = this.qQ;
        if (zAy != null) {
            zAy.ed(this);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.ZAy
    public void onThemeChanged(int i7) {
        if (this.NJ == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, i7);
        } catch (JSONException unused) {
        }
        this.NJ.ZAy("themeChange", jSONObject);
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy
    public void CjQ() {
        super.CjQ();
        if (this.NJ == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.NJ.ZAy("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy
    public void HFI() {
        if (ZAy() == null) {
            return;
        }
        try {
            ZAy().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy
    public void JEb() {
        super.JEb();
        com.bytedance.sdk.openadsdk.utils.ZAy zAyYs = com.bytedance.sdk.openadsdk.core.GEA.ZAy().ys();
        this.qQ = zAyYs;
        zAyYs.ZAy(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy, com.bytedance.sdk.component.adexpress.ed.pc
    public int JXf() {
        return this.cMH.ju();
    }

    public void ed(int i7) {
        if (this.NJ == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("zoom_type", i7);
            this.NJ.ZAy("expressAdViewWillZoom", jSONObject);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.WebViewRender", e2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy
    public void pc() {
        if (this.HFI.get()) {
            return;
        }
        super.pc();
        ms msVar = this.NJ;
        if (msVar != null) {
            msVar.JXf();
            this.NJ.QgL();
            this.NJ = null;
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.bzE;
        if (qgL != null) {
            qgL.pc(false);
        }
        com.bytedance.sdk.openadsdk.core.bzE.JXf().removeCallbacks(this.lw);
        this.GEA.clear();
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy
    public void qQ() {
        ms msVar = this.NJ;
        if (msVar == null) {
            return;
        }
        msVar.ZAy("expressWebviewRecycle", (JSONObject) null);
    }

    public static String ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        return com.bytedance.sdk.component.adexpress.ZAy.ed.ed.pc((hjq == null || !hjq.nsT()) ? null : "v3");
    }

    private void ed(boolean z3) {
        if (this.NJ == null || this.f18231pc == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z3);
            this.NJ.ZAy("expressAdShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy, com.bytedance.sdk.component.adexpress.ed.pc
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.qQ qQVar) {
        this.uLe = qQVar;
        Dvk.ed(this.nZD);
    }

    private void ZAy(com.bytedance.sdk.component.JEb.HFI hfi) {
        if (hfi == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(this.CjQ).ZAy(false).ZAy(hfi.getWebView());
            hfi.setVerticalScrollBarEnabled(false);
            hfi.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(hfi);
            hfi.bzE();
            hfi.setUserAgentString(com.bytedance.sdk.openadsdk.utils.blP.ZAy(hfi.getWebView(), 7502));
            hfi.setMixedContentMode(0);
            hfi.setJavaScriptEnabled(true);
            hfi.setJavaScriptCanOpenWindowsAutomatically(true);
            hfi.setDomStorageEnabled(true);
            hfi.setDatabaseEnabled(true);
            hfi.setAllowFileAccess(false);
            hfi.setSupportZoom(true);
            hfi.setBuiltInZoomControls(true);
            hfi.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            hfi.setUseWideViewPort(true);
            hfi.setCacheMode(-1);
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.WebViewRender", e2.toString());
        }
    }

    public static boolean ed(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy
    public com.bytedance.sdk.component.JEb.HFI ZAy() {
        return this.f18231pc;
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy
    public void ZAy(int i7) {
        if (i7 == this.ys) {
            return;
        }
        this.ys = i7;
        ed(i7 == 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ZAy, com.bytedance.sdk.component.adexpress.ed.par
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.bzE bze) {
        super.ZAy(bze);
        if (this.JXf) {
            com.bytedance.sdk.component.utils.JEb.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ycf.4
                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = ((com.bytedance.sdk.component.adexpress.ys.ZAy) ycf.this).f18231pc.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        ms msVar = this.NJ;
        if (msVar != null) {
            msVar.ZAy(edVar);
        }
    }
}
