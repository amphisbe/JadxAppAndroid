package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.pc.JEb;
import com.bytedance.sdk.openadsdk.core.model.gp;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends com.bytedance.sdk.openadsdk.core.widget.ZAy.ys {
    private com.bytedance.sdk.component.adexpress.ed.TH JXf;
    public ArrayList<Integer> ZAy;
    private final com.bytedance.sdk.openadsdk.core.model.hjQ ed;
    private boolean par;

    public cMH(Context context, ms msVar, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, com.bytedance.sdk.openadsdk.pc.QgL qgL, com.bytedance.sdk.component.adexpress.ed.TH th) {
        super(context, msVar, hjq.dsM(), qgL, false);
        this.par = false;
        this.ZAy = new ArrayList<>();
        this.ed = hjq;
        this.JXf = th;
        this.par = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("inject_data_normal_open", 0) == 1;
    }

    private com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy JXf(String str, JEb.ZAy zAy) {
        gp.ZAy zAyHFI;
        JSONArray jSONArrayJXf;
        gp gpVarDE = this.ed.DE();
        if (gpVarDE == null || (zAyHFI = gpVarDE.HFI()) == null || (jSONArrayJXf = zAyHFI.JXf()) == null || jSONArrayJXf.length() <= 0) {
            return null;
        }
        return ZAy(jSONArrayJXf, str, zAy);
    }

    private com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy ed(String str, JEb.ZAy zAy) {
        gp.ZAy zAyHFI;
        JSONArray jSONArrayEd;
        gp gpVarDE = this.ed.DE();
        if (gpVarDE == null || (zAyHFI = gpVarDE.HFI()) == null || (jSONArrayEd = zAyHFI.ed()) == null || jSONArrayEd.length() <= 0) {
            return null;
        }
        return ZAy(jSONArrayEd, str, zAy);
    }

    private WebResourceResponse pc(String str, JEb.ZAy zAy) {
        InputStream inputStreamEd;
        if (TextUtils.isEmpty(str) || (inputStreamEd = bzE.ed(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(zAy.ZAy(), "UTF-8", inputStreamEd);
        ZAy(webResourceResponse);
        return webResourceResponse;
    }

    private WebResourceResponse ys() {
        InputStream inputStreamOpenRawResource;
        int iJEb = com.bytedance.sdk.openadsdk.core.JEb.ed().JEb();
        if (iJEb == 0) {
            return null;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getResources();
        if (resources != null) {
            try {
                inputStreamOpenRawResource = resources.openRawResource(iJEb);
            } catch (Resources.NotFoundException e2) {
                com.bytedance.sdk.component.utils.VN.JXf("ExpressClient", e2.toString());
                inputStreamOpenRawResource = null;
            }
        } else {
            inputStreamOpenRawResource = null;
        }
        if (inputStreamOpenRawResource != null) {
            return new WebResourceResponse(JEb.ZAy.IMAGE.ZAy(), "UTF-8", inputStreamOpenRawResource);
        }
        return null;
    }

    public int ZAy() {
        for (Integer num : this.ZAy) {
            if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == -1) {
                return num.intValue();
            }
        }
        return TextUtils.isEmpty(pc()) ? -1 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.CjQ = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.JEb = false;
        super.onPageStarted(webView, str, bitmap);
        com.bytedance.sdk.component.adexpress.ed.TH th = this.JXf;
        if (th != null && th.hjQ() && this.par) {
            this.JXf.JXf();
            com.bytedance.sdk.component.utils.bzE.ZAy(webView, "javascript:window.SDK_INJECT_DATA=" + this.JXf.JXf());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy ZAy = ZAy(webView, str);
            ZAy(jCurrentTimeMillis, System.currentTimeMillis(), str, (ZAy == null || ZAy.ZAy() == null) ? 2 : 1);
            if (ZAy != null && ZAy.ed() != 5) {
                ZAy.ed();
                this.ZAy.add(Integer.valueOf(ZAy.ed()));
            }
            if (ZAy != null && ZAy.ZAy() != null) {
                return ZAy.ZAy();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private String pc() {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.ed;
        if (hjq == null) {
            return null;
        }
        if (hjq.Tw() != null) {
            return this.ed.Tw().par();
        }
        if (this.ed.DE() != null) {
            return "v3";
        }
        return null;
    }

    private WebResourceResponse ys(String str) {
        InputStream inputStreamZAy;
        if (TextUtils.isEmpty(str) || (inputStreamZAy = com.bytedance.sdk.openadsdk.core.pc.ZAy.ZAy().ZAy(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", "UTF-8", inputStreamZAy);
        ZAy(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy ZAy(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.YF yf = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.equals("local://pag_open_icon_id") && !str.equals(com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy)) {
            hjQ.ZAy zAyTw = this.ed.Tw();
            if (zAyTw != null && !TextUtils.isEmpty(str) && str.equals(zAyTw.ed())) {
                com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy zAy = new com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy();
                zAy.ZAy(5);
                WebResourceResponse webResourceResponseYs = ys(str);
                zAy.ZAy(webResourceResponseYs);
                com.bytedance.sdk.openadsdk.core.pc.ZAy.ZAy().ZAy(webResourceResponseYs != null);
                return zAy;
            }
            JEb.ZAy ZAy = com.bytedance.sdk.component.adexpress.pc.JEb.ZAy(str);
            if (bzE.ed(this.ed)) {
                com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy ZAy2 = ZAy(str, ZAy);
                if (ZAy2 != null) {
                    return ZAy2;
                }
                com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy zAyEd = ed(str, ZAy);
                if (zAyEd != null) {
                    Log.d("ExpressClient", "interceptTemplate: Hit fetch file cache url=".concat(str));
                    return zAyEd;
                }
                com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy zAyJXf = JXf(str, ZAy);
                if (zAyJXf != null) {
                    return zAyJXf;
                }
            }
            if (ZAy != JEb.ZAy.IMAGE) {
                Iterator<com.bytedance.sdk.openadsdk.core.model.YF> it = this.ed.sSc().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.bytedance.sdk.openadsdk.core.model.YF next = it.next();
                    if (!TextUtils.isEmpty(next.ZAy()) && !TextUtils.isEmpty(str)) {
                        String strZAy = next.ZAy();
                        if (strZAy.startsWith("https")) {
                            strZAy = strZAy.replaceFirst("https", "http");
                        }
                        if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(strZAy)) {
                            yf = next;
                            break;
                        }
                    }
                }
            }
            if (ZAy != JEb.ZAy.IMAGE && yf == null) {
                return com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ZAy(str, ZAy, "", pc());
            }
            com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy zAy2 = new com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy();
            zAy2.ZAy(5);
            zAy2.ZAy(ZAy(str, com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy(this.ed, str)));
            return zAy2;
        }
        com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy zAy3 = new com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy();
        zAy3.ZAy(5);
        zAy3.ZAy(ys());
        return zAy3;
    }

    private com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy ZAy(String str, JEb.ZAy zAy) {
        gp.ZAy zAyHFI;
        JSONArray jSONArrayZAy;
        gp gpVarDE = this.ed.DE();
        if (gpVarDE != null && (zAyHFI = gpVarDE.HFI()) != null && (jSONArrayZAy = zAyHFI.ZAy()) != null && jSONArrayZAy.length() > 0) {
            for (int i7 = 0; i7 < jSONArrayZAy.length(); i7++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy(jSONArrayZAy.optString(i7), com.bytedance.sdk.openadsdk.core.settings.TH.JA().th()), str) && zAy == JEb.ZAy.IMAGE) {
                    com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy zAy2 = new com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy();
                    zAy2.ZAy(5);
                    zAy2.ZAy(ZAy(str, com.bytedance.sdk.component.utils.ys.ZAy(str)));
                    return zAy2;
                }
            }
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy ZAy(JSONArray jSONArray, String str, JEb.ZAy zAy) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy(jSONArray.optString(i7), com.bytedance.sdk.openadsdk.core.settings.TH.JA().th()), str)) {
                    com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy zAy2 = new com.bytedance.sdk.component.adexpress.ZAy.ed.ZAy();
                    zAy2.ZAy(5);
                    zAy2.ZAy(pc(str, zAy));
                    return zAy2;
                }
            }
        }
        return null;
    }

    private WebResourceResponse ZAy(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamZAy = com.bytedance.sdk.openadsdk.JEb.pc.ZAy(str, str2);
            if (inputStreamZAy == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(JEb.ZAy.IMAGE.ZAy(), "utf-8", inputStreamZAy);
            try {
                ZAy(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        com.bytedance.sdk.component.utils.VN.ZAy("ExpressClient", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }

    private void ZAy(long j, long j9, String str, int i7) {
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.qQ;
        if (qgL == null || qgL.ed() == null) {
            return;
        }
        JEb.ZAy ZAy = com.bytedance.sdk.component.adexpress.pc.JEb.ZAy(str);
        if (ZAy == JEb.ZAy.HTML) {
            this.qQ.ed().ZAy(str, j, j9, i7);
        } else if (ZAy == JEb.ZAy.JS) {
            this.qQ.ed().ed(str, j, j9, i7);
        }
    }

    private void ZAy(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", "*");
        webResourceResponse.setResponseHeaders(map);
    }
}
