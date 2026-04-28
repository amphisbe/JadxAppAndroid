package com.bytedance.sdk.openadsdk.core.widget.ZAy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.component.utils.ed;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.model.QgL;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.pc.ed;
import com.bytedance.sdk.openadsdk.utils.blP;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttm.player.C;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys extends HFI.ZAy {
    private static final HashSet<String> nZD;
    protected boolean CjQ;
    private final Stack<String> GEA;
    protected final String HFI;
    protected boolean JEb;
    private QgL JXf;
    private boolean NJ;
    private boolean QgL;
    private com.bytedance.sdk.openadsdk.common.pc TH;
    private hjQ VN;
    private com.bytedance.sdk.openadsdk.core.QgL.pc.ed YF;
    private final boolean ZAy;
    private JSONObject blP;
    private String bzE;
    protected boolean cMH;
    private String ed;
    private Map<String, Object> par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected final ms f18604pc;
    protected com.bytedance.sdk.openadsdk.pc.QgL qQ;
    private TTCeilingLandingPageActivity.ZAy uLe;
    protected final Context ys;

    static {
        HashSet<String> hashSet = new HashSet<>();
        nZD = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public ys(Context context, ms msVar, String str, com.bytedance.sdk.openadsdk.common.pc pcVar, com.bytedance.sdk.openadsdk.pc.QgL qgL, boolean z3, boolean z7, TTCeilingLandingPageActivity.ZAy zAy) {
        this(context, msVar, str, pcVar, qgL, z3);
        this.NJ = z7;
        this.uLe = zAy;
    }

    public static String pc(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf == str.length() - 1 || (strSubstring = str.substring(iLastIndexOf)) == null || !nZD.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(strSubstring);
    }

    private boolean ys(String str) {
        if (VN.CjQ(this.VN)) {
            return TextUtils.equals(this.VN.FsW(), str);
        }
        return false;
    }

    public void JXf() {
        if (TextUtils.isEmpty(this.ed) || !VN.qQ(this.VN) || this.QgL) {
            return;
        }
        QgL qgL = this.JXf;
        if (qgL != null) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.VN, qgL, this.ed, true, this.par, 1);
            this.QgL = true;
            return;
        }
        JSONObject jSONObject = this.blP;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.VN, this.ed, CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
            this.QgL = true;
        }
    }

    public com.bytedance.sdk.openadsdk.pc.QgL ed() {
        return this.qQ;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.qQ;
        if (qgL != null) {
            qgL.ZAy(webView, str, this.ZAy);
        }
        com.bytedance.sdk.openadsdk.common.pc pcVar = this.TH;
        if (pcVar != null) {
            pcVar.ed(webView, str, this.ZAy);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        hjQ hjq;
        super.onPageStarted(webView, str, bitmap);
        hjQ hjq2 = this.VN;
        int iZAy = (hjq2 != null && hjq2.Mr() && com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("opt_web_index", false)) ? pOH.ZAy(webView) : -1;
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.qQ;
        if (qgL != null) {
            qgL.ZAy(webView, str, bitmap, this.ZAy, iZAy);
        }
        com.bytedance.sdk.openadsdk.common.pc pcVar = this.TH;
        if (pcVar != null) {
            pcVar.JXf(webView, str, this.ZAy);
        }
        if (this.ZAy && (hjq = this.VN) != null && hjq.Mr() && this.VN.VN().ZAy() >= 2) {
            if (!TextUtils.isEmpty(str) && !str.equals(this.bzE)) {
                if (this.GEA.contains(str)) {
                    while (!str.equals(this.GEA.peek())) {
                        this.GEA.pop();
                    }
                } else {
                    this.GEA.push(str);
                }
            }
            this.bzE = str;
        }
        if (!this.JEb || this.cMH) {
            return;
        }
        this.cMH = true;
        JXf.ZAy(this.ys).ZAy(true).ed(webView.getSettings().getBuiltInZoomControls()).ZAy(webView);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i7, String str, String str2) {
        super.onReceivedError(webView, i7, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.qQ == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.qQ.ZAy(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.qQ != null) {
            int primaryError = 0;
            String strConcat = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    strConcat = "SslError: ".concat(String.valueOf(sslError));
                    url = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str = url;
            this.qQ.ZAy(webView, primaryError, strConcat, str, pc(str), true);
        }
    }

    @Override // com.bytedance.sdk.component.JEb.HFI.ZAy, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.ys.ys.ZAy().ed();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, final String str) {
        Intent uri;
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.qQ;
        if (qgL != null) {
            qgL.ZAy(str, this.ZAy);
        }
        com.bytedance.sdk.openadsdk.common.pc pcVar = this.TH;
        if (pcVar != null) {
            pcVar.ZAy(webView, str, this.ZAy);
        }
        if (ZAy(webView, str)) {
            return true;
        }
        hjQ hjq = this.VN;
        if (hjq != null && hjq.TH() == 1 && ((com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.ys.ZAy(str, this.VN) || com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.ys.ZAy(this.VN, str)) && com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.ys.ed(this.VN, this.ys, true))) {
            return true;
        }
        try {
            Uri uri2 = Uri.parse(str);
            final String lowerCase = uri2.getScheme().toLowerCase();
            if ("bytedance".equals(lowerCase)) {
                blP.ZAy(uri2, this.f18604pc);
                return true;
            }
            if (JXf(str)) {
                return true;
            }
            if (!YF.ZAy(str)) {
                if (VN.CjQ(this.VN)) {
                    ZAy(lowerCase, str);
                    return true;
                }
                try {
                    if (str.startsWith("intent:")) {
                        uri = Intent.parseUri(str, 1);
                    } else if (str.startsWith("android-app:")) {
                        uri = Intent.parseUri(str, 2);
                    } else {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(uri2);
                        uri = intent;
                    }
                    uri.addFlags(C.ENCODING_PCM_MU_LAW);
                    com.bytedance.sdk.component.utils.ed.ZAy(this.ys, uri, new ed.InterfaceC0090ed() { // from class: com.bytedance.sdk.openadsdk.core.widget.ZAy.ys.1
                        @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
                        public void ZAy() {
                            ys.this.ZAy(lowerCase, true, 0, "", str);
                        }

                        @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
                        public void ZAy(Throwable th) {
                            ys.this.ZAy(lowerCase, false, 2, th.getMessage(), str);
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.ZAy("WebChromeClient", "parseUri", th);
                    ZAy(lowerCase, false, 1, th.getMessage(), str);
                }
                com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar = this.YF;
                if (edVar != null) {
                    edVar.NJ();
                }
                return true;
            }
        } catch (Throwable unused) {
            ms msVar = this.f18604pc;
            if (msVar != null && msVar.ys()) {
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public void ZAy(QgL qgL) {
        this.JXf = qgL;
    }

    public boolean ed(String str) {
        String strJXf;
        String strZAy;
        if (this.ys == null) {
            return false;
        }
        hjQ hjq = this.VN;
        if (hjq == null || hjq.VR() == null) {
            strJXf = "";
            strZAy = "";
        } else {
            strJXf = this.VN.VR().JXf();
            strZAy = this.VN.VR().ZAy();
        }
        if (!com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.JXf.ZAy()) {
            return com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.ZAy.ZAy(str, this.ys, this.ed, this.VN, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.ZAy.ZAy(this.VN, strJXf, this.ys, this.ed, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.pc.ZAy(this.ys, strZAy, strJXf, this.ed, this.VN);
        }
        Context context = this.ys;
        hjQ hjq2 = this.VN;
        return com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.JXf.ZAy(context, str, hjq2, pOH.ed(hjq2), null, true) || com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.ys.ZAy(this.VN, strJXf, this.ys, this.ed, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.ys.ZAy(this.ys, strZAy, strJXf, this.ed, this.VN);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.qQ == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.qQ.ZAy(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.qQ;
        if (qgL != null) {
            qgL.ed(webView, str, this.ZAy);
        }
        com.bytedance.sdk.openadsdk.common.pc pcVar = this.TH;
        if (pcVar != null) {
            pcVar.ZAy(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public void ZAy(Map<String, Object> map) {
        this.par = map;
    }

    public ys(Context context, ms msVar, String str, com.bytedance.sdk.openadsdk.common.pc pcVar, com.bytedance.sdk.openadsdk.pc.QgL qgL, boolean z3) {
        this(context, msVar, str, qgL, z3);
        this.TH = pcVar;
    }

    public void ZAy(JSONObject jSONObject) {
        this.blP = jSONObject;
    }

    public void ZAy(String str) {
        this.ed = str;
    }

    public ys(Context context, ms msVar, String str, com.bytedance.sdk.openadsdk.pc.QgL qgL, boolean z3) {
        this.CjQ = true;
        this.JEb = true;
        this.cMH = false;
        this.ys = context;
        this.f18604pc = msVar;
        this.HFI = str;
        this.qQ = qgL;
        this.ZAy = z3;
        this.GEA = new Stack<>();
    }

    public void ZAy(hjQ hjq) {
        this.VN = hjq;
    }

    private void ZAy(String str, String str2) {
        if ((ys(str) || "market".equals(str)) && ((this.JXf != null || this.blP != null) && ed(str2))) {
            JXf();
        }
        this.JXf = null;
        this.blP = null;
    }

    public boolean JXf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if ("play.google.com".equals(uri.getHost())) {
                if (VN.CjQ(this.VN) && this.blP == null && this.JXf == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.ys instanceof Activity)) {
                    intent.addFlags(C.ENCODING_PCM_MU_LAW);
                }
                intent.setData(uri);
                intent.setPackage("com.android.vending");
                this.ys.startActivity(intent);
                JXf();
                this.blP = null;
                this.JXf = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private boolean ZAy(WebView webView, String str) {
        if (!pOH.pc(this.VN) || this.VN.VN() == null || webView == null) {
            return false;
        }
        int iZAy = this.VN.VN().ZAy();
        int size = this.GEA.size();
        if (this.NJ) {
            size++;
        }
        if (size + 1 != iZAy) {
            return false;
        }
        lw.ZAy(this.ys, str, this.VN, ed.ZAy.f18662pc);
        TTCeilingLandingPageActivity.ZAy zAy = this.uLe;
        if (zAy != null) {
            zAy.ZAy();
        }
        return true;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        this.YF = edVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final String str, final boolean z3, final int i7, final String str2, final String str3) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), this.VN, this.ed, "lp_not_http_open", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.widget.ZAy.ys.2
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("schema", str);
                    jSONObject3.put("jump_url", str3);
                    jSONObject3.put("success", z3);
                    jSONObject3.put("error_type", i7);
                    jSONObject3.put("error_reason", str2);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.ZAy("WebChromeClient", "onLpNotHttpLpOpen", th);
                }
                return jSONObject;
            }
        });
    }
}
