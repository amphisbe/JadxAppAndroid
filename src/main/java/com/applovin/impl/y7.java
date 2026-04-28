package com.applovin.impl;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class y7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f16383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f16384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebView f16385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f16387e = Collections.synchronizedSet(new HashSet());

    public class a extends h4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f16388a;

        public a(boolean z3) {
            this.f16388a = z3;
        }

        @Override // com.applovin.impl.h4
        public Map a() {
            return CollectionUtils.hashMap("name", "WebTrackerManagerWebViewClient");
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (this.f16388a) {
                com.applovin.impl.sdk.o unused = y7.this.f16384b;
                if (com.applovin.impl.sdk.o.a()) {
                    y7.this.f16384b.a("WebTrackerManager", "Successfully initialized web view for postbacks");
                }
                y7.this.f16386d = true;
            }
        }

        @Override // com.applovin.impl.h4, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView == y7.this.f16385c) {
                AppLovinSdkUtils.runOnUiThread(new M(this, 2));
            } else {
                y7.this.b(webView);
            }
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            y7.this.f16385c.destroy();
            y7.this.f16385c = null;
        }
    }

    public y7(com.applovin.impl.sdk.k kVar) {
        this.f16383a = kVar;
        this.f16384b = kVar.O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        WebView webViewA = a(str);
        if (webViewA != null) {
            this.f16387e.add(webViewA);
            AppLovinSdkUtils.runOnUiThreadDelayed(new E(25, this, webViewA), ((Integer) this.f16383a.a(l4.f14295E2)).intValue());
        } else if (com.applovin.impl.sdk.o.a()) {
            this.f16384b.b("WebTrackerManager", "Failed to fire tracker since web view could not be created");
        }
    }

    public void b() {
        AppLovinSdkUtils.runOnUiThread(new M(this, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        WebView webViewA = a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>", true);
        this.f16385c = webViewA;
        if (webViewA == null && com.applovin.impl.sdk.o.a()) {
            this.f16384b.b("WebTrackerManager", "Failed to preload postback web view");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.applovin.impl.sdk.network.e eVar, AppLovinPostbackListener appLovinPostbackListener) {
        String strAppendQueryParameters = StringUtils.appendQueryParameters(eVar.f(), eVar.i(), ((Boolean) this.f16383a.a(l4.a3)).booleanValue());
        if (this.f16385c == null) {
            WebView webViewA = a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>", true);
            this.f16385c = webViewA;
            if (webViewA == null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16384b.b("WebTrackerManager", "Failed to fire postback since web view could not be created");
                }
                appLovinPostbackListener.onPostbackFailure(strAppendQueryParameters, -1);
                return;
            }
        }
        if (c() && !this.f16386d) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16384b.b("WebTrackerManager", "Failed to fire postback since web view was not initialized in time");
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("top_main_method", "firePostback");
            mapHashMap.put("url", strAppendQueryParameters);
            this.f16383a.E().d(y1.f16297F0, mapHashMap);
            appLovinPostbackListener.onPostbackFailure(strAppendQueryParameters, -1);
            return;
        }
        b8.a(this.f16385c, AbstractC4549a.g("al_firePostback('", strAppendQueryParameters, "')"));
        appLovinPostbackListener.onPostbackSuccess(strAppendQueryParameters);
    }

    public void a(com.applovin.impl.sdk.network.e eVar, AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread(new F0.F(23, this, eVar, appLovinPostbackListener));
    }

    private WebView a(String str) {
        return a(str, false);
    }

    private WebView a(String str, boolean z3) {
        a7.b();
        WebView webViewB = a7.b(com.applovin.impl.sdk.k.o(), "web tracker");
        if (webViewB == null) {
            return null;
        }
        webViewB.getSettings().setJavaScriptEnabled(true);
        webViewB.setWebViewClient(new a(z3 && c()));
        webViewB.loadData("<html><head><link rel=\"icon\" href=\"data:,\">" + str + "</head><body></body></html>", "text/html", "UTF-8");
        return webViewB;
    }

    private boolean c() {
        return ((Boolean) this.f16383a.a(l4.f14332J2)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(WebView webView) {
        if (webView == null || !this.f16387e.remove(webView)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new H(webView, 1));
    }

    public void b(String str) {
        if (!AppLovinSdkUtils.isValidString(str)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16384b.b("WebTrackerManager", "Failed to fire tracker due to empty script string");
            }
        } else {
            if (!str.startsWith("<script")) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16384b.b("WebTrackerManager", "Failed to fire tracker due to improperly formatted script tag");
                    return;
                }
                return;
            }
            AppLovinSdkUtils.runOnUiThread(new E(24, this, str));
        }
    }
}
