package com.facebook.ads.redexgen.core;

import android.util.Pair;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.MlltFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C13347s implements InterfaceC2688kk {
    public final long A00;
    public final long[] A01;
    public final long[] A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Long, Long> A00(long j, long[] jArr, long[] jArr2) {
        int iA0L = AbstractC12384a.A0L(jArr, j, true, true);
        long j9 = jArr[iA0L];
        long j10 = jArr2[iA0L];
        int i7 = iA0L + 1;
        if (i7 == jArr.length) {
            return Pair.create(Long.valueOf(j9), Long.valueOf(j10));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr2[i7] - j10) * (jArr[i7] == j9 ? 0.0d : (j - j9) / (r4 - j9)))) + j10));
    }

    public C13347s(long[] jArr, long[] jArr2, long j) {
        this.A01 = jArr;
        this.A02 = jArr2;
        this.A00 = j == -9223372036854775807L ? AbstractC12384a.A0O(jArr2[jArr2.length - 1]) : j;
    }

    public static C13347s A01(long j, MlltFrame mlltFrame, long j9) {
        int length = mlltFrame.A03.length;
        int referenceCount = length + 1;
        long[] jArr = new long[referenceCount];
        int referenceCount2 = length + 1;
        long[] jArr2 = new long[referenceCount2];
        jArr[0] = j;
        jArr2[0] = 0;
        long j10 = 0;
        for (int i7 = 1; i7 <= length; i7++) {
            int referenceCount3 = i7 - 1;
            j += (long) (mlltFrame.A00 + mlltFrame.A03[referenceCount3]);
            int referenceCount4 = i7 - 1;
            j10 += (long) (mlltFrame.A01 + mlltFrame.A04[referenceCount4]);
            jArr[i7] = j;
            jArr2[i7] = j10;
        }
        return new C13347s(jArr, jArr2, j9);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2688kk
    public final long A7b() {
        return -1L;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final long A7l() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final C1555Gv A8t(long j) {
        Pair<Long, Long> pairA00 = A00(AbstractC12384a.A0P(AbstractC12384a.A0T(j, 0L, this.A00)), this.A02, this.A01);
        return new C1555Gv(new C1557Gx(AbstractC12384a.A0O(((Long) pairA00.first).longValue()), ((Long) pairA00.second).longValue()));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2688kk
    public final long A99(long j) {
        Pair<Long, Long> positionAndTimeMs = A00(j, this.A01, this.A02);
        return AbstractC12384a.A0O(((Long) positionAndTimeMs.second).longValue());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final boolean AAa() {
        return true;
    }
}
