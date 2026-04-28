package com.just.agentweb;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public class LollipopFixedWebView extends WebView {
    public LollipopFixedWebView(Context context) {
        super(getFixedContext(context));
    }

    public static Context getFixedContext(Context context) {
        return context;
    }

    public LollipopFixedWebView(Context context, AttributeSet attributeSet) {
        super(getFixedContext(context), attributeSet);
    }

    public LollipopFixedWebView(Context context, AttributeSet attributeSet, int i7) {
        super(getFixedContext(context), attributeSet, i7);
    }

    public LollipopFixedWebView(Context context, AttributeSet attributeSet, int i7, int i9) {
        super(getFixedContext(context), attributeSet, i7, i9);
    }

    public LollipopFixedWebView(Context context, AttributeSet attributeSet, int i7, boolean z3) {
        super(getFixedContext(context), attributeSet, i7, z3);
    }
}
