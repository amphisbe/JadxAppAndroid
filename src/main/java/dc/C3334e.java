package dc;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dc.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3334e extends L {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f31214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Condition f31215i;
    public static final long j;
    public static final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static C3334e f31216l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3334e f31218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f31219g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f31214h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        f31215i = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        j = millis;
        k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        long j9 = this.f31203c;
        boolean z3 = this.f31201a;
        if (j9 != 0 || z3) {
            ReentrantLock reentrantLock = f31214h;
            reentrantLock.lock();
            try {
                if (this.f31217e) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f31217e = true;
                if (f31216l == null) {
                    f31216l = new C3334e();
                    C3331b c3331b = new C3331b("Okio Watchdog");
                    c3331b.setDaemon(true);
                    c3331b.start();
                }
                long jNanoTime = System.nanoTime();
                if (j9 != 0 && z3) {
                    this.f31219g = Math.min(j9, c() - jNanoTime) + jNanoTime;
                } else if (j9 != 0) {
                    this.f31219g = j9 + jNanoTime;
                } else {
                    if (!z3) {
                        throw new AssertionError();
                    }
                    this.f31219g = c();
                }
                long j10 = this.f31219g - jNanoTime;
                C3334e c3334e = f31216l;
                Intrinsics.checkNotNull(c3334e);
                while (true) {
                    C3334e c3334e2 = c3334e.f31218f;
                    if (c3334e2 == null) {
                        break;
                    }
                    Intrinsics.checkNotNull(c3334e2);
                    if (j10 < c3334e2.f31219g - jNanoTime) {
                        break;
                    }
                    c3334e = c3334e.f31218f;
                    Intrinsics.checkNotNull(c3334e);
                }
                this.f31218f = c3334e.f31218f;
                c3334e.f31218f = this;
                if (c3334e == f31216l) {
                    f31215i.signal();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean i() {
        ReentrantLock reentrantLock = f31214h;
        reentrantLock.lock();
        try {
            if (!this.f31217e) {
                return false;
            }
            this.f31217e = false;
            C3334e c3334e = f31216l;
            while (c3334e != null) {
                C3334e c3334e2 = c3334e.f31218f;
                if (c3334e2 == this) {
                    c3334e.f31218f = this.f31218f;
                    this.f31218f = null;
                    return false;
                }
                c3334e = c3334e2;
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void j() {
    }
}
