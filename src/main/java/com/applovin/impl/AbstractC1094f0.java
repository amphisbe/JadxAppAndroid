package com.applovin.impl;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.applovin.impl.adview.AppLovinWebViewBase;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.applovin.impl.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1094f0 extends AppLovinWebViewBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f13912b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f13913a;

    public AbstractC1094f0(Context context) {
        super(context);
        this.f13913a = new AtomicReference();
        if (f13912b == null) {
            try {
                WebView.class.getDeclaredMethod("onTouchEvent", MotionEvent.class);
                f13912b = Boolean.TRUE;
            } catch (NoSuchMethodException unused) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "WebView.onTouchEvent() not implemented");
                f13912b = Boolean.FALSE;
            }
        }
    }

    public boolean a() {
        return this.f13913a.get() != null;
    }

    public MotionEvent getAndClearLastClickEvent() {
        return (MotionEvent) this.f13913a.getAndSet(null);
    }

    public MotionEvent getLastClickEvent() {
        return (MotionEvent) this.f13913a.get();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f13913a.set(MotionEvent.obtain(motionEvent));
        if (f13912b.booleanValue()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }
}
