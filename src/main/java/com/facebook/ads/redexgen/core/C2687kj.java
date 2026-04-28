package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@MetaExoPlayerCustomization(type = {"INCREASE_VISIBILITY"}, value = "To support OculusMp4Extractor")
public final class C2687kj extends II {
    public static byte[] A03;
    public static String[] A04 = {"GA2pmS7X4ROGOgByNCdi18taC", "aAh4RNygY6pz4IdlAQ9iIXEvCFWWkzLF", "JuodTrkofMpjka010", "J1Lmlws0eqmUUC5GC3jhEdxTYojxk4jf", "6Ya7uqSvo", "3XyRCMiSsp8rG7f8J4q6xkUhsqnZzFaE", "VspF2Q", "vTSdivoAe22KROlTGGoK4NP8GmV"};
    public final long A00;
    public final List<C2687kj> A01;
    public final List<C2686ki> A02;

    public static String A04(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{68, 7, 11, 10, 16, 5, 13, 10, 1, 22, 23, 94, 68, 105, 37, 44, 40, 63, 44, 58, 115, 105};
    }

    static {
        A05();
    }

    public C2687kj(int i7, long j) {
        super(i7);
        this.A00 = j;
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
    }

    public final C2687kj A06(int i7) {
        int size = this.A01.size();
        for (int i9 = 0; i9 < size; i9++) {
            C2687kj c2687kj = this.A01.get(i9);
            int i10 = A04[7].length();
            if (i10 == 3) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[1] = "n49CDGF4gSULbNzRfDOXSmTNWTogkE10";
            strArr[3] = "P3Agw1JJwclCkyu9DcuVtuUqOjxfkaYK";
            C2687kj c2687kj2 = c2687kj;
            int childrenSize = ((II) c2687kj2).A00;
            if (childrenSize == i7) {
                return c2687kj2;
            }
        }
        if (A04[4].length() == 14) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[1] = "eWhxbLiQvYVwUHrDqb1spRuVxj0ikF7I";
        strArr2[3] = "G0JrlMiW26lgTwAQcPtVzhOkcvjPkvCh";
        return null;
    }

    public final C2686ki A07(int i7) {
        int size = this.A02.size();
        for (int i9 = 0; i9 < size; i9++) {
            C2686ki c2686ki = this.A02.get(i9);
            String[] strArr = A04;
            String str = strArr[2];
            String str2 = strArr[0];
            int i10 = str.length();
            int childrenSize = str2.length();
            if (i10 == childrenSize) {
                throw new RuntimeException();
            }
            A04[5] = "r5cbbIuLaeCnR7fWkiITKmUfsEKVcSuB";
            int childrenSize2 = ((II) c2686ki).A00;
            if (childrenSize2 == i7) {
                return c2686ki;
            }
        }
        return null;
    }

    public final void A08(C2687kj c2687kj) {
        this.A01.add(c2687kj);
    }

    public final void A09(C2686ki c2686ki) {
        this.A02.add(c2686ki);
    }

    @Override // com.facebook.ads.redexgen.core.II
    public final String toString() {
        return II.A02(super.A00) + A04(13, 9, 29) + Arrays.toString(this.A02.toArray()) + A04(0, 13, 48) + Arrays.toString(this.A01.toArray());
    }
}
