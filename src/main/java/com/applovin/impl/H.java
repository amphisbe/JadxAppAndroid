package com.applovin.impl;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebView f13405b;

    public /* synthetic */ H(WebView webView, int i7) {
        this.f13404a = i7;
        this.f13405b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13404a) {
            case 0:
                b8.a(this.f13405b);
                break;
            default:
                this.f13405b.destroy();
                break;
        }
    }
}
