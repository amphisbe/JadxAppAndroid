package com.bytedance.sdk.component.adexpress.ys;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private WeakReference<ed> ZAy;

    public JXf(ed edVar) {
        this.ZAy = new WeakReference<>(edVar);
    }

    public void ZAy(ed edVar) {
        this.ZAy = new WeakReference<>(edVar);
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get();
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<ed> weakReference = this.ZAy;
        return (weakReference == null || weakReference.get() == null) ? "" : this.ZAy.get().adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<ed> weakReference = this.ZAy;
        return (weakReference == null || weakReference.get() == null) ? "" : this.ZAy.get().appInfo();
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().changeVideoState(str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().clickEvent(str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().dynamicTrack(str);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<ed> weakReference = this.ZAy;
        return (weakReference == null || weakReference.get() == null) ? "" : this.ZAy.get().getCurrentVideoState();
    }

    @JavascriptInterface
    public String getData(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        return (weakReference == null || weakReference.get() == null) ? "" : this.ZAy.get().getData(str);
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<ed> weakReference = this.ZAy;
        return (weakReference == null || weakReference.get() == null) ? "" : this.ZAy.get().getTemplateInfo();
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().initRenderFinish();
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().muteVideo(str);
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().renderDidFinish(str);
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().ZAy(str);
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().skipVideo();
    }

    @JavascriptInterface
    public void videoFrameChanged(String str) {
        WeakReference<ed> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().videoFrameChanged(str);
    }
}
