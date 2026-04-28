package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

/* JADX INFO: loaded from: classes3.dex */
final class CryptoUtil {
    private CryptoUtil() {
    }

    public static long getFNV64Hash(String str) {
        long j = 0;
        if (str == null) {
            return 0L;
        }
        for (int i7 = 0; i7 < str.length(); i7++) {
            long jCharAt = j ^ ((long) str.charAt(i7));
            j = jCharAt + (jCharAt << 1) + (jCharAt << 4) + (jCharAt << 5) + (jCharAt << 7) + (jCharAt << 8) + (jCharAt << 40);
        }
        return j;
    }
}
