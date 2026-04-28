package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2897oN implements C1S {
    public int A00;
    public long A01;
    public long A02;
    public Object A03;
    public Object A04;
    public boolean A05;
    public C2934p0 A06 = C2934p0.A08;
    public static String[] A07 = {"4zGdQbqEEbqON0fsiZAaEQkKoAoKYmna", "yJpzHCnd9V3wUr5Wrx8duzmTaMKaViaS", "6le5bHbrSJ1W0fbLNXPlurR", "jvR1cNhZ0960aRA7pVRRRMqTg6KbIJja", "KqjZe5mn0dP", "Q", "Z7fKuPhHzVcFnrI", "fPry0FIfciS3iZV36uBdTRShtkwqjgIo"};
    public static final String A0D = AbstractC12384a.A0h(0);
    public static final String A0A = AbstractC12384a.A0h(1);
    public static final String A0C = AbstractC12384a.A0h(2);
    public static final String A0B = AbstractC12384a.A0h(3);
    public static final String A09 = AbstractC12384a.A0h(4);
    public static final C1R<C2897oN> A08 = new C1R() { // from class: com.facebook.ads.redexgen.X.oO
        @Override // com.facebook.ads.redexgen.core.C1R
        public final C1S A6X(Bundle bundle) {
            return C2897oN.A01(bundle);
        }
    };

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C2897oN A01(Bundle bundle) {
        int i7 = bundle.getInt(A0D, 0);
        long j = bundle.getLong(A0A, -9223372036854775807L);
        long j9 = bundle.getLong(A0C, 0L);
        boolean z3 = bundle.getBoolean(A0B, false);
        Bundle bundle2 = bundle.getBundle(A09);
        C2934p0 c2934p0 = bundle2 != null ? (C2934p0) C2934p0.A09.A6X(bundle2) : C2934p0.A08;
        C2897oN c2897oN = new C2897oN();
        c2897oN.A0G(null, null, i7, j, j9, c2934p0, z3);
        return c2897oN;
    }

    public final int A03() {
        return this.A06.A00;
    }

    public final int A04(int i7) {
        return this.A06.A07(i7).A00;
    }

    public final int A05(int i7) {
        return this.A06.A07(i7).A04();
    }

    public final int A06(int i7, int i9) {
        return this.A06.A07(i7).A05(i9);
    }

    public final int A07(long j) {
        return this.A06.A05(j, this.A01);
    }

    public final int A08(long j) {
        return this.A06.A06(j, this.A01);
    }

    public final long A09() {
        return this.A06.A02;
    }

    public final long A0A() {
        return this.A01;
    }

    public final long A0B() {
        return AbstractC12384a.A0P(this.A02);
    }

    public final long A0C() {
        return this.A02;
    }

    public final long A0D(int i7) {
        return this.A06.A07(i7).A03;
    }

    public final long A0E(int i7, int i9) {
        C2935p1 c2935p1A07 = this.A06.A07(i7);
        if (c2935p1A07.A00 != -1) {
            return c2935p1A07.A06[i9];
        }
        return -9223372036854775807L;
    }

    public final C2897oN A0F(Object obj, Object obj2, int i7, long j, long j9) {
        return A0G(obj, obj2, i7, j, j9, C2934p0.A08, false);
    }

    public final C2897oN A0G(Object obj, Object obj2, int i7, long j, long j9, C2934p0 c2934p0, boolean z3) {
        this.A03 = obj;
        this.A04 = obj2;
        this.A00 = i7;
        this.A01 = j;
        this.A02 = j9;
        this.A06 = c2934p0;
        this.A05 = z3;
        return this;
    }

    public final boolean A0H(int i7) {
        return !this.A06.A07(i7).A07();
    }

    @MetaExoPlayerCustomization("Can be removed once MediaPeriodQueue is updated.")
    public final boolean A0I(int i7, int i9) {
        C2935p1 c2935p1 = this.A06.A05[i7];
        return (c2935p1.A00 == -1 || c2935p1.A05[i9] == 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        C2897oN c2897oN = (C2897oN) obj;
        if (AbstractC12384a.A1E(this.A03, c2897oN.A03) && AbstractC12384a.A1E(this.A04, c2897oN.A04) && this.A00 == c2897oN.A00 && this.A01 == c2897oN.A01 && this.A02 == c2897oN.A02 && this.A05 == c2897oN.A05 && AbstractC12384a.A1E(this.A06, c2897oN.A06)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((7 * 31) + (this.A03 == null ? 0 : this.A03.hashCode())) * 31;
        if (this.A04 != null) {
            Object obj = this.A04;
            String[] strArr = A07;
            if (strArr[3].charAt(31) != strArr[0].charAt(31)) {
                throw new RuntimeException();
            }
            A07[6] = "a7xjZFv85Fgc1YV";
            iHashCode = obj.hashCode();
        }
        return ((((((((((iHashCode2 + iHashCode) * 31) + this.A00) * 31) + ((int) (this.A01 ^ (this.A01 >>> 32)))) * 31) + ((int) (this.A02 ^ (this.A02 >>> 32)))) * 31) + (this.A05 ? 1 : 0)) * 31) + this.A06.hashCode();
    }
}
