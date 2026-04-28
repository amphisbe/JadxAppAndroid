package com.bytedance.sdk.openadsdk.VN.ZAy;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.VN.CjQ;
import com.bytedance.sdk.openadsdk.VN.qQ;
import com.bytedance.sdk.openadsdk.VN.ys;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.widget.JEb;
import com.bytedance.sdk.openadsdk.core.widget.cMH;
import com.bytedance.sdk.openadsdk.pc.YF;
import com.bytedance.sdk.openadsdk.utils.blP;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private String CjQ;
    private AtomicBoolean GEA;
    private cMH HFI;
    private final String JEb;
    private final hjQ JXf;
    private AtomicBoolean NJ;
    private boolean QgL;
    private volatile boolean TH;
    private boolean VN;
    private com.bytedance.sdk.openadsdk.core.ed.ZAy YF;
    protected HFI ZAy;
    private InterfaceC0098ZAy blP;
    private volatile boolean bzE;
    private CjQ cMH;
    private final Context ed;
    private com.bytedance.sdk.openadsdk.QgL.HFI par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final int f18333pc;
    private ms qQ;
    private JEb uLe;
    private final FrameLayout ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.VN.ZAy.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0098ZAy {
        void ZAy();
    }

    public ZAy(Context context, hjQ hjq, int i7, boolean z3, FrameLayout frameLayout) {
        this(context, hjq, i7, z3, frameLayout, false);
    }

    public ZAy(Context context, hjQ hjq, int i7, boolean z3, FrameLayout frameLayout, boolean z7) {
        this.QgL = true;
        this.GEA = new AtomicBoolean(false);
        this.NJ = new AtomicBoolean(false);
        this.ed = context;
        this.JXf = hjq;
        this.f18333pc = i7;
        String strJXf = pOH.JXf(hjq.qzz().getDurationSlotType());
        this.CjQ = strJXf;
        int iZAy = pOH.ZAy(strJXf);
        this.VN = z7;
        if (z7) {
            this.CjQ = pOH.ed(iZAy);
        }
        this.JEb = Ztl.TH(hjq);
        this.ys = frameLayout;
        ZAy(frameLayout);
        ZAy(iZAy);
        JXf(z3);
        qQ();
    }

    private void JXf(boolean z3) {
        uLe uleEd;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BidResponsedEx.KEY_CID, this.JXf.dsM());
            jSONObject.put("log_extra", this.JXf.ae());
        } catch (Throwable unused) {
        }
        if (com.bytedance.sdk.openadsdk.core.JEb.ed().uLe()) {
            qQ.ZAy(new qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.ZAy.1
            });
        }
        CjQ cjQZAy = CjQ.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), this.ZAy.getWebView(), new com.bytedance.sdk.openadsdk.VN.JXf() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.ZAy.2
            @Override // com.bytedance.sdk.openadsdk.VN.JXf
            public void ZAy(String str, JSONObject jSONObject2) {
                if (ZAy.this.qQ != null) {
                    ZAy.this.qQ.ZAy(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.VN.ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.ZAy.3
            @Override // com.bytedance.sdk.openadsdk.VN.ZAy
            public void JXf() {
                if (ZAy.this.qQ.bzE() != null) {
                    ZAy.this.qQ.bzE().ZAy(true);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.VN.ZAy
            public com.bytedance.sdk.openadsdk.VN.pc ZAy() {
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

            @Override // com.bytedance.sdk.openadsdk.VN.ZAy
            public void ed() {
                ZAy.this.qQ.JXf(true);
                if (ZAy.this.par != null) {
                    ZAy.this.par.ZAy();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.VN.ZAy
            public void ZAy(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_new_playable", 1);
                    if (ZAy.this.JXf.tIT()) {
                        jSONObject3.put("is_pre_render", 1);
                    }
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                } catch (JSONException e2) {
                    VN.JXf("PlayableManager", e2.getMessage());
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ed(ZAy.this.JXf, ZAy.this.CjQ, "playable_track", jSONObject2);
            }

            @Override // com.bytedance.sdk.openadsdk.VN.ZAy
            public void ZAy(int i7, String str) {
                ZAy.this.QgL = false;
                if (i7 == 2 || i7 == 3 || i7 == 4) {
                    ZAy.this.ZAy(2, i7);
                } else if (i7 == 5) {
                    ZAy.this.ZAy(3, i7);
                } else {
                    ZAy.this.ZAy(1, 0);
                }
            }
        });
        this.cMH = cjQZAy;
        cjQZAy.qQ(this.JEb).ys(com.bytedance.sdk.openadsdk.common.ed.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).ed(com.bytedance.sdk.openadsdk.common.ed.ys()).ZAy(com.bytedance.sdk.openadsdk.common.ed.ZAy()).pc(com.bytedance.sdk.openadsdk.common.ed.pc()).JXf(jSONObject).JXf(Ztl.par(this.JXf)).pc(true).ZAy(z3).JXf(false).ZAy(Ztl.blP(this.JXf)).ed(Ztl.blP(this.JXf)).ZAy("sdkEdition", com.bytedance.sdk.openadsdk.common.ed.JXf()).ys(Ztl.HFI(this.JXf)).HFI(this.CjQ);
        this.cMH.ZAy(ys.ed(this.ed));
        Set<String> setPar = this.cMH.par();
        final WeakReference weakReference = new WeakReference(this.cMH);
        for (String str : setPar) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (uleEd = this.qQ.ed()) != null) {
                uleEd.ZAy(str, new com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.ZAy.4
                    @Override // com.bytedance.sdk.component.ZAy.ys
                    public JSONObject ZAy(JSONObject jSONObject2, com.bytedance.sdk.component.ZAy.HFI hfi) {
                        try {
                            CjQ cjQ = (CjQ) weakReference.get();
                            if (cjQ == null) {
                                return null;
                            }
                            return cjQ.pc(ZAy(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    private void qQ() {
        this.ZAy.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), this.qQ, this.JXf.dsM(), null, true) { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.ZAy.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (ZAy.this.cMH != null) {
                    ZAy.this.cMH.JEb(str);
                }
                if (ZAy.this.QgL) {
                    ZAy.this.ZAy(0, 0);
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), ZAy.this.JXf, ZAy.this.CjQ, "py_loading_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i7, String str, String str2) {
                super.onReceivedError(webView, i7, str, str2);
                ZAy.this.QgL = false;
                if (ZAy.this.cMH != null) {
                    ZAy.this.cMH.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(ZAy.this.JXf));
                    ZAy.this.cMH.ZAy(i7, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    ZAy.this.QgL = false;
                    if (ZAy.this.cMH != null) {
                        ZAy.this.cMH.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(ZAy.this.JXf));
                        ZAy.this.cMH.ZAy(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (ZAy.this.JXf.JA() != null && !TextUtils.isEmpty(ZAy.this.JXf.JA().TH())) {
                        if (ZAy.this.cMH != null) {
                            ZAy.this.cMH.cMH(str);
                        }
                        String strTH = Ztl.TH(ZAy.this.JXf);
                        WebResourceResponse webResourceResponseZAy = com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(ZAy.this.JXf.JA().TH(), strTH, str);
                        if (webResourceResponseZAy == null) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        if (ZAy.this.cMH != null) {
                            ZAy.this.cMH.par(str);
                        }
                        return webResourceResponseZAy;
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    ZAy.this.QgL = false;
                    if (ZAy.this.cMH == null || webResourceError == null) {
                        return;
                    }
                    ZAy.this.cMH.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(ZAy.this.JXf));
                    ZAy.this.cMH.ZAy(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                }
            }
        });
        this.ZAy.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.qQ) { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.ZAy.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i7) {
                super.onProgressChanged(webView, i7);
                if (ZAy.this.HFI == null || ZAy.this.HFI.getVisibility() != 0) {
                    return;
                }
                ZAy.this.HFI.setProgress(i7);
            }
        });
        com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(this.ed).ZAy(false).ed(false).ZAy(this.ZAy.getWebView());
        HFI hfi = this.ZAy;
        hfi.setUserAgentString(blP.ZAy(hfi.getWebView(), 7502));
        this.ZAy.setMixedContentMode(0);
    }

    public boolean HFI() {
        ms msVar = this.qQ;
        if (msVar != null) {
            return msVar.HFI();
        }
        return false;
    }

    public void ed() {
        if (!this.GEA.get() || this.cMH == null) {
            return;
        }
        VN.ZAy("PlayableManager", "onResume() called");
        this.cMH.JXf(true);
    }

    public void pc() {
        CjQ cjQ = this.cMH;
        if (cjQ != null) {
            cjQ.Dvk();
        }
        HFI hfi = this.ZAy;
        if (hfi != null) {
            hfi.NJ();
        }
        ms msVar = this.qQ;
        if (msVar != null) {
            msVar.QgL();
        }
        this.ZAy = null;
    }

    public boolean ys() {
        return this.TH;
    }

    private void ZAy(FrameLayout frameLayout) {
        HFI hfi = new HFI(this.ed);
        this.ZAy = hfi;
        hfi.ys();
        this.ZAy.setLayerType(2, null);
        this.ZAy.setVisibility(4);
        this.ZAy.setBackgroundColor(-16777216);
        this.ZAy.setEnabled(true);
        this.ZAy.setTag(this.CjQ);
        this.ZAy.setMaterialMeta(this.JXf.mqH());
        this.ZAy.setLandingPage(true);
        frameLayout.addView(this.ZAy, new FrameLayout.LayoutParams(-1, -1));
        JEb jEb = new JEb(this.ed);
        this.uLe = jEb;
        jEb.ZAy(this.JXf, this.CjQ, this.YF, this.VN);
        frameLayout.addView(this.uLe, new FrameLayout.LayoutParams(-1, -1));
        if (this.JXf.Bkt()) {
            cMH cmh = new cMH(this.ed);
            this.HFI = cmh;
            cmh.ed();
            frameLayout.addView(this.HFI, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void ed(boolean z3) {
        CjQ cjQ = this.cMH;
        if (cjQ != null) {
            cjQ.ys(z3);
        }
    }

    private void ZAy(int i7) {
        HashMap map = new HashMap();
        map.put("click_scence", 3);
        this.qQ = new ms(this.ed);
        this.qQ.ed(this.ZAy).ZAy(this.JXf).ZAy(com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy(this.JXf)).JXf(this.JXf.dsM()).pc(this.JXf.ae()).ed(i7).ys(this.JXf.yt()).ZAy(this.ZAy).ed(this.CjQ).ZAy(map).ZAy(new YF(3, this.CjQ, this.JXf));
    }

    public void JXf() {
        if (!this.GEA.get() || this.cMH == null) {
            return;
        }
        VN.ZAy("PlayableManager", "onPause() called");
        this.cMH.JXf(false);
    }

    public void ZAy(boolean z3, com.bytedance.sdk.openadsdk.QgL.HFI hfi) {
        this.par = hfi;
        this.cMH.ed(z3);
        com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ed(this.JXf);
        this.ZAy.a_(this.JEb);
        CjQ cjQ = this.cMH;
        if (cjQ != null) {
            cjQ.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(this.JXf));
            this.cMH.CjQ(this.JEb);
        }
    }

    public void ZAy() {
        boolean z3;
        cMH cmh;
        if (this.GEA.getAndSet(true)) {
            return;
        }
        FrameLayout frameLayout = this.ys;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        VN.ZAy("PlayableManager", "showPlayable() called with: hasLoading = [false], loadingViewIsHide = [" + this.bzE + "]");
        if (!this.bzE && (cmh = this.HFI) != null) {
            cmh.ed(this.JXf, this.f18333pc);
            CjQ cjQ = this.cMH;
            if (cjQ != null) {
                cjQ.RMZ();
            }
            z3 = true;
        } else {
            this.cMH.JXf(true);
            ms msVar = this.qQ;
            if (msVar != null && msVar.bzE() != null) {
                this.qQ.bzE().qQ();
            }
            z3 = false;
        }
        if (this.cMH != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("webview_state", this.cMH.DZJ());
                jSONObject2.put("has_loading", z3);
                jSONObject2.put("is_new_playable", 1);
                jSONObject.put("pag_json_data", jSONObject2.toString());
                jSONObject.put("playable_event", "start_show_plb");
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ed(this.JXf, this.CjQ, "playable_track", jSONObject);
            this.cMH.HFI(com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(this.JXf));
        }
        this.ZAy.setVisibility(0);
    }

    public void ZAy(final int i7, final int i9) {
        CjQ cjQ;
        InterfaceC0098ZAy interfaceC0098ZAy;
        if (this.bzE) {
            return;
        }
        this.bzE = true;
        VN.ZAy("PlayableManager", AbstractC4549a.f("onHidePlayableLoading() called with: hideReason = [", i7, "], errorDetail = [", i9, "]"));
        if (i7 == 2) {
            this.TH = true;
            this.cMH.ZAy(3);
        } else if (i7 == 1) {
            this.TH = true;
            this.cMH.ZAy(2);
        } else if (i7 == 3) {
            this.TH = true;
            this.cMH.ZAy(4);
        } else if (i7 == 0) {
            this.cMH.ZAy(1);
        }
        if (this.TH && (interfaceC0098ZAy = this.blP) != null) {
            interfaceC0098ZAy.ZAy();
        }
        if (this.GEA.get() && (cjQ = this.cMH) != null) {
            cjQ.JXf(true);
        }
        ms msVar = this.qQ;
        if (msVar != null && msVar.bzE() != null) {
            this.qQ.bzE().qQ();
        }
        cMH cmh = this.HFI;
        if (cmh != null) {
            cmh.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.ZAy.7
                @Override // java.lang.Runnable
                public void run() {
                    if (ZAy.this.TH) {
                        ZAy.this.uLe.setVisibility(0);
                        ZAy.this.ZAy(true);
                    }
                    ZAy.this.HFI.JXf();
                    if (ZAy.this.GEA.get()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("remove_loading_page_type", i7);
                            jSONObject2.put("remove_loading_page_reason", i9);
                            jSONObject2.put("playable_url", ZAy.this.JEb);
                            jSONObject2.put("duration", ZAy.this.HFI.getDisplayDuration());
                            jSONObject2.put("is_new_playable", 1);
                            jSONObject.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("playable_event", "remove_loading_page");
                        } catch (Throwable unused) {
                        }
                        com.bytedance.sdk.openadsdk.pc.JXf.ed(ZAy.this.JXf, ZAy.this.CjQ, "playable_track", jSONObject);
                    }
                }
            });
        }
    }

    public void ZAy(boolean z3) {
        CjQ cjQ = this.cMH;
        if (cjQ != null) {
            cjQ.ZAy(z3);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ZAy zAy) {
        this.YF = zAy;
        cMH cmh = this.HFI;
        if (cmh != null && cmh.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.ys.CjQ downloadButton = this.HFI.getDownloadButton();
            downloadButton.setOnClickListener(zAy);
            downloadButton.setOnTouchListener(zAy);
        }
        JEb jEb = this.uLe;
        if (jEb != null) {
            jEb.setClickListener(zAy);
        }
    }

    public void ZAy(InterfaceC0098ZAy interfaceC0098ZAy) {
        this.blP = interfaceC0098ZAy;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        ms msVar = this.qQ;
        if (msVar != null) {
            msVar.ZAy(edVar);
        }
    }
}
