package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2752lz extends E5<C2752lz> implements Comparable<C2752lz> {
    public static String[] A0I = {"kuPF6Ds61I7lkNvdz9bcVPsTInik8V3M", "Qk0zKRkYsaxRz9XBLHG1rmY7ne3qL", "U5xl3sY91uvZaW", "4oEkNGaUX02G9U6MTdWApFSB5pjWlUNx", "CFtCC3eFdvC", "EnNVjubCw6rdwWEp5vRTdV2Ipxq1ST06", "834ujo2VifTXBI2K", "5tr2zEJniV6LNy5ijK5ku"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final AnonymousClass93 A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public C2752lz(int i7, C2892oH c2892oH, int i9, AnonymousClass93 anonymousClass93, int i10, boolean z3, InterfaceC2592jB<C2926or> interfaceC2592jB) {
        super(i7, c2892oH, i9);
        this.A0A = anonymousClass93;
        this.A0B = AnonymousClass92.A0K(super.A02.A0V);
        this.A0F = AnonymousClass92.A0S(i10, false);
        int i11 = 0;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        while (true) {
            if (i13 >= anonymousClass93.A0I.size()) {
                break;
            }
            int iA02 = AnonymousClass92.A02(super.A02, anonymousClass93.A0I.get(i13), false);
            if (iA02 > 0) {
                i12 = i13;
                i11 = iA02;
                break;
            }
            i13++;
        }
        this.A04 = i12;
        this.A05 = i11;
        this.A07 = AnonymousClass92.A00(super.A02.A0E, ((C2885oA) anonymousClass93).A0B);
        this.A0C = super.A02.A0E == 0 || (super.A02.A0E & 1) != 0;
        this.A0D = (super.A02.A0H & 1) != 0;
        this.A01 = super.A02.A06;
        this.A08 = super.A02.A0G;
        this.A00 = super.A02.A05;
        this.A0E = (super.A02.A05 == -1 || super.A02.A05 <= ((C2885oA) anonymousClass93).A01) && (super.A02.A06 == -1 || super.A02.A06 <= ((C2885oA) anonymousClass93).A02) && interfaceC2592jB.A44(super.A02);
        String[] strArrA1L = AbstractC12384a.A1L();
        int i14 = Integer.MAX_VALUE;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            if (i16 >= strArrA1L.length) {
                break;
            }
            int iA022 = AnonymousClass92.A02(super.A02, strArrA1L[i16], false);
            if (iA022 > 0) {
                i14 = i16;
                i15 = iA022;
                break;
            }
            i16++;
        }
        this.A02 = i14;
        this.A03 = i15;
        int i17 = Integer.MAX_VALUE;
        int i18 = 0;
        while (true) {
            if (i18 < anonymousClass93.A0J.size()) {
                if (super.A02.A0W != null && super.A02.A0W.equals(anonymousClass93.A0J.get(i18))) {
                    i17 = i18;
                    break;
                }
                i18++;
            } else {
                break;
            }
        }
        this.A06 = i17;
        this.A0H = AnonymousClass76.A02(i10) == 128;
        this.A0G = AnonymousClass76.A04(i10) == 64;
        this.A09 = A00(i10, z3);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A02(List<C2752lz> list, List<C2752lz> list2) {
        return ((C2752lz) Collections.max(list)).compareTo((C2752lz) Collections.max(list2));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static AbstractC1393Am<C2752lz> A03(int i7, C2892oH c2892oH, AnonymousClass93 anonymousClass93, int[] iArr, boolean z3, InterfaceC2592jB<C2926or> interfaceC2592jB) {
        C11691h c11691hA01 = AbstractC1393Am.A01();
        for (int i9 = 0; i9 < c2892oH.A01; i9++) {
            c11691hA01.A04(new C2752lz(i7, c2892oH, i9, anonymousClass93, iArr[i9], z3, interfaceC2592jB));
        }
        return c11691hA01.A05();
    }

    private int A00(int i7, boolean z3) {
        if (!AnonymousClass92.A0S(i7, this.A0A.A0B)) {
            return 0;
        }
        if (!this.A0E && !this.A0A.A09) {
            return 0;
        }
        if (AnonymousClass92.A0S(i7, false) && this.A0E && super.A02.A05 != -1 && !this.A0A.A0N && !this.A0A.A0O && (this.A0A.A04 || !z3)) {
            return 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oV != com.google.common.collect.Ordering<java.lang.Integer> */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2752lz c2752lz) {
        AbstractC2905oV abstractC2905oVA06;
        AbstractC2905oV abstractC2905oVA062 = (this.A0E && this.A0F) ? AnonymousClass92.A09 : AnonymousClass92.A09.A06();
        AbstractC2757m4 abstractC2757m4A08 = AbstractC2757m4.A01().A09(this.A0F, c2752lz.A0F).A08(Integer.valueOf(this.A04), Integer.valueOf(c2752lz.A04), AbstractC2905oV.A03().A06()).A06(this.A05, c2752lz.A05).A06(this.A07, c2752lz.A07).A09(this.A0D, c2752lz.A0D).A09(this.A0C, c2752lz.A0C).A08(Integer.valueOf(this.A02), Integer.valueOf(c2752lz.A02), AbstractC2905oV.A03().A06()).A06(this.A03, c2752lz.A03).A09(this.A0E, c2752lz.A0E).A08(Integer.valueOf(this.A06), Integer.valueOf(c2752lz.A06), AbstractC2905oV.A03().A06());
        Integer numValueOf = Integer.valueOf(this.A00);
        Integer numValueOf2 = Integer.valueOf(c2752lz.A00);
        if (this.A0A.A0O) {
            abstractC2905oVA06 = AnonymousClass92.A09.A06();
        } else {
            abstractC2905oVA06 = AnonymousClass92.A0A;
        }
        AbstractC2757m4 abstractC2757m4A082 = abstractC2757m4A08.A08(numValueOf, numValueOf2, abstractC2905oVA06).A09(this.A0H, c2752lz.A0H).A09(this.A0G, c2752lz.A0G).A08(Integer.valueOf(this.A01), Integer.valueOf(c2752lz.A01), abstractC2905oVA062).A08(Integer.valueOf(this.A08), Integer.valueOf(c2752lz.A08), abstractC2905oVA062);
        Integer numValueOf3 = Integer.valueOf(this.A00);
        Integer numValueOf4 = Integer.valueOf(c2752lz.A00);
        if (!AbstractC12384a.A1E(this.A0B, c2752lz.A0B)) {
            abstractC2905oVA062 = AnonymousClass92.A0A;
        }
        return abstractC2757m4A082.A08(numValueOf3, numValueOf4, abstractC2905oVA062).A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    @Override // com.facebook.ads.redexgen.core.E5
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean A09(com.facebook.ads.redexgen.core.C2752lz r6) {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.93 r0 = r5.A0A
            boolean r0 = r0.A00
            r3 = -1
            if (r0 != 0) goto L36
            com.facebook.ads.redexgen.X.or r0 = r5.A02
            int r0 = r0.A06
            if (r0 == r3) goto L7a
            com.facebook.ads.redexgen.X.or r0 = r5.A02
            int r4 = r0.A06
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.C2752lz.A0I
            r0 = 5
            r1 = r2[r0]
            r0 = 0
            r2 = r2[r0]
            r0 = 5
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L7c
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.C2752lz.A0I
            java.lang.String r1 = "4j0Ebeo7wJOJZxGoc5hIgJQJaA3nIP6d"
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "7JU6hRyIHJ6Xx4Pnq3EsCWmSiYve8JpD"
            r0 = 0
            r2[r0] = r1
            com.facebook.ads.redexgen.X.or r0 = r6.A02
            int r0 = r0.A06
            if (r4 != r0) goto L7a
        L36:
            com.facebook.ads.redexgen.X.93 r0 = r5.A0A
            boolean r0 = r0.A02
            if (r0 != 0) goto L50
            com.facebook.ads.redexgen.X.or r0 = r5.A02
            java.lang.String r0 = r0.A0W
            if (r0 == 0) goto L7a
            com.facebook.ads.redexgen.X.or r0 = r5.A02
            java.lang.String r1 = r0.A0W
            com.facebook.ads.redexgen.X.or r0 = r6.A02
            java.lang.String r0 = r0.A0W
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L7a
        L50:
            com.facebook.ads.redexgen.X.93 r0 = r5.A0A
            boolean r0 = r0.A03
            if (r0 != 0) goto L66
            com.facebook.ads.redexgen.X.or r0 = r5.A02
            int r0 = r0.A0G
            if (r0 == r3) goto L7a
            com.facebook.ads.redexgen.X.or r0 = r5.A02
            int r1 = r0.A0G
            com.facebook.ads.redexgen.X.or r0 = r6.A02
            int r0 = r0.A0G
            if (r1 != r0) goto L7a
        L66:
            com.facebook.ads.redexgen.X.93 r0 = r5.A0A
            boolean r0 = r0.A01
            if (r0 != 0) goto L78
            boolean r1 = r5.A0H
            boolean r0 = r6.A0H
            if (r1 != r0) goto L7a
            boolean r1 = r5.A0G
            boolean r0 = r6.A0G
            if (r1 != r0) goto L7a
        L78:
            r0 = 1
        L79:
            return r0
        L7a:
            r0 = 0
            goto L79
        L7c:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C2752lz.A09(com.facebook.ads.redexgen.X.lz):boolean");
    }

    @Override // com.facebook.ads.redexgen.core.E5
    public final int A08() {
        return this.A09;
    }
}
