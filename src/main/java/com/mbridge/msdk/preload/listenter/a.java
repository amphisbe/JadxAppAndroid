package com.mbridge.msdk.preload.listenter;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class a implements PreloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WeakReference<PreloadListener> f26958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26959b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26960c = false;

    public a(PreloadListener preloadListener) {
        if (preloadListener != null) {
            this.f26958a = new WeakReference<>(preloadListener);
        }
    }

    public boolean a() {
        return this.f26960c;
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public void onPreloadFaild(String str) {
        WeakReference<PreloadListener> weakReference = this.f26958a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f26958a.get().onPreloadFaild(str);
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public void onPreloadSucceed() {
        WeakReference<PreloadListener> weakReference = this.f26958a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f26958a.get().onPreloadSucceed();
    }

    public void a(boolean z3) {
        this.f26960c = z3;
    }
}
