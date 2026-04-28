package com.bytedance.sdk.component.JEb;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.JEb.HFI;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ys extends WebView {
    private JXf HFI;
    private boolean JXf;
    public long ZAy;
    private final HashSet<String> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18144pc;
    private boolean ys;

    public ys(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ed = new HashSet<>();
        this.ZAy = System.currentTimeMillis();
        ZAy();
    }

    private void ZAy() {
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new HFI.ZAy());
    }

    private void ed() {
        if (this.JXf) {
            return;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        Iterator<String> it = this.ed.iterator();
        while (it.hasNext()) {
            super.removeJavascriptInterface(it.next());
        }
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        toString();
        if (this.JXf || this.ys) {
            return;
        }
        super.addJavascriptInterface(obj, str);
        this.ed.add(str);
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z3) {
        if (this.JXf || this.ys) {
            return;
        }
        super.clearCache(z3);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.JXf) {
            return;
        }
        this.JXf = true;
        ed();
        super.destroy();
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.JXf && !this.ys) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            valueCallback.onReceiveValue("");
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (this.JXf || this.ys) {
            return;
        }
        super.goBack();
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i7) {
        if (this.JXf || this.ys) {
            return;
        }
        super.goBackOrForward(i7);
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (this.JXf || this.ys) {
            return;
        }
        super.goForward();
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.JXf || this.ys) {
            return;
        }
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (this.JXf || this.ys) {
            return;
        }
        try {
            super.loadUrl(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError unused) {
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.f18144pc) {
            destroy();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.JXf || this.ys) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        if (this.JXf || this.ys) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i7, i9);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (this.JXf || this.ys) {
            return;
        }
        try {
            super.onPause();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (this.JXf || this.ys) {
            return;
        }
        try {
            super.onResume();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (this.JXf || this.ys) {
            return;
        }
        super.pauseTimers();
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (this.JXf || this.ys) {
            return;
        }
        super.reload();
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (this.JXf || this.ys) {
            return;
        }
        super.removeJavascriptInterface(str);
        this.ed.remove(str);
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (this.JXf || this.ys) {
            return;
        }
        super.resumeTimers();
    }

    public void setDestroyOnDetached(boolean z3) {
        this.f18144pc = z3;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        JXf jXf = this.HFI;
        if (jXf == null) {
            super.setOnTouchListener(onTouchListener);
        } else {
            jXf.ZAy(onTouchListener);
            super.setOnTouchListener(this.HFI);
        }
    }

    public void setRecycler(boolean z3) {
        this.ys = z3;
    }

    public void setTouchListenerProxy(JXf jXf) {
        this.HFI = jXf;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (this.JXf || this.ys) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (this.JXf || this.ys) {
            return;
        }
        try {
            super.loadUrl(str, map);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError unused) {
        }
    }

    public ys(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.ed = new HashSet<>();
        this.ZAy = System.currentTimeMillis();
        ZAy();
    }
}
