package com.facebook.ads.internal.dynamicloading;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.ads.internal.util.common.ANActivityLifecycleCallbacksListener;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f19472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MultithreadedBundleWrapper f19474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudienceNetworkAds.InitListener f19475d;

    public a(Context context, MultithreadedBundleWrapper multithreadedBundleWrapper, AudienceNetworkAds.InitListener initListener, boolean z3) {
        this.f19472a = context;
        this.f19473b = z3;
        this.f19474c = multithreadedBundleWrapper;
        this.f19475d = initListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        DynamicLoader dynamicLoader;
        int i7;
        ANActivityLifecycleCallbacksListener.registerActivityCallbacks(this.f19472a);
        synchronized (DynamicLoaderFactory.class) {
            DynamicLoader dynamicLoaderDoMakeLoader = null;
            th = null;
            int i9 = 0;
            while (i9 < 3) {
                try {
                    dynamicLoaderDoMakeLoader = DynamicLoaderFactory.doMakeLoader(this.f19472a, false);
                    break;
                } finally {
                    if (i9 == i7) {
                        try {
                        } catch (Throwable th2) {
                        }
                    }
                }
            }
            dynamicLoader = dynamicLoaderDoMakeLoader;
        }
        DynamicLoaderFactory.doCallInitialize(this.f19472a, dynamicLoader, th, this.f19473b, this.f19474c, this.f19475d);
        DynamicLoaderFactory.sInitializing.set(false);
    }
}
