package com.bytedance.sdk.component.CjQ.ZAy;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.uH;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class ed extends uH implements JXf {
    private final HandlerThread ed;

    public ed(HandlerThread handlerThread, uH.ZAy zAy) {
        super(handlerThread.getLooper(), zAy);
        this.ed = handlerThread;
    }

    @Override // com.bytedance.sdk.component.CjQ.ZAy.JXf
    public void ZAy() {
        removeCallbacksAndMessages(null);
        WeakReference<uH.ZAy> weakReference = this.ZAy;
        if (weakReference != null) {
            weakReference.clear();
            this.ZAy = null;
        }
    }

    public void ed() {
        HandlerThread handlerThread = this.ed;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public void ZAy(uH.ZAy zAy) {
        this.ZAy = new WeakReference<>(zAy);
    }
}
