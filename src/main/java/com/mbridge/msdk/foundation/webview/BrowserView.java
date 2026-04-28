package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class BrowserView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CampaignEx f26003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f26005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WebView f26006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ProgressBar f26007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ToolBar f26008f;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BrowserView.this.f26006d != null) {
                BrowserView.this.f26006d.stopLoading();
            }
            String str = (String) view.getTag();
            boolean z3 = false;
            if (TextUtils.equals(str, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD)) {
                BrowserView.this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(true);
                if (BrowserView.this.f26006d != null && BrowserView.this.f26006d.canGoBack()) {
                    BrowserView.this.f26006d.goBack();
                }
                View item = BrowserView.this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD);
                if (BrowserView.this.f26006d != null && BrowserView.this.f26006d.canGoBack()) {
                    z3 = true;
                }
                item.setEnabled(z3);
                return;
            }
            if (TextUtils.equals(str, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD)) {
                BrowserView.this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(true);
                if (BrowserView.this.f26006d != null && BrowserView.this.f26006d.canGoForward()) {
                    BrowserView.this.f26006d.goForward();
                }
                View item2 = BrowserView.this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD);
                if (BrowserView.this.f26006d != null && BrowserView.this.f26006d.canGoForward()) {
                    z3 = true;
                }
                item2.setEnabled(z3);
                return;
            }
            if (!TextUtils.equals(str, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.REFRESH)) {
                if (!TextUtils.equals(str, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.EXITS) || BrowserView.this.f26005c == null) {
                    return;
                }
                BrowserView.this.f26005c.a();
                return;
            }
            BrowserView.this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(BrowserView.this.f26006d != null && BrowserView.this.f26006d.canGoBack());
            View item3 = BrowserView.this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD);
            if (BrowserView.this.f26006d != null && BrowserView.this.f26006d.canGoForward()) {
                z3 = true;
            }
            item3.setEnabled(z3);
            if (BrowserView.this.f26006d != null) {
                BrowserView.this.f26006d.loadUrl(BrowserView.this.f26004b);
            }
        }
    }

    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
            p0.c("BrowserView", "onLoadResource 开始! = " + str);
            if (BrowserView.this.f26005c != null) {
                BrowserView.this.f26005c.c(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (BrowserView.this.f26005c != null) {
                BrowserView.this.f26005c.a(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            p0.c("BrowserView", "开始! = " + str);
            BrowserView.this.f26004b = str;
            if (BrowserView.this.f26005c != null) {
                BrowserView.this.f26005c.a(webView, str, bitmap);
            }
            BrowserView.this.f26007e.setVisible(true);
            BrowserView.this.f26007e.setProgressState(5);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i7, String str, String str2) {
            if (BrowserView.this.f26005c != null) {
                BrowserView.this.f26005c.a(webView, i7, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView != null) {
                try {
                    ViewGroup viewGroup = (ViewGroup) webView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(webView);
                    }
                    webView.destroy();
                } catch (Throwable th) {
                    p0.b("BrowserView", th.getMessage());
                    return true;
                }
            }
            if (BrowserView.this.f26005c != null) {
                BrowserView.this.f26005c.a();
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            p0.c("BrowserView", "js大跳! = " + str);
            BrowserView.this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(true);
            BrowserView.this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(false);
            if (BrowserView.this.f26005c != null) {
                return BrowserView.this.f26005c.b(webView, str);
            }
            return false;
        }
    }

    public class c extends WebChromeClient {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BrowserView.this.f26007e.setVisible(false);
            }
        }

        public c() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i7) {
            if (i7 == 100) {
                BrowserView.this.f26007e.setProgressState(7);
                new Handler().postDelayed(new a(), 200L);
            }
        }
    }

    public class d extends WebChromeClient {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BrowserView.this.f26007e.setVisible(false);
            }
        }

        public d() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i7) {
            if (i7 == 100) {
                BrowserView.this.f26007e.setProgressState(7);
                new Handler().postDelayed(new a(), 200L);
            }
        }
    }

    public interface e {
        void a();

        void a(WebView webView, int i7, String str, String str2);

        void a(WebView webView, String str);

        void a(WebView webView, String str, Bitmap bitmap);

        boolean b(WebView webView, String str);

        void c(WebView webView, String str);
    }

    public BrowserView(Context context, CampaignEx campaignEx) {
        super(context);
        this.f26003a = campaignEx;
        init();
    }

    private WebView getWebView() {
        WebView webView = new WebView(getContext());
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setCacheMode(-1);
            settings.setAllowFileAccess(true);
            settings.setBuiltInZoomControls(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setSavePassword(false);
            settings.setDatabaseEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            try {
                settings.setSafeBrowsingEnabled(false);
            } catch (Throwable th) {
                p0.b("BrowserView", th.getMessage());
            }
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
            try {
                settings.setMixedContentMode(0);
            } catch (Exception e2) {
                p0.b("BrowserView", e2.getMessage());
            }
            settings.setDatabaseEnabled(true);
            String path = getContext().getDir("database", 0).getPath();
            settings.setDatabasePath(path);
            settings.setGeolocationEnabled(true);
            settings.setGeolocationDatabasePath(path);
            try {
                Method declaredMethod = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(settings, Boolean.FALSE);
            } catch (Exception e10) {
                p0.b("BrowserView", e10.getMessage());
            }
        } catch (Throwable th2) {
            p0.b("BrowserView", th2.getMessage());
        }
        webView.setDownloadListener(new com.mbridge.msdk.foundation.same.webview.a(this.f26003a));
        webView.setWebViewClient(new b());
        webView.setWebChromeClient(l0.r() <= 10 ? new c() : new d());
        return webView;
    }

    public void destroy() {
        try {
            WebView webView = this.f26006d;
            if (webView != null) {
                webView.setWebViewClient(null);
                this.f26006d.destroy();
                this.f26006d = null;
                removeAllViews();
            }
        } catch (Throwable th) {
            p0.b("BrowserView", th.getMessage());
        }
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        a();
        this.f26007e.initResource(true);
        this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(false);
        this.f26008f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(false);
        this.f26008f.setOnItemClickListener(new a());
    }

    public void loadUrl(String str) {
        WebView webView = this.f26006d;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public void setListener(e eVar) {
        this.f26005c = eVar;
    }

    public void setWebView(WebView webView) {
        this.f26006d = webView;
    }

    private void a() {
        ProgressBar progressBar = new ProgressBar(getContext());
        this.f26007e = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        try {
            if (this.f26006d == null) {
                this.f26006d = getWebView();
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.f26006d.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            p0.b("BrowserView", "webview is error", th);
        }
        this.f26008f = new ToolBar(getContext());
        this.f26008f.setLayoutParams(new LinearLayout.LayoutParams(-1, u0.a(getContext(), 40.0f)));
        this.f26008f.setBackgroundColor(-1);
        addView(this.f26007e);
        WebView webView = this.f26006d;
        if (webView != null) {
            addView(webView);
        }
        addView(this.f26008f);
    }

    public BrowserView(Context context) {
        super(context);
        init();
    }

    public BrowserView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }
}
