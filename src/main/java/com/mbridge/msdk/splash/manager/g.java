package com.mbridge.msdk.splash.manager;

import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import java.util.ArrayList;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f27791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27792b;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f27799a = new g(null);
    }

    public interface c {
        void a();

        void a(int i7);

        void onError(String str);
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f27801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CampaignEx f27802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f27803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f27804e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f27805f;

        public void a(String str) {
            this.f27803d = str;
        }

        public void b(String str) {
            this.f27800a = str;
        }

        public String c() {
            return this.f27803d;
        }

        public String d() {
            return this.f27800a;
        }

        public String e() {
            return this.f27801b;
        }

        public boolean f() {
            return this.f27804e;
        }

        public CampaignEx a() {
            return this.f27802c;
        }

        public int b() {
            return this.f27805f;
        }

        public void c(String str) {
            this.f27801b = str;
        }

        public void a(CampaignEx campaignEx) {
            this.f27802c = campaignEx;
        }

        public void a(boolean z3) {
            this.f27804e = z3;
        }

        public void a(int i7) {
            this.f27805f = i7;
        }
    }

    public /* synthetic */ g(a aVar) {
        this();
    }

    private g() {
        this.f27791a = false;
        this.f27792b = false;
    }

    public static g a() {
        return b.f27799a;
    }

    public void b() {
        this.f27791a = false;
        this.f27792b = false;
    }

    public void a(MBSplashView mBSplashView, d dVar, c cVar) {
        String requestId;
        if (mBSplashView == null || dVar == null) {
            return;
        }
        String strE = dVar.e();
        String strD = dVar.d();
        CampaignEx campaignExA = dVar.a();
        String strC = dVar.c();
        boolean zF = dVar.f();
        int iB = dVar.b();
        MBSplashWebview splashWebview = mBSplashView.getSplashWebview();
        if (splashWebview == null) {
            return;
        }
        com.mbridge.msdk.splash.signal.b bVar = new com.mbridge.msdk.splash.signal.b(mBSplashView.getContext(), strD, strE);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignExA);
        bVar.a(arrayList);
        bVar.a(zF ? 1 : 0);
        bVar.b(iB);
        mBSplashView.setSplashSignalCommunicationImpl(bVar);
        if (TextUtils.isEmpty(campaignExA.getRequestId())) {
            requestId = campaignExA.getRequestIdNotice();
        } else {
            requestId = campaignExA.getRequestId();
        }
        String requestId2 = splashWebview.getRequestId();
        p0.b("WebViewRenderManager", "CampaignEx RequestId = " + requestId + " WebView RequestId = " + requestId2);
        if (!TextUtils.isEmpty(requestId2) && requestId2.equals(requestId) && (this.f27791a || this.f27792b)) {
            mBSplashView.setH5Ready(true);
            if (cVar != null) {
                cVar.a(1);
                return;
            }
            return;
        }
        b();
        splashWebview.setRequestId(requestId);
        com.mbridge.msdk.splash.report.a.b(strE, campaignExA);
        long jCurrentTimeMillis = System.currentTimeMillis();
        splashWebview.setWebViewListener(new a(cVar, mBSplashView, campaignExA, strE, jCurrentTimeMillis));
        if (!splashWebview.isDestoryed()) {
            splashWebview.loadUrl(strC);
        } else {
            mBSplashView.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignExA, strE, "webview had destory", jCurrentTimeMillis, 3);
        }
    }

    public class a extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f27793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MBSplashView f27794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27795c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f27796d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f27797e;

        public a(c cVar, MBSplashView mBSplashView, CampaignEx campaignEx, String str, long j) {
            this.f27793a = cVar;
            this.f27794b = mBSplashView;
            this.f27795c = campaignEx;
            this.f27796d = str;
            this.f27797e = j;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7) {
            super.a(webView, i7);
            c cVar = this.f27793a;
            if (cVar != null) {
                cVar.a(i7);
            }
            if (i7 == 1) {
                g.this.f27791a = true;
                this.f27794b.setH5Ready(true);
                com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27795c, this.f27796d, "", this.f27797e, 1);
                com.mbridge.msdk.splash.report.a.a(1, "", this.f27796d, this.f27795c);
                return;
            }
            g.this.f27791a = false;
            this.f27794b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "readyState 2", this.f27796d, this.f27795c);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27795c, this.f27796d, "readyState 2", this.f27797e, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            super.a(webView, i7, str, str2);
            c cVar = this.f27793a;
            if (cVar != null) {
                cVar.onError(str);
            }
            g.this.b();
            this.f27794b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "error code:" + i7 + str, this.f27796d, this.f27795c);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27795c, this.f27796d, AbstractC4549a.e(i7, "error code:", str), this.f27797e, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            c cVar = this.f27793a;
            if (cVar != null) {
                cVar.onError(sslError.toString());
            }
            g.this.b();
            this.f27794b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "error url:" + sslError.getUrl(), this.f27796d, this.f27795c);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27795c, this.f27796d, "error url:" + sslError.getUrl(), this.f27797e, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            c cVar = this.f27793a;
            if (cVar != null) {
                cVar.a();
            }
            g.this.f27792b = true;
            if (!this.f27795c.isHasMBTplMark()) {
                this.f27794b.setH5Ready(true);
                com.mbridge.msdk.splash.report.a.a(1, "", this.f27796d, this.f27795c);
                com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27795c, this.f27796d, "", this.f27797e, 1);
            }
            com.mbridge.msdk.splash.signal.c.a(webView);
        }
    }
}
