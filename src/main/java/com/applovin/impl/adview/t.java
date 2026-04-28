package com.applovin.impl.adview;

import android.view.KeyEvent;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f13664b;

    public /* synthetic */ t(KeyEvent.Callback callback, int i7) {
        this.f13663a = i7;
        this.f13664b = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13663a) {
            case 0:
                ((f) this.f13664b).e();
                break;
            case 1:
                ((f) this.f13664b).f();
                break;
            default:
                a.a((WebView) this.f13664b);
                break;
        }
    }
}
