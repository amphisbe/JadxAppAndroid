package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.runtime.m;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f12855b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f12856a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12857c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f12858d;

    public c(b bVar) {
        Runnable runnable = new Runnable() { // from class: com.apm.insight.b.c.1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (c.this.f12857c) {
                    return;
                }
                c.this.f12856a.d();
                long unused = c.f12855b = SystemClock.uptimeMillis();
                if (com.apm.insight.runtime.i.a().b()) {
                    m.a().a(c.this.f12858d, 500L);
                } else {
                    m.a().a(c.this.f12858d, 500L);
                }
                com.apm.insight.runtime.b.a(c.f12855b);
            }
        };
        this.f12858d = runnable;
        this.f12856a = bVar;
        m.a().a(runnable, 5000L);
    }

    public static boolean c() {
        return SystemClock.uptimeMillis() - f12855b <= MBInterstitialActivity.WEB_LOAD_TIME;
    }

    public final void b() {
        this.f12857c = true;
    }

    public final void a() {
        if (this.f12857c) {
            return;
        }
        m.a().a(this.f12858d, 5000L);
    }
}
