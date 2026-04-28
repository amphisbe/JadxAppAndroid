package com.bytedance.sdk.component.JEb;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.JEb.ZAy;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends WebViewClient {
    private final List<String> JXf;
    private final WebViewClient ZAy;
    private final ZAy.InterfaceC0075ZAy ed;

    public qQ(ZAy.InterfaceC0075ZAy interfaceC0075ZAy, WebViewClient webViewClient, List<String> list) {
        this.ed = interfaceC0075ZAy;
        this.ZAy = webViewClient;
        this.JXf = list;
    }

    private int ZAy(WebView webView) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                return webBackForwardListCopyBackForwardList.getCurrentIndex() + 1;
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.ZAy.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ZAy.InterfaceC0075ZAy interfaceC0075ZAy = this.ed;
        if (interfaceC0075ZAy != null) {
            interfaceC0075ZAy.ZAy(ZAy(webView));
        }
        this.ZAy.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.ZAy.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.ZAy.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.ZAy.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.ZAy.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return this.ZAy.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ZAy.InterfaceC0075ZAy interfaceC0075ZAy = this.ed;
        if (interfaceC0075ZAy != null) {
            interfaceC0075ZAy.ZAy();
        }
        return this.ZAy.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i7, String str, String str2) {
        this.ZAy.onReceivedError(webView, i7, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        ZAy.InterfaceC0075ZAy interfaceC0075ZAy;
        if (ed.ZAy(this.JXf, webResourceRequest.getUrl().toString()) && (interfaceC0075ZAy = this.ed) != null) {
            interfaceC0075ZAy.ZAy();
        }
        return this.ZAy.shouldInterceptRequest(webView, webResourceRequest);
    }
}
