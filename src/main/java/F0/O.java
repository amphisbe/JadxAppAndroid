package F0;

import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0458e f2684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f2685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B8.c f2686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Looper f2689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2692i;

    public O(B b8, AbstractC0458e abstractC0458e, y0.X x3, int i7, B8.c cVar, Looper looper) {
        this.f2685b = b8;
        this.f2684a = abstractC0458e;
        this.f2689f = looper;
        this.f2686c = cVar;
    }

    public final synchronized void a(long j) {
        boolean z3;
        A0.b.g(this.f2690g);
        A0.b.g(this.f2689f.getThread() != Thread.currentThread());
        this.f2686c.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        while (true) {
            z3 = this.f2692i;
            if (z3 || j <= 0) {
                break;
            }
            this.f2686c.getClass();
            wait(j);
            this.f2686c.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z3) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z3) {
        this.f2691h = z3 | this.f2691h;
        this.f2692i = true;
        notifyAll();
    }

    public final void c() {
        A0.b.g(!this.f2690g);
        this.f2690g = true;
        B b8 = this.f2685b;
        synchronized (b8) {
            if (!b8.f2609y && b8.f2595i.isAlive()) {
                b8.f2594h.a(14, this).b();
                return;
            }
            Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            b(false);
        }
    }
}
