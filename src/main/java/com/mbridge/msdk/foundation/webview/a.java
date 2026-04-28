package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.N;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.ss.ttm.player.C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class a implements BrowserView.e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f26039o = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26040a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BaseTrackingListener f26044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BrowserView f26045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CampaignEx f26046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.click.a f26047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f26048i;
    private JumpLoaderResult k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f26051n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26041b = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26049l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f26050m = new RunnableC0225a();
    private Handler j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.webview.a$a, reason: collision with other inner class name */
    public class RunnableC0225a implements Runnable {
        public RunnableC0225a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p0.b(a.f26039o, "webview js！超时上限：" + a.this.f26040a + "ms");
            if (a.this.f26047h != null && a.this.k != null) {
                a.this.k.setSuccess(false);
                a.this.k.setUrl(a.this.f26042c);
                a.this.k.setType(2);
                a.this.k.setExceptionMsg("linktype 8 time out");
                a.this.f26047h.a(a.this.k, a.this.f26046g, 1, false);
            }
            a aVar = a.this;
            if (aVar.d(null, aVar.f26042c) && !a.this.f26049l) {
                a.this.f26049l = true;
                a aVar2 = a.this;
                aVar2.a(aVar2.f26048i, a.this.f26042c, a.this.f26046g);
            }
            if (a.this.f26044e != null) {
                a.this.f26044e.onFinishRedirection(a.this.f26046g, a.this.f26042c);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26053a;

        public b(String str) {
            this.f26053a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f26047h != null && a.this.k != null) {
                a.this.k.setSuccess(true);
                a.this.k.setUrl(this.f26053a);
                a.this.k.setType(2);
                a.this.f26047h.a(a.this.k, a.this.f26046g, 1, true);
            }
            if (a.this.f26044e != null) {
                a.this.f26044e.onFinishRedirection(a.this.f26046g, this.f26053a);
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26055a;

        public c(String str) {
            this.f26055a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f26044e != null) {
                a.this.f26044e.onFinishRedirection(a.this.f26046g, this.f26055a);
            }
            if (a.this.f26047h == null || a.this.k == null) {
                return;
            }
            a.this.k.setSuccess(true);
            a.this.k.setUrl(this.f26055a);
            a.this.k.setType(2);
            a.this.f26047h.a(a.this.k, a.this.f26046g, 1, true);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26058b;

        public d(String str, String str2) {
            this.f26057a = str;
            this.f26058b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f26044e != null) {
                a.this.f26044e.onFinishRedirection(a.this.f26046g, this.f26057a);
            }
            if (a.this.f26047h == null || a.this.k == null) {
                return;
            }
            a.this.k.setSuccess(false);
            a.this.k.setUrl(this.f26057a);
            a.this.k.setType(2);
            a.this.k.setExceptionMsg(this.f26058b);
            a.this.f26047h.a(a.this.k, a.this.f26046g, 1, true);
        }
    }

    public a(Context context, CampaignEx campaignEx, com.mbridge.msdk.click.a aVar, BrowserView browserView, BaseTrackingListener baseTrackingListener) {
        this.f26040a = 10000;
        this.k = null;
        this.f26048i = context;
        this.f26046g = campaignEx;
        this.f26045f = browserView;
        this.f26044e = baseTrackingListener;
        g gVarH = N.h(h.b());
        gVarH = gVarH == null ? h.b().a() : gVarH;
        this.f26047h = aVar;
        this.k = new JumpLoaderResult();
        this.f26040a = (int) gVarH.o0();
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            Uri uri = Uri.parse(str);
            if (!uri.getScheme().equals("http") && !uri.getScheme().equals("https")) {
                if (uri.getScheme().equals("intent")) {
                    Intent uri2 = Intent.parseUri(str, 1);
                    try {
                        String str2 = uri2.getPackage();
                        if (!TextUtils.isEmpty(str2)) {
                            if (this.f26048i.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                                return false;
                            }
                        }
                    } catch (Throwable th) {
                        p0.b(f26039o, th.getMessage());
                    }
                    try {
                        String stringExtra = uri2.getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            Uri uri3 = Uri.parse(str);
                            if (!uri3.getScheme().equals("http")) {
                                if (!uri3.getScheme().equals("https")) {
                                    str = stringExtra;
                                }
                            }
                            return true;
                        }
                    } catch (Throwable th2) {
                        p0.b(f26039o, th2.getMessage());
                    }
                }
                if (com.mbridge.msdk.click.c.d(this.f26048i, str)) {
                    p0.b(f26039o, "openDeepLink");
                    return false;
                }
            }
            return true;
        } catch (Throwable th3) {
            p0.b(f26039o, th3.getMessage());
            return true;
        }
    }

    private boolean e(WebView webView, String str) {
        String str2;
        try {
        } catch (Throwable th) {
            p0.b(f26039o, th.getMessage());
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
                    p0.b(f26039o, th2.getMessage());
                }
                if (!TextUtils.isEmpty(str2) && this.f26048i.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                    uri2.setFlags(C.ENCODING_PCM_MU_LAW);
                    this.f26048i.startActivity(uri2);
                    this.f26049l = true;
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
                    p0.b(f26039o, th3.getMessage());
                }
                p0.b(f26039o, th.getMessage());
                return false;
            }
            if (com.mbridge.msdk.click.c.d(this.f26048i, str)) {
                p0.b(f26039o, "openDeepLink");
                this.f26049l = true;
                return true;
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void c(WebView webView, String str) {
        if (this.f26051n == 0) {
            this.f26051n = System.currentTimeMillis();
            if (!this.f26043d) {
                this.f26043d = true;
                d();
            }
        }
        this.f26042c = str;
        this.f26041b = true;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public boolean b(WebView webView, String str) {
        N.B("shouldOverrideUrlLoading1  ", str, f26039o);
        this.f26041b = false;
        if (t0.a.b(str) && t0.a.a(this.f26048i, str, null)) {
            this.f26049l = true;
        }
        boolean zE = e(webView, str);
        if (zE) {
            this.f26051n = 0L;
            this.f26041b = false;
            c();
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new b(str));
        }
        return zE;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void a(WebView webView, String str, Bitmap bitmap) {
        if (this.f26051n == 0) {
            this.f26051n = System.currentTimeMillis();
            if (!this.f26043d) {
                this.f26043d = true;
                d();
            }
            this.f26049l = false;
        }
        this.f26042c = str;
        this.f26041b = true;
    }

    private void c() {
        this.j.removeCallbacks(this.f26050m);
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void a(WebView webView, String str) {
        N.B("onPageFinished1  ", str, f26039o);
        if (this.f26041b) {
            this.f26051n = 0L;
            this.f26041b = false;
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new c(str));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c();
            Uri uri = Uri.parse(str);
            if ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && !this.f26049l) {
                this.f26049l = true;
                a(this.f26048i, str, this.f26046g);
            }
        }
    }

    private void d() {
        this.j.postDelayed(this.f26050m, this.f26040a);
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void a(WebView webView, int i7, String str, String str2) {
        p0.d(f26039o, str);
        c();
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new d(str2, str));
        if (!d(webView, str2) || this.f26049l) {
            return;
        }
        this.f26049l = true;
        a(this.f26048i, str2, this.f26046g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, CampaignEx campaignEx) {
        if (context == null) {
            return;
        }
        if (campaignEx != null) {
            campaignEx.getCurrentLocalRid();
        }
        try {
            int i7 = MBCommonActivity.f24194e;
            Intent intent = new Intent(context, (Class<?>) MBCommonActivity.class);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.mbridge.msdk.foundation.webview.b.f26060a.put(str, this.f26045f);
            if (t0.a.d(str)) {
                str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
            }
            intent.putExtra("url", str);
            p0.c("url", "webview url = " + str);
            intent.setFlags(805306368);
            intent.putExtra("mvcommon", campaignEx);
            context.startActivity(intent);
        } catch (Exception unused) {
            t0.a(context, str, this.f26044e, campaignEx, new ArrayList());
        }
    }
}
