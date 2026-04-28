package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f26729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f26730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected WindVaneWebView f26731c;

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        this.f26729a = context;
        this.f26731c = windVaneWebView;
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        this.f26730b = obj;
        this.f26731c = windVaneWebView;
    }
}
