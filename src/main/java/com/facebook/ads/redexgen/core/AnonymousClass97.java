package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.facebook.ads.androidx.media3.common.Timeline;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.97, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass97 extends Timeline {
    public static byte[] A0D;
    public static final C2917oi A0E;
    public static final Object A0F;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final C2919ok A07;
    public final C2917oi A08;
    public final Object A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0D = new byte[]{-79, -57, -52, -59, -54, -61, -82, -61, -48, -57, -51, -62, -78, -57, -53, -61, -54, -57, -52, -61};
    }

    static {
        A01();
        A0F = new Object();
        A0E = new C2I().A03(A00(0, 20, 44)).A00(Uri.EMPTY).A05();
    }

    public AnonymousClass97(long j, long j9, long j10, long j11, long j12, long j13, long j14, boolean z3, boolean z7, boolean z10, Object obj, C2917oi c2917oi, C2919ok c2919ok) {
        this.A02 = j;
        this.A06 = j9;
        this.A00 = j10;
        this.A01 = j11;
        this.A04 = j12;
        this.A05 = j13;
        this.A03 = j14;
        this.A0B = z3;
        this.A0A = z7;
        this.A0C = z10;
        this.A09 = obj;
        this.A08 = (C2917oi) C3M.A01(c2917oi);
        this.A07 = c2919ok;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnonymousClass97(long j, long j9, long j10, long j11, boolean z3, boolean z7, boolean z10, Object obj, C2917oi c2917oi) {
        C2919ok c2919ok;
        if (z10) {
            c2919ok = c2917oi.A02;
        } else {
            c2919ok = null;
        }
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j9, j10, j11, z3, z7, false, obj, c2917oi, c2919ok);
    }

    public AnonymousClass97(long j, boolean z3, boolean z7, boolean z10, Object obj, C2917oi c2917oi) {
        this(j, j, 0L, 0L, z3, z7, z10, obj, c2917oi);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A06() {
        return 1;
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A07() {
        return 1;
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A0A(Object obj) {
        return A0F.equals(obj) ? 0 : -1;
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final C2897oN A0I(int i7, C2897oN c2897oN, boolean z3) {
        C3M.A00(i7, 0, 1);
        return c2897oN.A0F(null, z3 ? A0F : null, 0, this.A01, -this.A05);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final C2895oL A0L(int i7, C2895oL c2895oL, long j) {
        C3M.A00(i7, 0, 1);
        long j9 = this.A03;
        if (this.A0A && !this.A0C && j != 0) {
            if (this.A04 == -9223372036854775807L) {
                j9 = -9223372036854775807L;
            } else {
                j9 += j;
                if (j9 > this.A04) {
                    j9 = -9223372036854775807L;
                }
            }
        }
        return c2895oL.A07(C2895oL.A0K, this.A08, this.A09, this.A02, this.A06, -9223372036854775807L, this.A0B, this.A0A, null, j9, this.A04, 0, 0, this.A05);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final Object A0M(int i7) {
        C3M.A00(i7, 0, 1);
        return A0F;
    }
}
