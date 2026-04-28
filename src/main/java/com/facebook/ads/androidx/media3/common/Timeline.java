package com.facebook.ads.androidx.media3.common;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.core.AbstractC12384a;
import com.facebook.ads.redexgen.core.AbstractC1393Am;
import com.facebook.ads.redexgen.core.C11691h;
import com.facebook.ads.redexgen.core.C13679m;
import com.facebook.ads.redexgen.core.C1Q;
import com.facebook.ads.redexgen.core.C1R;
import com.facebook.ads.redexgen.core.C1S;
import com.facebook.ads.redexgen.core.C2895oL;
import com.facebook.ads.redexgen.core.C2897oN;
import com.facebook.ads.redexgen.core.C3M;
import com.facebook.ads.redexgen.core.C3R;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class Timeline implements C1S {
    public static String[] A00 = {"u1TV1j0aFj13GJQ9ixTagHG8KyMgbnog", "4GMeFBxldVuonExwkIPaDDi9I59L728Z", "hqD1wOYcZTmehOTQOtlNc0UQ2KV4ETaI", "yejsGunEYiKaKfUzobCfCtheJf3zEEcL", "wYd9LRHFlTpJXE3VqmNr3ySXFdmyeGzN", "VCegaKN739XbWKUaP5Uwy30Zmvr6QTeK", "Cr3igiuAIuu", "x89DN52UD2fFRZn9rQXfWzGYhaiJYHE1"};
    public static final Timeline A02 = new Timeline() { // from class: com.facebook.ads.redexgen.X.9n
        @Override // com.facebook.ads.androidx.media3.common.Timeline
        public final int A06() {
            return 0;
        }

        @Override // com.facebook.ads.androidx.media3.common.Timeline
        public final int A07() {
            return 0;
        }

        @Override // com.facebook.ads.androidx.media3.common.Timeline
        public final int A0A(Object obj) {
            return -1;
        }

        @Override // com.facebook.ads.androidx.media3.common.Timeline
        public final C2897oN A0I(int i7, C2897oN c2897oN, boolean z3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.facebook.ads.androidx.media3.common.Timeline
        public final C2895oL A0L(int i7, C2895oL c2895oL, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.facebook.ads.androidx.media3.common.Timeline
        public final Object A0M(int i7) {
            throw new IndexOutOfBoundsException();
        }
    };
    public static final String A05 = AbstractC12384a.A0h(0);
    public static final String A03 = AbstractC12384a.A0h(1);
    public static final String A04 = AbstractC12384a.A0h(2);
    public static final C1R<Timeline> A01 = new C1R() { // from class: com.facebook.ads.redexgen.X.oP
        @Override // com.facebook.ads.redexgen.core.C1R
        public final C1S A6X(Bundle bundle) {
            return Timeline.A02(bundle);
        }
    };

    public abstract int A06();

    public abstract int A07();

    public abstract int A0A(Object obj);

    public abstract C2897oN A0I(int i7, C2897oN c2897oN, boolean z3);

    public abstract C2895oL A0L(int i7, C2895oL c2895oL, long j);

    public abstract Object A0M(int i7);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Period> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Window> */
    public static C13679m A02(Bundle bundle) {
        final AbstractC1393Am abstractC1393AmA04 = A04(C2895oL.A0J, C3R.A00(bundle, A05));
        final AbstractC1393Am abstractC1393AmA042 = A04(C2897oN.A08, C3R.A00(bundle, A03));
        final int[] intArray = bundle.getIntArray(A04);
        if (intArray == null) {
            intArray = A05(abstractC1393AmA04.size());
        }
        ImmutableList<Window> windows = new Timeline(abstractC1393AmA04, abstractC1393AmA042, intArray) { // from class: com.facebook.ads.redexgen.X.9m
            public static String[] A04 = {"nDkuZZEFG4iGMwbsGEvKBo4ueCI7wxif", "OM6NJOBBZMKrUazjZz4CdR8Ljfz9nzwy", "h9AdYD37MAF4FmuzDOyGIvEw", "VkmtOVI9Gbc78hEhNGIz4LiMtzYnUrU2", "bkWqGplua99PBwc9ED6yZtwvDtuw6KwN", "305DBImSoaz5MlD7g6qLfpiwFg5d3Fl", "QtOjLPNYFNek9UnmHWOFtbeX9w", "y2avdvKeY0dhYPEmFhuJXZmeyR2ks2D4"};
            public final AbstractC1393Am<C2897oN> A00;
            public final AbstractC1393Am<C2895oL> A01;
            public final int[] A02;
            public final int[] A03;

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Period> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Window> */
            /* JADX WARN: Incorrect condition in loop: B:7:0x001b */
            {
                /*
                    r3 = this;
                    r3.<init>()
                    int r1 = r4.size()
                    int r0 = r6.length
                    if (r1 != r0) goto L26
                    r0 = 1
                Lb:
                    com.facebook.ads.redexgen.core.C3M.A07(r0)
                    r3.A01 = r4
                    r3.A00 = r5
                    r3.A02 = r6
                    int r0 = r6.length
                    int[] r0 = new int[r0]
                    r3.A03 = r0
                    r2 = 0
                L1a:
                    int r0 = r6.length
                    if (r2 >= r0) goto L28
                    int[] r1 = r3.A03
                    r0 = r6[r2]
                    r1[r0] = r2
                    int r2 = r2 + 1
                    goto L1a
                L26:
                    r0 = 0
                    goto Lb
                L28:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C13679m.<init>(com.facebook.ads.redexgen.X.Am, com.facebook.ads.redexgen.X.Am, int[]):void");
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final int A06() {
                return this.A00.size();
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final int A07() {
                return this.A01.size();
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final int A08(int i7, int i9, boolean z3) {
                if (i9 == 1) {
                    return i7;
                }
                if (i7 == A0C(z3)) {
                    if (i9 == 2) {
                        return A0B(z3);
                    }
                    return -1;
                }
                if (z3) {
                    return this.A02[this.A03[i7] + 1];
                }
                return i7 + 1;
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final int A0A(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final int A0B(boolean z3) {
                if (A0N()) {
                    return -1;
                }
                if (!z3) {
                    return 0;
                }
                int[] iArr = this.A02;
                if (A04[1].charAt(22) == 'H') {
                    throw new RuntimeException();
                }
                A04[7] = "6ncpOYdEr0xsUZdZBYFnYejLEosAstPL";
                return iArr[0];
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final int A0C(boolean z3) {
                if (A0N()) {
                    return -1;
                }
                if (z3) {
                    return this.A02[A07() - 1];
                }
                return A07() - 1;
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final C2897oN A0I(int i7, C2897oN p7, boolean z3) {
                C2897oN p10 = this.A00.get(i7);
                p7.A0G(p10.A03, p10.A04, p10.A00, p10.A01, p10.A02, p10.A06, p10.A05);
                return p7;
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final C2895oL A0L(int i7, C2895oL c2895oL, long j) {
                C2895oL c2895oL2 = this.A01.get(i7);
                c2895oL.A07(c2895oL2.A0C, c2895oL2.A09, c2895oL2.A0A, c2895oL2.A06, c2895oL2.A07, c2895oL2.A04, c2895oL2.A0G, c2895oL2.A0D, c2895oL2.A08, c2895oL2.A02, c2895oL2.A03, c2895oL2.A00, c2895oL2.A01, c2895oL2.A05);
                c2895oL.A0F = c2895oL2.A0F;
                return c2895oL;
            }

            @Override // com.facebook.ads.androidx.media3.common.Timeline
            public final Object A0M(int i7) {
                throw new UnsupportedOperationException();
            }
        };
        return windows;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1R != com.facebook.ads.androidx.media3.common.Bundleable$Creator<T extends com.facebook.ads.redexgen.X.1S> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<T extends com.facebook.ads.redexgen.X.1S> */
    public static <T extends C1S> AbstractC1393Am<T> A04(C1R<T> c1r, IBinder iBinder) {
        if (iBinder == null) {
            return AbstractC1393Am.A03();
        }
        C11691h c11691h = new C11691h();
        AbstractC1393Am<Bundle> abstractC1393AmA00 = C1Q.A00(iBinder);
        for (int i7 = 0; i7 < abstractC1393AmA00.size(); i7++) {
            c11691h.A04(c1r.A6X(abstractC1393AmA00.get(i7)));
        }
        return c11691h.A05();
    }

    public static int[] A05(int i7) {
        int[] iArr = new int[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            iArr[i9] = i9;
            int i10 = A00[1].charAt(20);
            if (i10 == 50) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[2] = "bm1hpxiL8T70YPoy7qoC4X3DFFhRRvrI";
            strArr[4] = "ZU2doOYnXTdq2XyitRV5O0BVNSu1NLTL";
        }
        return iArr;
    }

    public int A08(int i7, int i9, boolean z3) {
        switch (i9) {
            case 0:
                if (i7 == A0C(z3)) {
                    return -1;
                }
                return i7 + 1;
            case 1:
                return i7;
            case 2:
                int iA0C = A0C(z3);
                String[] strArr = A00;
                if (strArr[3].charAt(14) != strArr[5].charAt(14)) {
                    throw new RuntimeException();
                }
                A00[1] = "R0HEAX03GiDQUcMP0CiDD2yYG3qNGv8H";
                if (i7 == iA0C) {
                    return A0B(z3);
                }
                return i7 + 1;
            default:
                throw new IllegalStateException();
        }
    }

    public final int A09(int i7, C2897oN c2897oN, C2895oL c2895oL, int i9, boolean z3) {
        int i10 = A0H(i7, c2897oN).A00;
        int windowIndex = A0K(i10, c2895oL).A01;
        if (windowIndex == i7) {
            int nextWindowIndex = A08(i10, i9, z3);
            if (nextWindowIndex == -1) {
                return -1;
            }
            int windowIndex2 = A0K(nextWindowIndex, c2895oL).A00;
            return windowIndex2;
        }
        int windowIndex3 = i7 + 1;
        return windowIndex3;
    }

    public int A0B(boolean z3) {
        return A0N() ? -1 : 0;
    }

    public int A0C(boolean z3) {
        if (A0N()) {
            return -1;
        }
        return A07() - 1;
    }

    @Deprecated
    public final Pair<Object, Long> A0D(C2895oL c2895oL, C2897oN c2897oN, int i7, long j) {
        return A0E(c2895oL, c2897oN, i7, j);
    }

    public final Pair<Object, Long> A0E(C2895oL c2895oL, C2897oN c2897oN, int i7, long j) {
        return (Pair) C3M.A01(A0G(c2895oL, c2897oN, i7, j, 0L));
    }

    @Deprecated
    public final Pair<Object, Long> A0F(C2895oL c2895oL, C2897oN c2897oN, int i7, long j, long j9) {
        return A0G(c2895oL, c2897oN, i7, j, j9);
    }

    public final Pair<Object, Long> A0G(C2895oL c2895oL, C2897oN c2897oN, int i7, long j, long j9) {
        C3M.A00(i7, 0, A07());
        A0L(i7, c2895oL, j9);
        if (j == -9223372036854775807L) {
            j = c2895oL.A05();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i9 = c2895oL.A00;
        A0H(i9, c2897oN);
        while (i9 < c2895oL.A01 && c2897oN.A02 != j && A0H(i9 + 1, c2897oN).A02 <= j) {
            i9++;
        }
        A0I(i9, c2897oN, true);
        long jMin = j - c2897oN.A02;
        if (c2897oN.A01 != -9223372036854775807L) {
            long j10 = c2897oN.A01;
            if (A00[1].charAt(20) == '2') {
                throw new RuntimeException();
            }
            A00[1] = "slEcDLMOMSnRw8lzrIQwxe9jf9tcgTic";
            jMin = Math.min(jMin, j10 - 1);
        }
        return Pair.create(C3M.A01(c2897oN.A04), Long.valueOf(Math.max(0L, jMin)));
    }

    public final C2897oN A0H(int i7, C2897oN c2897oN) {
        return A0I(i7, c2897oN, false);
    }

    public C2897oN A0J(Object obj, C2897oN c2897oN) {
        return A0I(A0A(obj), c2897oN, true);
    }

    public final C2895oL A0K(int i7, C2895oL c2895oL) {
        return A0L(i7, c2895oL, 0L);
    }

    public final boolean A0N() {
        return A07() == 0;
    }

    public final boolean A0O(int i7, C2897oN c2897oN, C2895oL c2895oL, int i9, boolean z3) {
        return A09(i7, c2897oN, c2895oL, i9, z3) == -1;
    }

    public final boolean equals(Object obj) {
        int iA0C;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) obj;
        if (timeline.A07() != A07() || timeline.A06() != A06()) {
            return false;
        }
        C2895oL c2895oL = new C2895oL();
        C2897oN c2897oN = new C2897oN();
        C2895oL window = new C2895oL();
        C2897oN otherPeriod = new C2897oN();
        for (int i7 = 0; i7 < A07(); i7++) {
            if (!A0K(i7, c2895oL).equals(timeline.A0K(i7, window))) {
                return false;
            }
        }
        for (int i9 = 0; i9 < A06(); i9++) {
            boolean zEquals = A0I(i9, c2897oN, true).equals(timeline.A0I(i9, otherPeriod, true));
            if (A00[6].length() != 11) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[7] = "LCXdoHEXleHtD1UyLVprjOGqC7qnADXU";
            strArr[0] = "np8LEsRhRemsbbWWIjAQc1GjKbBRdfRS";
            if (!zEquals) {
                return false;
            }
        }
        int iA0B = A0B(true);
        if (iA0B != timeline.A0B(true) || (iA0C = A0C(true)) != timeline.A0C(true)) {
            return false;
        }
        while (iA0B != iA0C) {
            int iA08 = A08(iA0B, 0, true);
            if (iA08 != timeline.A08(iA0B, 0, true)) {
                return false;
            }
            iA0B = iA08;
        }
        return true;
    }

    public final int hashCode() {
        C2895oL c2895oL = new C2895oL();
        C2897oN c2897oN = new C2897oN();
        int result = 7 * 31;
        int i7 = result + A07();
        for (int i9 = 0; i9 < A07(); i9++) {
            C2895oL window = A0K(i9, c2895oL);
            i7 = (i7 * 31) + window.hashCode();
        }
        int result2 = i7 * 31;
        int i10 = result2 + A06();
        for (int i11 = 0; i11 < A06(); i11++) {
            i10 = (i10 * 31) + A0I(i11, c2897oN, true).hashCode();
        }
        int iA0B = A0B(true);
        while (iA0B != -1) {
            int windowIndex = i10 * 31;
            i10 = windowIndex + iA0B;
            iA0B = A08(iA0B, 0, true);
        }
        return i10;
    }
}
