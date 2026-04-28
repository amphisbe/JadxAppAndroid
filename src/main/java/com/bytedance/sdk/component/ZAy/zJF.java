package com.bytedance.sdk.component.ZAy;

import Z1.a;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes.dex */
public class zJF extends ZAy {
    static final /* synthetic */ boolean cMH = true;
    protected String CjQ;
    protected WebView JEb;

    public void JXf() {
        if (!cMH && this.JEb == null) {
            throw new AssertionError();
        }
        this.JEb.addJavascriptInterface(this, this.CjQ);
    }

    @Override // com.bytedance.sdk.component.ZAy.ZAy
    public Context ZAy(cMH cmh) {
        Context context = cmh.ys;
        if (context != null) {
            return context;
        }
        WebView webView = cmh.ZAy;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.ZAy.ZAy
    public void ed(cMH cmh) {
        this.JEb = cmh.ZAy;
        this.CjQ = cmh.JXf;
        if (cmh.bzE) {
            return;
        }
        JXf();
    }

    @Override // com.bytedance.sdk.component.ZAy.ZAy
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    public void pc() {
        this.JEb.removeJavascriptInterface(this.CjQ);
    }

    @Override // com.bytedance.sdk.component.ZAy.ZAy
    public String ZAy() {
        return this.JEb.getUrl();
    }

    @Override // com.bytedance.sdk.component.ZAy.ZAy
    public void ed() {
        super.ed();
        pc();
    }

    @Override // com.bytedance.sdk.component.ZAy.ZAy
    public void ZAy(String str, NJ nj) {
        if (nj != null && !TextUtils.isEmpty(nj.CjQ)) {
            String str2 = nj.CjQ;
            ZAy(str, e.i(a.q("javascript:(function(){   const iframe = document.querySelector(atob('", Base64.encodeToString(("iframe[src=\"" + str2 + "\"").getBytes(), 2), "'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(", str, ", atob('"), Base64.encodeToString(str2.getBytes(), 2), "'));   }})()"));
            return;
        }
        super.ZAy(str, nj);
    }

    @Override // com.bytedance.sdk.component.ZAy.ZAy
    public void ZAy(String str) {
        ZAy(str, e.j(new StringBuilder(WebViewJsUtil.JS_URL_PREFIX), this.CjQ, "._handleMessageFromToutiao(", str, ")"));
    }

    private void ZAy(String str, final String str2) {
        if (this.HFI || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.ZAy.zJF.1
            @Override // java.lang.Runnable
            public void run() {
                if (zJF.this.HFI) {
                    return;
                }
                try {
                    zJF.this.JEb.evaluateJavascript(str2, null);
                } catch (Throwable unused) {
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f18153pc.post(runnable);
        } else {
            runnable.run();
        }
    }
}
