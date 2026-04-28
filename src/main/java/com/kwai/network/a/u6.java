package com.kwai.network.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class u6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<String, WeakReference<a>> f23372a = new ConcurrentHashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HandlerThread f23373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Handler f23374b;

        public a(String str) {
            HandlerThread handlerThread = new HandlerThread(TextUtils.isEmpty(str) ? "ksad-HT" : Z1.a.l("ksad-", str));
            this.f23373a = handlerThread;
            handlerThread.start();
            this.f23374b = new Handler(this.f23373a.getLooper());
        }
    }

    public static synchronized Handler a() {
        a aVar;
        try {
            WeakReference<a> weakReference = f23372a.get("commonHT");
            if (weakReference == null || weakReference.get() == null) {
                a aVar2 = new a("commonHT");
                f23372a.put("commonHT", new WeakReference<>(aVar2));
                aVar = aVar2;
            } else {
                aVar = weakReference.get();
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar.f23374b;
    }
}
