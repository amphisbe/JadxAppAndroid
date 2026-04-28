package A0;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f78a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f79b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f80c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal f81d = new ThreadLocal();

    public y(long j) {
        d(j);
    }

    public final synchronized long a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (this.f79b == -9223372036854775807L) {
                long jLongValue = this.f78a;
                if (jLongValue == 9223372036854775806L) {
                    Long l9 = (Long) this.f81d.get();
                    l9.getClass();
                    jLongValue = l9.longValue();
                }
                this.f79b = jLongValue - j;
                notifyAll();
            }
            this.f80c = j;
            return j + this.f79b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j9 = this.f80c;
            if (j9 != -9223372036854775807L) {
                long j10 = (j9 * 90000) / 1000000;
                long j11 = (4294967296L + j10) / 8589934592L;
                long j12 = ((j11 - 1) * 8589934592L) + j;
                long j13 = (j11 * 8589934592L) + j;
                j = Math.abs(j12 - j10) < Math.abs(j13 - j10) ? j12 : j13;
            }
            return a((j * 1000000) / 90000);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c() {
        long j;
        j = this.f78a;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            j = -9223372036854775807L;
        }
        return j;
    }

    public final synchronized void d(long j) {
        this.f78a = j;
        this.f79b = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f80c = -9223372036854775807L;
    }
}
