package com.mbridge.msdk.mbbanner.view;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.mbridge.msdk.mbsignalcommon.base.b;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26350c = "BannerWebViewClient";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f26351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List<CampaignEx> f26352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.mbridge.msdk.mbbanner.common.listener.a f26353f;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.view.a$a, reason: collision with other inner class name */
    public class C0235a implements ValueCallback<String> {
        public C0235a() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
        }
    }

    public a(String str, List<CampaignEx> list, com.mbridge.msdk.mbbanner.common.listener.a aVar) {
        this.f26351d = str;
        this.f26352e = list;
        this.f26353f = aVar;
    }

    private void a(WebView webView, String str) {
        webView.evaluateJavascript(str, new C0235a());
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        CampaignEx campaignEx;
        super.onPageStarted(webView, str, bitmap);
        try {
            a(webView, WebViewJsUtil.JS_URL_PREFIX + com.mbridge.msdk.setting.util.a.a().b());
            List<CampaignEx> list = this.f26352e;
            if (list == null || list.isEmpty() || (campaignEx = this.f26352e.get(0)) == null || !campaignEx.isActiveOm()) {
                return;
            }
            a(webView, WebViewJsUtil.JS_URL_PREFIX + MBridgeConstans.OMID_JS_SERVICE_CONTENT);
        } catch (Throwable th) {
            p0.b("BannerWebViewClient", "onPageStarted", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.b, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            p0.b("BannerWebViewClient", "Use html to open url.");
            BaseWebView baseWebView = (BaseWebView) webView;
            if (System.currentTimeMillis() - baseWebView.lastTouchTime > com.mbridge.msdk.click.utils.a.f24588d && com.mbridge.msdk.click.utils.a.a(this.f26352e.get(0), baseWebView.getUrl(), com.mbridge.msdk.click.utils.a.f24586b)) {
                return false;
            }
            if (this.f26352e.size() > 1) {
                c.m().d().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26353f;
            if (aVar != null) {
                aVar.a(false, str);
            }
            return true;
        } catch (Throwable th) {
            p0.b("BannerWebViewClient", "shouldOverrideUrlLoading", th);
            return false;
        }
    }
}
