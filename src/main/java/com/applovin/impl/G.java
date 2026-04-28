package com.applovin.impl;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebView f13399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f13400c;

    public /* synthetic */ G(WebView webView, String str, int i7) {
        this.f13398a = i7;
        this.f13399b = webView;
        this.f13400c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13398a) {
            case 0:
                this.f13399b.loadUrl(this.f13400c);
                break;
            default:
                this.f13399b.evaluateJavascript(this.f13400c, null);
                break;
        }
    }
}
