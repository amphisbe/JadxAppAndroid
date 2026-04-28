package com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI;

import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements SurfaceHolder.Callback {
    private final WeakReference<SurfaceHolder.Callback> ZAy;

    public HFI(SurfaceHolder.Callback callback) {
        this.ZAy = new WeakReference<>(callback);
    }

    public SurfaceHolder.Callback ZAy() {
        return this.ZAy.get();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i9, int i10) {
        SurfaceHolder.Callback callback = this.ZAy.get();
        if (callback != null) {
            callback.surfaceChanged(surfaceHolder, i7, i9, i10);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = this.ZAy.get();
        if (callback != null) {
            callback.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = this.ZAy.get();
        if (callback != null) {
            callback.surfaceDestroyed(surfaceHolder);
        }
    }
}
