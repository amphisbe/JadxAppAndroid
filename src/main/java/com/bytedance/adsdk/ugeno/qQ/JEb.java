package com.bytedance.adsdk.ugeno.qQ;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends Handler {
    private final WeakReference<ZAy> ZAy;

    public interface ZAy {
        void ZAy(Message message);
    }

    public JEb(Looper looper, ZAy zAy) {
        super(looper);
        this.ZAy = new WeakReference<>(zAy);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        ZAy zAy = this.ZAy.get();
        if (zAy == null || message == null) {
            return;
        }
        zAy.ZAy(message);
    }
}
