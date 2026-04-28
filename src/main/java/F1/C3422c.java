package f1;

import A0.A;
import R0.C;
import android.util.Pair;
import java.util.UUID;
import y0.AbstractC4645g;

/* JADX INFO: renamed from: f1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3422c implements InterfaceC3425f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f31706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f31707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31708c;

    public C3422c(long[] jArr, long[] jArr2, long j) {
        this.f31706a = jArr;
        this.f31707b = jArr2;
        if (j == -9223372036854775807L) {
            long j9 = jArr2[jArr2.length - 1];
            UUID uuid = AbstractC4645g.f39107a;
            j = A.v(j9);
        }
        this.f31708c = j;
    }

    public static Pair b(long j, long[] jArr, long[] jArr2) {
        int iF = A.f(jArr, j, true);
        long j9 = jArr[iF];
        long j10 = jArr2[iF];
        int i7 = iF + 1;
        if (i7 == jArr.length) {
            return Pair.create(Long.valueOf(j9), Long.valueOf(j10));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i7] == j9 ? 0.0d : (j - j9) / (r6 - j9)) * (jArr2[i7] - j10))) + j10));
    }

    @Override // f1.InterfaceC3425f
    public final long a() {
        return -1L;
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f31708c;
    }

    @Override // R0.B
    public final R0.A getSeekPoints(long j) {
        Pair pairB = b(AbstractC4645g.c(A.k(j, 0L, this.f31708c)), this.f31707b, this.f31706a);
        C c5 = new C(A.v(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue());
        return new R0.A(c5, c5);
    }

    @Override // f1.InterfaceC3425f
    public final long getTimeUs(long j) {
        long jLongValue = ((Long) b(j, this.f31706a, this.f31707b).second).longValue();
        UUID uuid = AbstractC4645g.f39107a;
        return A.v(jLongValue);
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return true;
    }
}
