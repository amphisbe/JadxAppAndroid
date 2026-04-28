package org.libpag;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
class d extends Handler {

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f35756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f35757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f35758c = false;

        public a(b bVar) {
            this.f35756a = bVar;
        }

        public boolean a(Handler handler, long j) {
            if (!handler.post(this)) {
                return false;
            }
            synchronized (this) {
                if (j > 0) {
                    long jUptimeMillis = SystemClock.uptimeMillis() + j;
                    while (!this.f35757b) {
                        long jUptimeMillis2 = jUptimeMillis - SystemClock.uptimeMillis();
                        if (jUptimeMillis2 <= 0) {
                            this.f35758c = true;
                            return false;
                        }
                        try {
                            wait(jUptimeMillis2);
                        } catch (InterruptedException unused) {
                        }
                    }
                } else {
                    while (!this.f35757b) {
                        try {
                            wait();
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
                return true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f35756a.run();
                synchronized (this) {
                    this.f35757b = true;
                    notifyAll();
                    this.f35756a.a(this.f35758c);
                }
            } catch (Throwable th) {
                synchronized (this) {
                    this.f35757b = true;
                    notifyAll();
                    this.f35756a.a(this.f35758c);
                    throw th;
                }
            }
        }
    }

    public interface b extends Runnable {
        void a(boolean z3);
    }

    public d(Looper looper) {
        super(looper);
    }

    public final boolean a(b bVar, long j) {
        if (bVar == null) {
            throw new IllegalArgumentException("runnable must not be null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("timeout must be non-negative");
        }
        if (Looper.myLooper() != getLooper()) {
            return new a(bVar).a(this, j);
        }
        bVar.run();
        return true;
    }
}
