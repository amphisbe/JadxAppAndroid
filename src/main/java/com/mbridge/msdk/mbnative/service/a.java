package com.mbridge.msdk.mbnative.service;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbnative.controller.NativeController;
import com.mbridge.msdk.mbnative.controller.d;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeController f26579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f26580b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.mbnative.listener.a f26581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NativeListener.NativeTrackingListener f26582d;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.service.a$a, reason: collision with other inner class name */
    public class RunnableC0240a implements Runnable {
        public RunnableC0240a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f();
        }
    }

    public a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f26581c.onAdLoadError("current request is loading");
        this.f26581c.b();
    }

    public static void preload(Map<String, Object> map, int i7) {
        p0.c("NativeProvider", "native provider preload");
        new d().a(map, i7);
    }

    public void b(View view, Campaign campaign) {
        p0.c("NativeProvider", "native provider unregisterView");
        NativeController nativeController = this.f26579a;
        if (nativeController == null) {
            return;
        }
        nativeController.b(campaign, view);
    }

    public String c() {
        NativeController nativeController = this.f26579a;
        return nativeController != null ? nativeController.g() : "";
    }

    public void d() {
        a(0, "");
    }

    public void e() {
        a(1, "");
    }

    public void g() {
        try {
            this.f26579a.i();
        } catch (Exception unused) {
            p0.b("NativeProvider", "release failed");
        }
    }

    public void a(com.mbridge.msdk.mbnative.listener.a aVar) {
        this.f26581c = aVar;
    }

    public a(com.mbridge.msdk.mbnative.listener.a aVar, NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f26581c = aVar;
        this.f26582d = nativeTrackingListener;
    }

    public void a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f26582d = nativeTrackingListener;
    }

    public void a(Context context, Resources resources, Map<String, Object> map) {
        this.f26579a = new NativeController(this.f26581c, this.f26582d, map, context);
    }

    public void b(View view, List<View> list, Campaign campaign) {
        p0.c("NativeProvider", "native provider unregisterView");
        NativeController nativeController = this.f26579a;
        if (nativeController == null) {
            return;
        }
        nativeController.b(campaign, view, list);
    }

    public void a(String str) {
        a(0, str);
    }

    public void a() {
        try {
            this.f26579a.d();
        } catch (Exception unused) {
            p0.b("NativeProvider", "clear cache failed");
        }
    }

    public String b() {
        NativeController nativeController = this.f26579a;
        if (nativeController != null) {
            return nativeController.e();
        }
        return "";
    }

    public void a(View view, List<View> list, Campaign campaign) {
        NativeController nativeController = this.f26579a;
        if (nativeController == null) {
            return;
        }
        nativeController.a(campaign, view, list);
    }

    public void a(View view, Campaign campaign) {
        p0.c("NativeProvider", "native provider registerView");
        NativeController nativeController = this.f26579a;
        if (nativeController == null) {
            return;
        }
        nativeController.a(campaign, view);
    }

    private void a(int i7, String str) {
        if (this.f26579a != null) {
            com.mbridge.msdk.mbnative.listener.a aVar = this.f26581c;
            if (aVar != null && aVar.a()) {
                if (u0.h()) {
                    f();
                    return;
                } else {
                    this.f26580b.post(new RunnableC0240a());
                    return;
                }
            }
            com.mbridge.msdk.mbnative.listener.a aVar2 = this.f26581c;
            if (aVar2 != null) {
                aVar2.b();
            }
            this.f26579a.a(i7, str);
        }
    }
}
