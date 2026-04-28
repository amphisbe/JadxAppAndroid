package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.openadsdk.core.CjQ.JXf;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys extends com.bytedance.sdk.component.JEb.HFI implements JXf.InterfaceC0108JXf {
    private hjQ CjQ;
    private int GEA;
    AtomicBoolean HFI;
    private JXf JEb;
    private long NJ;
    private int QgL;
    private List<String> TH;
    private ed bzE;
    private com.bytedance.sdk.openadsdk.core.model.hjQ cMH;
    private String par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected boolean f18476pc;
    AtomicBoolean qQ;
    protected boolean ys;

    public static class ZAy extends HFI.ZAy {
        public static final Set<String> ZAy = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ys.ZAy.1
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(".jpg");
                add(".webp");
            }
        };
        JXf.InterfaceC0108JXf ed;

        public ZAy(JXf.InterfaceC0108JXf interfaceC0108JXf) {
            this.ed = interfaceC0108JXf;
        }

        private void ZAy(String str) {
            int iLastIndexOf;
            JXf.InterfaceC0108JXf interfaceC0108JXf;
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(".")) > 0) {
                if (!ZAy.contains(str.substring(iLastIndexOf).toLowerCase()) || (interfaceC0108JXf = this.ed) == null) {
                    return;
                }
                interfaceC0108JXf.ed(str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            JXf.InterfaceC0108JXf interfaceC0108JXf = this.ed;
            if (interfaceC0108JXf != null) {
                interfaceC0108JXf.ZAy();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i7, String str, String str2) {
            super.onReceivedError(webView, i7, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest == null || webResourceResponse == null || webResourceRequest.getUrl() == null) {
                return;
            }
            if (webResourceRequest.isForMainFrame()) {
                ZAy(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
            }
            ZAy(webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.ed.ZAy(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return;
            }
            ZAy(webResourceRequest.getUrl().toString());
        }

        private void ZAy(String str, int i7, String str2) {
            JXf.InterfaceC0108JXf interfaceC0108JXf = this.ed;
            if (interfaceC0108JXf != null) {
                interfaceC0108JXf.ZAy(106, i7);
            }
        }
    }

    public interface ed {
        View ZAy();

        void ZAy(int i7, int i9);

        void ZAy(View view, int i7);

        View ed();

        void k_();
    }

    public ys(Context context) {
        super(context);
        this.f18476pc = false;
        this.ys = false;
        this.HFI = new AtomicBoolean(false);
        this.qQ = new AtomicBoolean(false);
        this.QgL = 0;
    }

    private void nZD() {
        if (this.TH == null) {
            com.bytedance.sdk.openadsdk.pc.JXf.ed(this.cMH, this.par, "dsp_html_success_url", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("dsp_html_error_url") { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ys.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (ys.this.TH != null && ys.this.qQ.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            Iterator it = ys.this.TH.iterator();
                            while (it.hasNext()) {
                                jSONArray.put((String) it.next());
                            }
                            jSONObject.put("url", jSONArray);
                            com.bytedance.sdk.openadsdk.pc.JXf.ed(ys.this.cMH, ys.this.par, "dsp_html_error_url", jSONObject);
                            ys.this.TH = null;
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.JEb.HFI
    public void NJ() {
        this.JEb.ed();
        super.NJ();
    }

    public void VN() {
        this.HFI.set(false);
        String strXs = this.cMH.Xs();
        if (TextUtils.isEmpty(strXs)) {
            return;
        }
        String strZAy = com.bytedance.sdk.openadsdk.core.par.ys.ZAy(strXs);
        String str = TextUtils.isEmpty(strZAy) ? strXs : strZAy;
        this.QgL = 0;
        ZAy(null, str, "text/html", "UTF-8", null);
        this.NJ = SystemClock.elapsedRealtime();
    }

    public void blP() {
        ed edVar = this.bzE;
        if (edVar != null) {
            edVar.k_();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.NJ);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.cMH, this.par, "render_html_success", jSONObject);
    }

    @Override // com.bytedance.sdk.component.JEb.HFI, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f18476pc) {
            this.JEb.ZAy(getWebView());
        }
    }

    @Override // com.bytedance.sdk.component.JEb.HFI, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.JEb.ZAy();
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.GEA / 100.0f);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.cMH, this.par, "load_rate", jSONObject);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        boolean z3 = i7 == 0;
        this.ys = z3;
        this.JEb.ZAy(z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.JXf.InterfaceC0108JXf
    public void ed(String str) {
        if (this.TH == null) {
            this.TH = new ArrayList();
        }
        this.TH.add(str);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, ed edVar, String str) {
        this.bzE = edVar;
        this.cMH = hjq;
        this.par = str;
        this.JEb = new JXf();
        this.CjQ = new hjQ(getContext());
        setWebViewClient(new ZAy(this));
        setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ys.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i7) {
                ys.this.GEA = i7;
                super.onProgressChanged(webView, i7);
                if (i7 >= 100) {
                    ys.this.ZAy();
                }
            }
        });
        com.bytedance.sdk.component.utils.JEb.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ys.2
            @Override // java.lang.Runnable
            public void run() {
                WebView webView = ys.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ys.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            ys.this.CjQ.onTouchEvent(motionEvent);
                            return false;
                        }
                    });
                }
            }
        });
    }

    public static class JXf {
        protected int ZAy = 0;
        private com.bytedance.sdk.openadsdk.core.par.HFI ed = com.bytedance.sdk.openadsdk.core.par.HFI.ZAy();

        public void ZAy(WebView webView) {
            if (webView != null && this.ZAy == 0) {
                if (this.ed == null) {
                    this.ed = com.bytedance.sdk.openadsdk.core.par.HFI.ZAy();
                }
                this.ed.ZAy(webView);
                this.ed.ed();
                this.ZAy = 1;
            }
        }

        public void ed() {
            ZAy();
        }

        public void ZAy(boolean z3) {
            com.bytedance.sdk.openadsdk.core.par.HFI hfi;
            if (this.ZAy == 1 && z3 && (hfi = this.ed) != null) {
                hfi.JXf();
                this.ZAy = 3;
            }
        }

        public void ZAy(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
            com.bytedance.sdk.openadsdk.core.par.HFI hfi = this.ed;
            if (hfi != null) {
                hfi.ZAy(view, friendlyObstructionPurpose);
            }
        }

        public void ZAy() {
            com.bytedance.sdk.openadsdk.core.par.HFI hfi;
            int i7 = this.ZAy;
            if (i7 != 0 && i7 != 4 && (hfi = this.ed) != null) {
                hfi.pc();
            }
            this.ZAy = 4;
            this.ed = null;
        }
    }

    public void ZAy(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.JEb.ZAy(view, friendlyObstructionPurpose);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.CjQ.JXf.InterfaceC0108JXf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.CjQ.ys.ZAy(java.lang.String):void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.JXf.InterfaceC0108JXf
    public void ZAy(int i7, int i9) {
        ed edVar = this.bzE;
        if (edVar != null) {
            edVar.ZAy(i7, i9);
        }
        this.QgL = i9;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i9);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.NJ);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.cMH, this.par, "render_html_fail", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.JXf.InterfaceC0108JXf
    public void ZAy() {
        if (this.HFI.compareAndSet(false, true)) {
            this.f18476pc = true;
            this.JEb.ZAy(getWebView());
            this.JEb.ZAy(this.ys);
            blP();
            nZD();
        }
    }
}
