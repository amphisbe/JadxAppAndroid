package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8H extends Exception {
    public static byte[] A03;
    public final int A00;
    public final C2926or A01;
    public final boolean A02;

    static {
        A01();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{60, ByteCompanionObject.MAX_VALUE, 119, 45, 58, 60, 48, 41, 58, 45, 62, 61, 51, 58, 118, 123, 126, 114, 60, 39, 63, 29, 52, 19, 39, 54, 59, 61, 6, 32, 51, 49, 57, 19, 62, 62, 61, 49, 51, 38, 55, 54, 111, 42, 38, 86, 98, 115, 126, 120, 67, 101, 118, 116, 124, 55, 126, 121, 126, 99, 55, 113, 118, 126, 123, 114, 115, 55, 44, 0, 1, 9, 6, 8, 71};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @MetaExoPlayerCustomization(type = {"NEW_CLASS"}, value = "D23918943: Monitor the audio track usage")
    public C8H(int i7, int i9, int i10, int i11, C2926or c2926or, boolean z3, Exception exc, int i12) {
        StringBuilder sbAppend = new StringBuilder().append(A00(45, 23, 86)).append(i7);
        String strA00 = A00(0, 1, 93);
        StringBuilder sbAppend2 = sbAppend.append(strA00).append(A00(68, 7, 46)).append(i9);
        String strA002 = A00(43, 2, 71);
        super(sbAppend2.append(strA002).append(i10).append(strA002).append(i11).append(A00(15, 28, 19)).append(i12).append(strA00).append(c2926or).append(z3 ? A00(1, 14, 30) : A00(0, 0, 74)).toString(), exc);
        this.A00 = i7;
        this.A02 = z3;
        this.A01 = c2926or;
    }
}
