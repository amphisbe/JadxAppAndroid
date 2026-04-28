package com.bytedance.sdk.component.adexpress.ys;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.ZAy.zJF;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private WeakReference<zJF> ZAy;

    public pc(zJF zjf) {
        this.ZAy = new WeakReference<>(zjf);
    }

    public void ZAy(zJF zjf) {
        this.ZAy = new WeakReference<>(zjf);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<zJF> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().invokeMethod(str);
    }
}
