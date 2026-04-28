package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2737lk extends E5<C2737lk> {
    public static String[] A0H = {"VuHjt8oOpq8N7C214wGoSA1AvoAEOrJ7", "uFvhlxS5lUy9ksGg6O4Xt3y9x", "z2gekC5V6p56SAeTbAO0jRL35", "AJl44cd0wjf7yp80NhOEfrZac9uQkeAm", "fvb2kSFN69PWkoJ4Ln26XpHSuOzso8Xv", "xYIwGH1EqCgaa9qjZOqbWgZcWwFFG4Ev", "iW7gA0b6LPVcA0KpSRoleRmfzjbkINez", "mxsnKoNumrVzSuMZZmY48wO5LDc3OokM"};
    public final int A00;
    public final int A01;
    public final int A02;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public final int A03;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final AnonymousClass93 A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public C2737lk(int i7, C2892oH c2892oH, int i9, AnonymousClass93 anonymousClass93, int i10, String str, int i11, boolean z3) {
        int requiredAdaptiveSupport;
        super(i7, c2892oH, i9);
        this.A09 = anonymousClass93;
        if (anonymousClass93.A07) {
            requiredAdaptiveSupport = 24;
        } else {
            requiredAdaptiveSupport = 16;
        }
        this.A0A = anonymousClass93.A06 && (i11 & requiredAdaptiveSupport) != 0;
        this.A0C = z3 && (super.A02.A0L == -1 || super.A02.A0L <= ((C2885oA) anonymousClass93).A06) && ((super.A02.A0A == -1 || super.A02.A0A <= ((C2885oA) anonymousClass93).A05) && ((super.A02.A01 == -1.0f || super.A02.A01 <= ((float) ((C2885oA) anonymousClass93).A04)) && (super.A02.A05 == -1 || super.A02.A05 <= ((C2885oA) anonymousClass93).A03)));
        this.A0D = z3 && (super.A02.A0L == -1 || super.A02.A0L >= ((C2885oA) anonymousClass93).A0A) && ((super.A02.A0A == -1 || super.A02.A0A >= ((C2885oA) anonymousClass93).A09) && ((super.A02.A01 == -1.0f || super.A02.A01 >= ((float) ((C2885oA) anonymousClass93).A08)) && (super.A02.A05 == -1 || super.A02.A05 >= ((C2885oA) anonymousClass93).A07)));
        this.A0E = AnonymousClass92.A0S(i10, false);
        int bestLanguageIndex = 0;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        while (true) {
            if (i13 >= anonymousClass93.A0L.size()) {
                break;
            }
            int iA02 = AnonymousClass92.A02(super.A02, anonymousClass93.A0L.get(i13), false);
            if (iA02 > 0) {
                i12 = i13;
                bestLanguageIndex = iA02;
                break;
            }
            i13++;
        }
        this.A03 = i12;
        this.A04 = bestLanguageIndex;
        this.A00 = super.A02.A05;
        this.A02 = super.A02.A06();
        this.A06 = AnonymousClass92.A00(super.A02.A0E, ((C2885oA) anonymousClass93).A0D);
        this.A0B = super.A02.A0E == 0 || (super.A02.A0E & 1) != 0;
        this.A07 = AnonymousClass92.A02(super.A02, str, AnonymousClass92.A0K(str) == null);
        int i14 = Integer.MAX_VALUE;
        int i15 = 0;
        while (true) {
            if (i15 < anonymousClass93.A0M.size()) {
                if (super.A02.A0W != null && super.A02.A0W.equals(anonymousClass93.A0M.get(i15))) {
                    i14 = i15;
                    break;
                }
                i15++;
            } else {
                break;
            }
        }
        this.A05 = i14;
        this.A0G = AnonymousClass76.A02(i10) == 128;
        this.A0F = AnonymousClass76.A04(i10) == 64;
        this.A01 = AnonymousClass92.A07(super.A02.A0W);
        this.A08 = A00(i10, requiredAdaptiveSupport);
    }

    private int A00(int i7, int i9) {
        if ((super.A02.A0E & 16384) != 0 || !AnonymousClass92.A0S(i7, this.A09.A0B)) {
            return 0;
        }
        if (!this.A0C && !this.A09.A0C) {
            return 0;
        }
        if (AnonymousClass92.A0S(i7, false) && this.A0D && this.A0C && super.A02.A05 != -1 && !this.A09.A0N && !this.A09.A0O && (i7 & i9) != 0) {
            return 2;
        }
        return 1;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public static int A01(C2737lk c2737lk, C2737lk c2737lk2) {
        AbstractC2757m4 abstractC2757m4A09 = AbstractC2757m4.A01().A09(c2737lk.A0E, c2737lk2.A0E).A08(Integer.valueOf(c2737lk.A03), Integer.valueOf(c2737lk2.A03), AbstractC2905oV.A03().A06()).A06(c2737lk.A04, c2737lk2.A04).A06(c2737lk.A06, c2737lk2.A06).A09(c2737lk.A0B, c2737lk2.A0B).A06(c2737lk.A07, c2737lk2.A07).A09(c2737lk.A0C, c2737lk2.A0C).A09(c2737lk.A0D, c2737lk2.A0D).A08(Integer.valueOf(c2737lk.A05), Integer.valueOf(c2737lk2.A05), AbstractC2905oV.A03().A06()).A09(c2737lk.A0G, c2737lk2.A0G).A09(c2737lk.A0F, c2737lk2.A0F);
        if (c2737lk.A0G && c2737lk.A0F) {
            int i7 = c2737lk.A01;
            int i9 = c2737lk2.A01;
            if (A0H[4].charAt(7) == 'c') {
                throw new RuntimeException();
            }
            A0H[4] = "L7q4oO3o2NLjefqLZehpujqtxzeKbA5O";
            abstractC2757m4A09 = abstractC2757m4A09.A06(i7, i9);
        }
        int iA05 = abstractC2757m4A09.A05();
        if (A0H[7].charAt(14) != 'M') {
            return iA05;
        }
        A0H[0] = "TVm4CsN40i91TfwfawYUT3UYECpWhhhJ";
        return iA05;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oV != com.google.common.collect.Ordering<java.lang.Integer> */
    public static int A02(C2737lk c2737lk, C2737lk c2737lk2) {
        AbstractC2905oV abstractC2905oVA06;
        AbstractC2905oV abstractC2905oVA062 = (c2737lk.A0C && c2737lk.A0E) ? AnonymousClass92.A09 : AnonymousClass92.A09.A06();
        AbstractC2757m4 abstractC2757m4A01 = AbstractC2757m4.A01();
        Integer numValueOf = Integer.valueOf(c2737lk.A00);
        Integer numValueOf2 = Integer.valueOf(c2737lk2.A00);
        boolean z3 = c2737lk.A09.A0O;
        String[] strArr = A0H;
        if (strArr[6].charAt(5) == strArr[5].charAt(5)) {
            throw new RuntimeException();
        }
        A0H[4] = "07GlML0JAKsk4TXVd5GQtUxHkz6E2kCF";
        if (z3) {
            abstractC2905oVA06 = AnonymousClass92.A09.A06();
        } else {
            abstractC2905oVA06 = AnonymousClass92.A0A;
        }
        return abstractC2757m4A01.A08(numValueOf, numValueOf2, abstractC2905oVA06).A08(Integer.valueOf(c2737lk.A02), Integer.valueOf(c2737lk2.A02), abstractC2905oVA062).A08(Integer.valueOf(c2737lk.A00), Integer.valueOf(c2737lk2.A00), abstractC2905oVA062).A05();
    }

    public static int A05(List<C2737lk> list, List<C2737lk> list2) {
        return AbstractC2757m4.A01().A08((C2737lk) Collections.max(list, new Comparator() { // from class: com.facebook.ads.redexgen.X.E6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C2737lk.A01((C2737lk) obj, (C2737lk) obj2);
            }
        }), (C2737lk) Collections.max(list2, new Comparator() { // from class: com.facebook.ads.redexgen.X.E6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C2737lk.A01((C2737lk) obj, (C2737lk) obj2);
            }
        }), new Comparator() { // from class: com.facebook.ads.redexgen.X.E6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C2737lk.A01((C2737lk) obj, (C2737lk) obj2);
            }
        }).A06(list.size(), list2.size()).A08((C2737lk) Collections.max(list, new Comparator() { // from class: com.facebook.ads.redexgen.X.E7
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C2737lk.A02((C2737lk) obj, (C2737lk) obj2);
            }
        }), (C2737lk) Collections.max(list2, new Comparator() { // from class: com.facebook.ads.redexgen.X.E7
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C2737lk.A02((C2737lk) obj, (C2737lk) obj2);
            }
        }), new Comparator() { // from class: com.facebook.ads.redexgen.X.E7
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C2737lk.A02((C2737lk) obj, (C2737lk) obj2);
            }
        }).A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo> */
    public static AbstractC1393Am<C2737lk> A06(int pixelCount, C2892oH c2892oH, AnonymousClass93 anonymousClass93, int[] iArr, String str, int i7) {
        int iA03 = AnonymousClass92.A03(c2892oH, ((C2885oA) anonymousClass93).A0F, ((C2885oA) anonymousClass93).A0E, anonymousClass93.A0Q);
        C11691h c11691hA01 = AbstractC1393Am.A01();
        int i9 = 0;
        while (true) {
            int i10 = c2892oH.A01;
            String[] strArr = A0H;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0H;
            strArr2[6] = "2BgCu4KRvJ20zb7ljNDccj45OL5WeAVY";
            strArr2[5] = "2mW0v3SSZTDHEKi4uYotr9FneqRXRzcE";
            if (i9 < i10) {
                int iA06 = c2892oH.A08(i9).A06();
                c11691hA01.A04(new C2737lk(pixelCount, c2892oH, i9, anonymousClass93, iArr[i9], str, i7, iA03 == Integer.MAX_VALUE || (iA06 != -1 && iA06 <= iA03)));
                i9++;
            } else {
                return c11691hA01.A05();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.E5
    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
    public final boolean A09(C2737lk c2737lk) {
        if (this.A0A || AbstractC12384a.A1E(super.A02.A0W, ((E5) c2737lk).A02.A0W)) {
            if (!this.A09.A05) {
                if (this.A0G == c2737lk.A0G) {
                    boolean z3 = this.A0F;
                    if (A0H[7].charAt(14) != 'M') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0H;
                    strArr[1] = "O482IHGDjbokfcz29RQKjL9l7";
                    strArr[2] = "cI8rqKrS6U71hTMAagWNF9taj";
                    if (z3 == c2737lk.A0F) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.E5
    public final int A08() {
        return this.A08;
    }
}
