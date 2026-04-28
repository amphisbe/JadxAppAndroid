package com.bytedance.sdk.openadsdk.VN;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public class JEb {
    private static void ZAy(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            qQ.ZAy("WebViewSettings", "allowMediaPlayWithoutUserGesture error", th);
        }
    }

    private static void ed(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            qQ.ZAy("WebViewSettings", "removeJavascriptInterfacesSafe error", th);
        }
    }

    public static void ZAy(WebView webView) {
        if (webView == null) {
            return;
        }
        ed(webView);
        WebSettings settings = webView.getSettings();
        ZAy(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Throwable th) {
            qQ.ZAy("WebViewSettings", "setJavaScriptEnabled error", th);
        }
        try {
            settings.setSupportZoom(false);
        } catch (Throwable th2) {
            qQ.ZAy("WebViewSettings", "setSupportZoom error", th2);
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setDisplayZoomControls(false);
        int i7 = Build.VERSION.SDK_INT;
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setSavePassword(false);
        boolean z3 = i7 >= 28;
        try {
        } catch (Throwable th3) {
            qQ.ZAy("WebViewSettings", "setLayerType error", th3);
        }
        if (!z3) {
            webView.setLayerType(0, null);
        } else {
            if (z3) {
                webView.setLayerType(2, null);
            }
            webView.getSettings().setMixedContentMode(0);
        }
        webView.getSettings().setMixedContentMode(0);
    }
}
