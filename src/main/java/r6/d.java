package R6;

import P6.k;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import r6.C4350b;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7062d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f7063e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f7064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7066c;

    public d() {
        if (C4350b.f36974b == null) {
            Pattern pattern = k.f6376c;
            C4350b.f36974b = new C4350b();
        }
        C4350b c4350b = C4350b.f36974b;
        if (k.f6377d == null) {
            k.f6377d = new k(c4350b);
        }
        this.f7064a = k.f6377d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean a() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f7066c     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1b
            P6.k r0 = r4.f7064a     // Catch: java.lang.Throwable -> L19
            r6.b r0 = r0.f6378a     // Catch: java.lang.Throwable -> L19
            r0.getClass()     // Catch: java.lang.Throwable -> L19
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            long r2 = r4.f7065b     // Catch: java.lang.Throwable -> L19
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L17
            goto L1b
        L17:
            r0 = 0
            goto L1c
        L19:
            r0 = move-exception
            goto L1e
        L1b:
            r0 = 1
        L1c:
            monitor-exit(r4)
            return r0
        L1e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.d.a():boolean");
    }

    public final synchronized void b(int i7) {
        long jMin;
        if ((i7 >= 200 && i7 < 300) || i7 == 401 || i7 == 404) {
            synchronized (this) {
                this.f7066c = 0;
            }
            return;
        }
        this.f7066c++;
        synchronized (this) {
            if (i7 == 429 || (i7 >= 500 && i7 < 600)) {
                double dPow = Math.pow(2.0d, this.f7066c);
                this.f7064a.getClass();
                jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f7063e);
            } else {
                jMin = f7062d;
            }
            this.f7064a.f6378a.getClass();
            this.f7065b = System.currentTimeMillis() + jMin;
        }
        return;
    }
}
