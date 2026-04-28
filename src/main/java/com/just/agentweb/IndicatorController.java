package com.just.agentweb;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public interface IndicatorController {
    void finish();

    BaseIndicatorSpec offerIndicator();

    void progress(WebView webView, int i7);

    void setProgress(int i7);

    void showIndicator();
}
