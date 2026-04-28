package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class d0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f25880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f25881b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f25882a;

        public a(Runnable runnable) {
            this.f25882a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f25882a.run();
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("LimitExecutor", e2.getMessage());
                }
            } finally {
                d0.this.a();
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        try {
            if (this.f25880a == null) {
                this.f25880a = a(runnable);
                b0.a().execute(this.f25880a);
            } else if (this.f25881b == null) {
                this.f25881b = a(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private Runnable a(Runnable runnable) {
        return new a(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        Runnable runnable = this.f25881b;
        this.f25880a = runnable;
        this.f25881b = null;
        if (runnable != null) {
            b0.a().execute(this.f25880a);
        }
    }
}
