package com.bytedance.sdk.openadsdk.core.widget.ZAy;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.VN;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private final WeakReference<Context> ZAy;
    private boolean ed = true;
    private final boolean JXf = true;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final boolean f18601pc = true;
    private final boolean ys = false;
    private final boolean HFI = true;
    private boolean qQ = true;

    private JXf(Context context) {
        this.ZAy = new WeakReference<>(context);
    }

    public static JXf ZAy(Context context) {
        return new JXf(context);
    }

    public JXf ed(boolean z3) {
        this.ed = z3;
        return this;
    }

    public static void ed(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            VN.JXf(th.toString(), new Object[0]);
        }
    }

    public JXf ZAy(boolean z3) {
        this.qQ = z3;
        return this;
    }

    public void ZAy(WebView webView) {
        if (webView == null || this.ZAy.get() == null) {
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
        } catch (Exception e2) {
            VN.JXf("SSWebSettings", e2.getMessage());
        }
        try {
            if (this.ed) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            VN.JXf("SSWebSettings", th.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.qQ) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th2) {
            VN.JXf("SSWebSettings", th2.getMessage());
        }
    }

    private void ZAy(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            VN.JXf(th.toString(), new Object[0]);
        }
    }

    public static void ZAy(com.bytedance.sdk.component.JEb.HFI hfi) {
        if (hfi == null) {
            return;
        }
        int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("clear_web_cache_new", 0);
        if (iZAy == 0) {
            hfi.ZAy(true);
        } else if (iZAy == 1) {
            hfi.ZAy(false);
        }
    }
}
