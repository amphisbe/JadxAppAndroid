package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class uH extends Handler {
    protected WeakReference<ZAy> ZAy;

    public interface ZAy {
        void ZAy(Message message);
    }

    public uH(ZAy zAy) {
        if (zAy != null) {
            this.ZAy = new WeakReference<>(zAy);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        ZAy zAy;
        WeakReference<ZAy> weakReference = this.ZAy;
        if (weakReference == null || (zAy = weakReference.get()) == null || message == null) {
            return;
        }
        zAy.ZAy(message);
    }

    public uH(Looper looper, ZAy zAy) {
        super(looper);
        if (zAy != null) {
            this.ZAy = new WeakReference<>(zAy);
        }
    }
}
