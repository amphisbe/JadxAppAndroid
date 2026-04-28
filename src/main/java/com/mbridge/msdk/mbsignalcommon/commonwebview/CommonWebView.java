package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.webview.ProgressBar;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.ss.ttm.player.C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class CommonWebView extends LinearLayout {
    public static int DEFAULT_JUMP_TIMEOUT = 10000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ToolBar f26627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ToolBar f26628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ProgressBar f26629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RelativeLayout f26630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f26631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.mbsignalcommon.commonwebview.b f26632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.mbsignalcommon.commonwebview.a f26633i;
    protected BaseWebView j;
    private View.OnClickListener k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View.OnClickListener f26634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View.OnClickListener f26635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View.OnClickListener f26636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f26637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f26638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private WebViewClient f26639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f26640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private i f26641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f26642t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f26643u;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p0.b("CommonWebView", "webview js!！超时上限：" + CommonWebView.this.f26638p + "ms");
            if (CommonWebView.this.f26641s != null) {
                CommonWebView.this.f26642t = false;
                CommonWebView.this.f26641s.a(CommonWebView.this.f26640r);
            }
        }
    }

    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            p0.c("CommonWebView", "newProgress! 开始! = " + str);
            CommonWebView.this.f26629e.setVisible(true);
            CommonWebView.this.f26629e.setProgressState(5);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView != null) {
                try {
                    ViewGroup viewGroup = (ViewGroup) webView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(webView);
                    }
                    if (webView instanceof WindVaneWebView) {
                        ((WindVaneWebView) webView).release();
                    } else {
                        webView.destroy();
                    }
                } catch (Throwable th) {
                    p0.b("CommonWebView", th.getMessage());
                }
            }
            return true;
        }
    }

    public class c extends WebChromeClient {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                CommonWebView.this.f26629e.setVisible(false);
            }
        }

        public c() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i7) {
            p0.c("CommonWebView", "newProgress! = " + i7);
            if (i7 == 100) {
                CommonWebView.this.f26629e.setProgressState(7);
                new Handler().postDelayed(new a(), 200L);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseWebView baseWebView = CommonWebView.this.j;
            if (baseWebView != null) {
                baseWebView.stopLoading();
                String str = (String) view.getTag();
                if (TextUtils.equals(str, ToolBar.BACKWARD)) {
                    CommonWebView.this.f26628d.getItem(ToolBar.FORWARD).setEnabled(true);
                    if (CommonWebView.this.j.canGoBack()) {
                        CommonWebView.this.j.goBack();
                    }
                    CommonWebView.this.f26628d.getItem(ToolBar.BACKWARD).setEnabled(CommonWebView.this.j.canGoBack());
                    if (CommonWebView.this.k != null) {
                        CommonWebView.this.k.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, ToolBar.FORWARD)) {
                    CommonWebView.this.f26628d.getItem(ToolBar.BACKWARD).setEnabled(true);
                    if (CommonWebView.this.j.canGoForward()) {
                        CommonWebView.this.j.goForward();
                    }
                    CommonWebView.this.f26628d.getItem(ToolBar.FORWARD).setEnabled(CommonWebView.this.j.canGoForward());
                    if (CommonWebView.this.f26634l != null) {
                        CommonWebView.this.f26634l.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, ToolBar.REFRESH)) {
                    CommonWebView.this.f26628d.getItem(ToolBar.BACKWARD).setEnabled(CommonWebView.this.j.canGoBack());
                    CommonWebView.this.f26628d.getItem(ToolBar.FORWARD).setEnabled(CommonWebView.this.j.canGoForward());
                    CommonWebView.this.j.reload();
                    if (CommonWebView.this.f26635m != null) {
                        CommonWebView.this.f26635m.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, ToolBar.EXITS)) {
                    if (CommonWebView.this.f26631g != null) {
                        CommonWebView.this.f26631g.onClick(view);
                    }
                } else if (TextUtils.equals(str, ToolBar.OPEN_BY_BROWSER)) {
                    if (CommonWebView.this.f26636n != null) {
                        CommonWebView.this.f26636n.onClick(view);
                    }
                    com.mbridge.msdk.click.c.c(CommonWebView.this.getContext(), CommonWebView.this.j.getUrl());
                }
            }
        }
    }

    public class e extends WebViewClient {
        public e() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            CommonWebView.this.f26628d.getItem(ToolBar.BACKWARD).setEnabled(true);
            CommonWebView.this.f26628d.getItem(ToolBar.FORWARD).setEnabled(false);
            return false;
        }
    }

    public class f extends WebViewClient {
        public f() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (t0.a.b(str)) {
                t0.a.a(CommonWebView.this.getContext(), str, null);
            }
            return CommonWebView.this.a(webView, str);
        }
    }

    public class g extends WebViewClient {
        public g() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            CommonWebView.this.f26642t = false;
            CommonWebView.this.a();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            CommonWebView.this.f26640r = str;
            if (CommonWebView.this.f26642t) {
                return;
            }
            CommonWebView.this.f26642t = true;
            CommonWebView.this.c();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i7, String str, String str2) {
            CommonWebView.this.f26642t = false;
            CommonWebView.this.a();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            CommonWebView.this.f26640r = str;
            if (CommonWebView.this.f26642t) {
                CommonWebView.this.a();
            }
            CommonWebView.this.f26642t = true;
            CommonWebView.this.c();
            return false;
        }
    }

    public interface h {
        void a();
    }

    public interface i {
        void a(String str);
    }

    public CommonWebView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f26643u = new a();
        init();
    }

    public void addWebChromeClient(WebChromeClient webChromeClient) {
        this.f26633i.a(webChromeClient);
    }

    public void addWebViewClient(WebViewClient webViewClient) {
        this.f26632h.a(webViewClient);
    }

    public View findToolBarButton(String str) {
        ToolBar toolBar;
        ToolBar toolBar2 = this.f26627c;
        View item = toolBar2 != null ? toolBar2.getItem(str) : null;
        return (item != null || (toolBar = this.f26628d) == null) ? item : toolBar.getItem(str);
    }

    public String getUrl() {
        BaseWebView baseWebView = this.j;
        return baseWebView == null ? "" : baseWebView.getUrl();
    }

    public WebView getWebView() {
        return this.j;
    }

    public void hideCustomizedToolBar() {
        ToolBar toolBar = this.f26627c;
        if (toolBar != null) {
            toolBar.setVisibility(8);
        }
    }

    public void hideDefaultToolBar() {
        ToolBar toolBar = this.f26628d;
        if (toolBar != null) {
            toolBar.setVisibility(8);
        }
    }

    public void hideToolBarButton(String str) {
        View viewFindToolBarButton = findToolBarButton(str);
        if (viewFindToolBarButton != null) {
            viewFindToolBarButton.setVisibility(8);
        }
    }

    public void hideToolBarTitle() {
        this.f26627c.hideTitle();
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        this.f26630f = new RelativeLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        addView(this.f26630f, layoutParams);
        this.f26625a = u0.a(getContext(), 40.0f);
        this.f26626b = u0.a(getContext(), 40.0f);
        this.f26632h = new com.mbridge.msdk.mbsignalcommon.commonwebview.b();
        this.f26633i = new com.mbridge.msdk.mbsignalcommon.commonwebview.a();
        initWebview();
    }

    public void initWebview() {
        try {
            if (this.j == null) {
                this.j = new BaseWebView(getContext());
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            this.j.setLayoutParams(layoutParams);
            BaseWebView baseWebView = this.j;
            com.mbridge.msdk.mbsignalcommon.base.b bVar = baseWebView.mWebViewClient;
            baseWebView.setWebViewClient(this.f26632h);
            this.j.setWebChromeClient(this.f26633i);
            addWebViewClient(bVar);
        } catch (Throwable th) {
            p0.b("CommonWebView", "webview is error", th);
        }
        this.f26630f.addView(this.j);
    }

    public void loadUrl(String str) {
        this.j.loadUrl(str);
        if (this.f26639q != null) {
            c();
        }
    }

    public void onBackwardClicked(View.OnClickListener onClickListener) {
        this.k = onClickListener;
    }

    public void onForwardClicked(View.OnClickListener onClickListener) {
        this.f26634l = onClickListener;
    }

    public void onOpenByBrowserClicked(View.OnClickListener onClickListener) {
        this.f26636n = onClickListener;
    }

    public void onRefreshClicked(View.OnClickListener onClickListener) {
        this.f26635m = onClickListener;
    }

    public void removeWebChromeClient(WebChromeClient webChromeClient) {
        this.f26633i.b(webChromeClient);
    }

    public void removeWebViewClient(WebViewClient webViewClient) {
        this.f26632h.b(webViewClient);
    }

    public void setCustomizedToolBarFloating() {
        ((ViewGroup) this.f26627c.getParent()).removeView(this.f26627c);
        this.f26630f.addView(this.f26627c);
    }

    public void setCustomizedToolBarUnfloating() {
        ((ViewGroup) this.f26627c.getParent()).removeView(this.f26627c);
        addView(this.f26627c, 0);
    }

    public void setExitsClickListener(View.OnClickListener onClickListener) {
        this.f26631g = onClickListener;
    }

    public void setPageLoadTimtout(int i7) {
        this.f26638p = i7;
        if (this.f26637o == null) {
            this.f26637o = new Handler(Looper.getMainLooper());
        }
        if (this.f26639q == null) {
            g gVar = new g();
            this.f26639q = gVar;
            addWebViewClient(gVar);
        }
    }

    public void setPageLoadTimtoutListener(i iVar) {
        this.f26641s = iVar;
    }

    public void setToolBarTitle(String str, int i7) {
        this.f26627c.setTitle(str, i7);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        addWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        addWebViewClient(webViewClient);
    }

    public void showCustomizedToolBar() {
        ToolBar toolBar = this.f26627c;
        if (toolBar != null) {
            toolBar.setVisibility(0);
        }
    }

    public void showDefaultToolBar() {
        ToolBar toolBar = this.f26628d;
        if (toolBar != null) {
            toolBar.setVisibility(0);
        }
    }

    public void showToolBarButton(String str) {
        View viewFindToolBarButton = findToolBarButton(str);
        if (viewFindToolBarButton != null) {
            viewFindToolBarButton.setVisibility(0);
        }
    }

    public void showToolBarTitle() {
        this.f26627c.showTitle();
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.b> arrayList, boolean z3) {
        a(arrayList, z3);
    }

    public void useDeeplink() {
        addWebViewClient(new f());
    }

    public void useDefaultToolBar() {
        b();
    }

    public void useProgressBar() {
        ProgressBar progressBar = new ProgressBar(getContext());
        this.f26629e = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        addWebViewClient(new b());
        addWebChromeClient(new c());
        addView(this.f26629e);
        this.f26629e.initResource(true);
    }

    private void b() {
        if (this.f26628d != null) {
            return;
        }
        this.f26628d = new ToolBar(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.f26626b);
        layoutParams.bottomMargin = 0;
        this.f26628d.setLayoutParams(layoutParams);
        this.f26628d.setBackgroundColor(-1);
        this.f26628d.setOnItemClickListener(new d());
        addWebViewClient(new e());
        addView(this.f26628d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f26637o.postDelayed(this.f26643u, this.f26638p);
    }

    public void setToolBarTitle(String str) {
        this.f26627c.setTitle(str);
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.b> arrayList) {
        a(arrayList, false);
    }

    public CommonWebView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26643u = new a();
        init();
    }

    private void a(ArrayList<ToolBar.b> arrayList, boolean z3) {
        if (this.f26627c != null) {
            return;
        }
        ToolBar.a aVar = new ToolBar.a();
        aVar.a(40);
        aVar.b(80);
        ToolBar toolBar = new ToolBar(getContext(), aVar, arrayList);
        this.f26627c = toolBar;
        toolBar.setBackgroundColor(Color.argb(153, 255, 255, 255));
        if (z3) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f26625a);
            layoutParams.addRule(10);
            this.f26627c.setLayoutParams(layoutParams);
            this.f26630f.addView(this.f26627c);
            return;
        }
        this.f26627c.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f26625a));
        addView(this.f26627c, 0);
    }

    public CommonWebView(Context context) {
        super(context);
        this.f26643u = new a();
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(WebView webView, String str) {
        String str2;
        try {
        } catch (Throwable th) {
            p0.b("CommonWebView", th.getMessage());
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!uri.getScheme().equals("http") && !uri.getScheme().equals("https")) {
            if (uri.getScheme().equals("intent")) {
                Intent uri2 = Intent.parseUri(str, 1);
                try {
                    str2 = uri2.getPackage();
                } catch (Throwable th2) {
                    p0.b("CommonWebView", th2.getMessage());
                }
                if (!TextUtils.isEmpty(str2) && getContext().getPackageManager().getLaunchIntentForPackage(str2) != null) {
                    uri2.setComponent(null);
                    uri2.setSelector(null);
                    uri2.setFlags(C.ENCODING_PCM_MU_LAW);
                    getContext().startActivity(uri2);
                    return true;
                }
                try {
                    String stringExtra = uri2.getStringExtra("browser_fallback_url");
                    if (!TextUtils.isEmpty(stringExtra)) {
                        Uri uri3 = Uri.parse(str);
                        if (!uri3.getScheme().equals("http") && !uri3.getScheme().equals("https")) {
                            str = stringExtra;
                        }
                        webView.loadUrl(stringExtra);
                        return false;
                    }
                } catch (Throwable th3) {
                    p0.b("CommonWebView", th3.getMessage());
                }
                p0.b("CommonWebView", th.getMessage());
                return false;
            }
            if (com.mbridge.msdk.click.c.d(getContext(), str)) {
                p0.b("CommonWebView", "openDeepLink");
                return true;
            }
            if (!TextUtils.isEmpty(str)) {
                return !(str.startsWith("http") || str.startsWith("https"));
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.f26637o.removeCallbacks(this.f26643u);
    }
}
