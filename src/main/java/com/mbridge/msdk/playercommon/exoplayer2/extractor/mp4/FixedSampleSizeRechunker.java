package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
final class FixedSampleSizeRechunker {
    private static final int MAX_SAMPLE_SIZE = 8192;

    public static final class Results {
        public final long duration;
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        private Results(long[] jArr, int[] iArr, int i7, long[] jArr2, int[] iArr2, long j) {
            this.offsets = jArr;
            this.sizes = iArr;
            this.maximumSize = i7;
            this.timestamps = jArr2;
            this.flags = iArr2;
            this.duration = j;
        }
    }

    private FixedSampleSizeRechunker() {
    }

    public static Results rechunk(int i7, long[] jArr, int[] iArr, long j) {
        int i9 = MAX_SAMPLE_SIZE / i7;
        int iCeilDivide = 0;
        for (int i10 : iArr) {
            iCeilDivide += Util.ceilDivide(i10, i9);
        }
        long[] jArr2 = new long[iCeilDivide];
        int[] iArr2 = new int[iCeilDivide];
        long[] jArr3 = new long[iCeilDivide];
        int[] iArr3 = new int[iCeilDivide];
        int i11 = 0;
        int i12 = 0;
        int iMax = 0;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            long j9 = jArr[i13];
            while (i14 > 0) {
                int iMin = Math.min(i9, i14);
                jArr2[i12] = j9;
                int i15 = i7 * iMin;
                iArr2[i12] = i15;
                iMax = Math.max(iMax, i15);
                jArr3[i12] = ((long) i11) * j;
                iArr3[i12] = 1;
                j9 += (long) iArr2[i12];
                i11 += iMin;
                i14 -= iMin;
                i12++;
            }
        }
        return new Results(jArr2, iArr2, iMax, jArr3, iArr3, j * ((long) i11));
    }
}
