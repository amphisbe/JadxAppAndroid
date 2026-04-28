package com.applovin.impl.adview;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.b7;
import com.applovin.impl.e7;
import com.applovin.impl.h4;
import com.applovin.impl.l4;
import com.applovin.impl.n7;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAdSize;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c extends h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f13620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f13621c;

    public c(a aVar, com.applovin.impl.sdk.k kVar) {
        this.f13619a = kVar;
        this.f13620b = kVar.O();
        this.f13621c = aVar;
    }

    private void b() {
        this.f13621c.z();
    }

    private void c() {
        this.f13621c.a();
    }

    @Override // com.applovin.impl.h4
    public Map a() {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("name", "AdWebViewClient");
        mapHashMap.putAll(a2.a((AppLovinAdImpl) this.f13621c.g()));
        return mapHashMap;
    }

    public a d() {
        return this.f13621c;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        if (com.applovin.impl.sdk.o.a()) {
            this.f13620b.d("AdWebView", "Loaded resource: " + str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (com.applovin.impl.sdk.o.a()) {
            this.f13620b.d("AdWebView", "Loaded URL: " + str);
        }
        this.f13621c.a(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        com.applovin.impl.sdk.ad.b bVarG = this.f13621c.g();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13620b.b("AdWebView", "Received HTTP error: " + webResourceResponse + "for url: " + webResourceRequest.getUrl() + " and ad: " + bVarG);
        }
        if (a7.a(webResourceRequest.getUrl().toString(), this.f13619a)) {
            this.f13619a.E().a("adWebViewReceivedHttpError", webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        com.applovin.impl.sdk.ad.b bVarG = this.f13621c.g();
        String str = "Received SSL error: " + sslError;
        if (com.applovin.impl.sdk.o.a()) {
            this.f13620b.b("AdWebView", str + " for ad: " + bVarG);
        }
    }

    @Override // com.applovin.impl.h4, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.render_process_gone"), null);
        com.applovin.impl.sdk.ad.b bVarG = this.f13621c.g();
        com.applovin.impl.sdk.o.h("AdWebView", "Render process gone for ad: " + bVarG + ". Process did crash: " + renderProcessGoneDetail.didCrash());
        boolean zOnRenderProcessGone = super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (((Boolean) this.f13619a.a(l4.f14564q5)).booleanValue()) {
            a(webView, renderProcessGoneDetail, bVarG);
        }
        return zOnRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            return a(webView, url.toString());
        }
        if (!com.applovin.impl.sdk.o.a()) {
            return false;
        }
        this.f13620b.b("AdWebView", "No url found for request");
        return false;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i7, String str, String str2) {
        super.onReceivedError(webView, i7, str, str2);
        com.applovin.impl.sdk.ad.b bVarG = this.f13621c.g();
        StringBuilder sbP = Z1.a.p(i7, "Received error with error code: ", " with description \\'", str, "\\' for URL: ");
        sbP.append(str2);
        String string = sbP.toString();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13620b.b("AdWebView", string + " for ad: " + bVarG);
        }
        if (a7.a(str2, this.f13619a)) {
            this.f13619a.E().a("adWebViewReceivedError", str2, i7, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.webkit.WebView r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 705
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.adview.c.a(android.webkit.WebView, java.lang.String):boolean");
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return a(webView, str);
    }

    private void a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail, com.applovin.impl.sdk.ad.b bVar) {
        if (renderProcessGoneDetail.didCrash() && ((Boolean) this.f13619a.a(l4.f14610w5)).booleanValue()) {
            throw new RuntimeException(Z1.a.l("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: ", bVar != null ? String.valueOf(bVar.getAdIdNumber()) : "null"));
        }
        if (webView == null || !webView.equals(this.f13621c.f())) {
            return;
        }
        this.f13621c.b();
        AppLovinAdSize appLovinAdSizeK = this.f13621c.k();
        if (a7.a(appLovinAdSizeK)) {
            this.f13621c.a(appLovinAdSizeK);
            this.f13621c.F();
        }
    }

    private boolean a(boolean z3, com.applovin.impl.sdk.ad.b bVar, Uri uri) {
        if (z3) {
            return false;
        }
        boolean zH1 = bVar.h1();
        a(uri, zH1, bVar, this.f13619a);
        return zH1;
    }

    private static void a(Uri uri, boolean z3, com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar) {
        if (kVar.c(l4.f14541n6).contains(uri.getScheme())) {
            return;
        }
        kVar.E().d(y1.f16343p0, a(bVar, uri, z3));
    }

    private static Map a(com.applovin.impl.sdk.ad.b bVar, Uri uri, boolean z3) {
        Map mapA = a2.a((AppLovinAdImpl) bVar);
        CollectionUtils.putStringIfValid("url", uri.toString(), mapA);
        CollectionUtils.putStringIfValid("is_blocked_auto_redirect", String.valueOf(z3), mapA);
        return mapA;
    }

    private void a(MotionEvent motionEvent) {
        this.f13621c.a(motionEvent);
    }

    private void a(b7 b7Var, b bVar) {
        a(b7Var, bVar, (Bundle) null);
    }

    private void a(b7 b7Var, b bVar, Bundle bundle) {
        e7 e7VarO1 = b7Var.o1();
        if (e7VarO1 != null) {
            n7.a(e7VarO1.b(), this.f13621c.j());
            a(bVar, e7VarO1.c(), bundle);
        }
    }

    private void a(b bVar, Uri uri) {
        a(bVar, uri, (Bundle) null);
    }

    private void a(b bVar, Uri uri, Bundle bundle) {
        com.applovin.impl.sdk.ad.b currentAd = bVar.getCurrentAd();
        AppLovinAdView appLovinAdViewI = this.f13621c.i();
        if (appLovinAdViewI != null && currentAd != null) {
            if (currentAd instanceof b7) {
                ((b7) currentAd).getAdEventTracker().v();
            }
            this.f13621c.a(currentAd, appLovinAdViewI, uri, bVar.getAndClearLastClickEvent(), bundle);
        } else if (com.applovin.impl.sdk.o.a()) {
            this.f13620b.b("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
        }
    }

    private void a(Uri uri) {
        String strL;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("success", false);
        String queryParameter = uri.getQueryParameter("type");
        if (booleanQueryParameter) {
            strL = Z1.a.l("Tracked event: ", queryParameter);
        } else {
            strL = Z1.a.l("Failed to track event: ", queryParameter);
        }
        a7.a(strL, com.applovin.impl.sdk.k.o());
    }
}
