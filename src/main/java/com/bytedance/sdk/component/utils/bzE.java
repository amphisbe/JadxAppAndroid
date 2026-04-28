package com.bytedance.sdk.component.utils;

import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;

/* JADX INFO: loaded from: classes.dex */
public class bzE {
    private static final ZAy ZAy = new ed();

    public static class ZAy {
        private ZAy() {
        }

        public void ZAy(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static class ed extends ZAy {
        private ed() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.bzE.ZAy
        public void ZAy(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            if (str != null && str.startsWith(WebViewJsUtil.JS_URL_PREFIX)) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (Throwable th) {
                    boolean z3 = th instanceof IllegalStateException;
                }
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static void ZAy(WebView webView, String str) {
        ZAy.ZAy(webView, str);
    }
}
