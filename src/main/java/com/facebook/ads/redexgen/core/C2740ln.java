package com.facebook.ads.redexgen.core;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2740ln extends E5<C2740ln> implements Comparable<C2740ln> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A01(List<C2740ln> list, List<C2740ln> list2) {
        return list.get(0).compareTo(list2.get(0));
    }

    public C2740ln(int i7, C2892oH c2892oH, int i9, AnonymousClass93 anonymousClass93, int i10, String str) {
        List<String> listA03;
        super(i7, c2892oH, i9);
        int i11 = 0;
        this.A08 = AnonymousClass92.A0S(i10, false);
        int i12 = super.A02.A0H & (~((C2885oA) anonymousClass93).A00);
        this.A06 = (i12 & 1) != 0;
        this.A07 = (i12 & 2) != 0;
        int i13 = Integer.MAX_VALUE;
        int bestLanguageScore = 0;
        if (anonymousClass93.A0K.isEmpty()) {
            listA03 = MetaExoPlayerCustomizedCollections.A03("");
        } else {
            listA03 = anonymousClass93.A0K;
        }
        int bestLanguageIndex = 0;
        while (true) {
            if (bestLanguageIndex >= listA03.size()) {
                break;
            }
            int iA02 = AnonymousClass92.A02(super.A02, listA03.get(bestLanguageIndex), anonymousClass93.A0P);
            if (iA02 > 0) {
                i13 = bestLanguageIndex;
                bestLanguageScore = iA02;
                break;
            }
            bestLanguageIndex++;
        }
        this.A00 = i13;
        this.A01 = bestLanguageScore;
        this.A02 = AnonymousClass92.A00(super.A02.A0E, ((C2885oA) anonymousClass93).A0C);
        this.A05 = (super.A02.A0E & 1088) != 0;
        this.A03 = AnonymousClass92.A02(super.A02, str, AnonymousClass92.A0K(str) == null);
        boolean z3 = this.A01 > 0 || (anonymousClass93.A0K.isEmpty() && this.A02 > 0) || this.A06 || (this.A07 && this.A03 > 0);
        if (AnonymousClass92.A0S(i10, anonymousClass93.A0B) && z3) {
            i11 = 1;
        }
        this.A04 = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2740ln c2740ln) {
        AbstractC2757m4 abstractC2757m4A06 = AbstractC2757m4.A01().A09(this.A08, c2740ln.A08).A08(Integer.valueOf(this.A00), Integer.valueOf(c2740ln.A00), AbstractC2905oV.A03().A06()).A06(this.A01, c2740ln.A01).A06(this.A02, c2740ln.A02).A09(this.A06, c2740ln.A06).A08(Boolean.valueOf(this.A07), Boolean.valueOf(c2740ln.A07), this.A01 == 0 ? AbstractC2905oV.A03() : AbstractC2905oV.A03().A06()).A06(this.A03, c2740ln.A03);
        if (this.A02 == 0) {
            abstractC2757m4A06 = abstractC2757m4A06.A0A(this.A05, c2740ln.A05);
        }
        return abstractC2757m4A06.A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TextTrackInfo> */
    public static AbstractC1393Am<C2740ln> A02(int i7, C2892oH c2892oH, AnonymousClass93 anonymousClass93, int[] iArr, String str) {
        C11691h c11691hA01 = AbstractC1393Am.A01();
        for (int i9 = 0; i9 < c2892oH.A01; i9++) {
            c11691hA01.A04(new C2740ln(i7, c2892oH, i9, anonymousClass93, iArr[i9], str));
        }
        return c11691hA01.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.E5
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final boolean A09(C2740ln c2740ln) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.E5
    public final int A08() {
        return this.A04;
    }
}
