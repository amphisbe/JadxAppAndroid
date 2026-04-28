package com.mbridge.msdk.click;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.N;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f24508r = "o";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24510b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.setting.g f24512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f24513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f24514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f24515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WebView f24516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24517i;
    private String j;
    private int k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24519m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f24520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f24521o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24518l = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Runnable f24522p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Runnable f24523q = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f24511c = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f24526c;

        public a(String str, String str2, Context context) {
            this.f24524a = str;
            this.f24525b = str2;
            this.f24526c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            o oVar = o.this;
            oVar.a(this.f24524a, this.f24525b, this.f24526c, oVar.f24514f);
        }
    }

    public class b extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f24530c;

        public b(String str, String str2, Context context) {
            this.f24528a = str;
            this.f24529b = str2;
            this.f24530c = context;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                webView.loadUrl("javascript:window.navigator.vibrate([]);");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                webView.loadUrl("javascript:window.navigator.vibrate([]);");
                if (o.this.f24519m) {
                    o.this.k = 0;
                    o.this.f();
                    return;
                }
                o.this.f24521o = false;
                if (webView.getTag() == null) {
                    webView.setTag("has_first_started");
                } else {
                    o.this.f24520n = true;
                }
                synchronized (o.f24508r) {
                    try {
                        o.this.f24514f = str;
                        if (o.this.f24513e == null || !o.this.f24513e.a(str)) {
                            o.this.h();
                        } else {
                            o.this.f24519m = true;
                            o.this.f();
                        }
                    } finally {
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i7, String str, String str2) {
            synchronized (o.f24508r) {
                o.this.f24519m = true;
                o.this.b();
                o.this.f();
            }
            if (o.this.f24513e != null) {
                o.this.f24513e.a(i7, webView.getUrl(), str, o.this.j);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            try {
                if (MBridgeConstans.IS_SP_CBT_CF && sslErrorHandler != null) {
                    sslErrorHandler.cancel();
                }
                if (TextUtils.isEmpty(this.f24528a) || TextUtils.isEmpty(this.f24529b)) {
                    return;
                }
                new com.mbridge.msdk.foundation.same.report.h(this.f24530c).a(this.f24529b, this.f24528a, webView.getUrl());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            try {
                synchronized (o.f24508r) {
                    o.this.f24519m = true;
                    o.this.b();
                    o.this.f();
                }
                if (o.this.f24513e != null) {
                    o.this.f24513e.a(-1, webView.getUrl(), "WebView render process crash.", o.this.j);
                }
                if (webView != null) {
                    webView.destroy();
                }
                return true;
            } catch (Throwable th) {
                p0.b(o.f24508r, th.getMessage());
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            synchronized (o.f24508r) {
                try {
                    o oVar = o.this;
                    oVar.f24521o = true;
                    oVar.c();
                    if (o.this.f24519m) {
                        o.this.d();
                        o.this.f();
                        return true;
                    }
                    o.this.f24514f = str;
                    if (o.this.f24513e != null && o.this.f24513e.c(str)) {
                        o.this.f24519m = true;
                        o.this.d();
                        o.this.f();
                        return true;
                    }
                    if (o.this.f24517i) {
                        HashMap map = new HashMap();
                        if (o.this.f24516h.getUrl() != null) {
                            map.put("Referer", o.this.f24516h.getUrl());
                        }
                        o.this.f24516h.loadUrl(str, map);
                    } else {
                        o.this.f24516h.loadUrl(str);
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class c extends WebChromeClient {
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
                try {
                    webView.loadUrl("javascript:window.navigator.vibrate([]);");
                    if (!o.this.f24519m) {
                        o oVar = o.this;
                        if (!oVar.f24521o) {
                            oVar.g();
                        }
                    }
                    if (o.this.f24513e != null) {
                        o.this.f24513e.b(webView.getUrl());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.f24518l = true;
            o.this.k = 1;
            o.this.e();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.f24518l = true;
            o.this.k = 2;
            o.this.e();
        }
    }

    public interface f {
        void a(int i7, String str, String str2, String str3);

        void a(String str, boolean z3, String str2);

        boolean a(String str);

        boolean b(String str);

        boolean c(String str);
    }

    public o() {
        this.f24509a = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.f24510b = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        com.mbridge.msdk.setting.g gVarH = N.h(com.mbridge.msdk.setting.h.b());
        this.f24512d = gVarH;
        if (gVarH == null) {
            this.f24512d = com.mbridge.msdk.setting.h.b().a();
        }
        this.f24517i = this.f24512d.I0();
        this.f24509a = (int) this.f24512d.o0();
        this.f24510b = (int) this.f24512d.o0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f24511c.removeCallbacks(this.f24522p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f24511c.removeCallbacks(this.f24523q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        synchronized (f24508r) {
            try {
                try {
                    b();
                    this.f24516h.destroy();
                    f fVar = this.f24513e;
                    if (fVar != null) {
                        fVar.a(this.f24514f, this.f24518l, this.j);
                    }
                } catch (Exception e2) {
                    p0.b(f24508r, e2.getMessage());
                } catch (Throwable th) {
                    p0.b(f24508r, th.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        synchronized (f24508r) {
            try {
                try {
                    try {
                        b();
                        f fVar = this.f24513e;
                        if (fVar != null) {
                            fVar.a(this.f24514f, this.f24518l, this.j);
                        }
                    } catch (Exception e2) {
                        p0.b(f24508r, e2.getMessage());
                    }
                } finally {
                }
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        c();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        d();
        j();
    }

    private void i() {
        this.f24511c.postDelayed(this.f24522p, this.f24510b);
    }

    private void j() {
        this.f24511c.postDelayed(this.f24523q, this.f24509a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        c();
        d();
    }

    public void a(String str, String str2, Context context, String str3, String str4, f fVar) {
        if (fVar != null) {
            this.f24515g = str4;
            this.f24514f = str3;
            this.f24513e = fVar;
            a(str, str2, context);
            return;
        }
        throw new NullPointerException("OverrideUrlLoadingListener can not be null");
    }

    public void a(String str, String str2, Context context, String str3, f fVar) {
        if (fVar != null) {
            this.f24514f = str3;
            this.f24513e = fVar;
            a(str, str2, context);
            return;
        }
        throw new NullPointerException("OverrideUrlLoadingListener can not be null");
    }

    private void a(String str, String str2, Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            a(str, str2, context, this.f24514f);
        } else {
            this.f24511c.post(new a(str, str2, context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, Context context, String str3) {
        try {
            a(context, str, str2);
            if (!TextUtils.isEmpty(this.f24515g)) {
                this.f24516h.getSettings().setDefaultTextEncodingName("utf-8");
                this.f24510b = 2000;
                this.f24509a = 2000;
                p0.c(f24508r, this.f24515g);
                this.f24516h.loadDataWithBaseURL(str3, this.f24515g, "*/*", "utf-8", str3);
                return;
            }
            if (this.f24517i) {
                HashMap map = new HashMap();
                if (this.f24516h.getUrl() != null) {
                    map.put("Referer", this.f24516h.getUrl());
                }
                this.f24516h.loadUrl(str3, map);
                return;
            }
            this.f24516h.loadUrl(str3);
        } catch (Throwable th) {
            try {
                f fVar = this.f24513e;
                if (fVar != null) {
                    fVar.a(0, this.f24514f, th.getMessage(), this.j);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void a(Context context, String str, String str2) {
        WebView webView = new WebView(context);
        this.f24516h = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f24516h.getSettings().setCacheMode(2);
        this.f24516h.getSettings().setLoadsImagesAutomatically(false);
        this.f24516h.setWebViewClient(new b(str2, str, context));
        this.f24516h.setWebChromeClient(new c());
    }
}
