package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1804Qo {
    public static byte[] A02;
    public static String[] A03 = {"TTkBeT", "dgqPpyxawDBTokVKz6usds7DGGljbLlG", "Om", "1", "lOfLhIubd0jJyTpTkNltmpZf14oHCLV9", "yX0qRkYxaN2cv8t3SuJSwpxSeia", "n9D4XHOOTGgVdLWa6Wuko3wZCERnKgc", "NKR9b6EIrIhl49GaATLNKeLdYiLud"};
    public final C2446gb<AbstractC1796Qg, C1802Qm> A00 = new C2446gb<>();
    public final OS<AbstractC1796Qg> A01 = new OS<>();

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 13);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {78, 118, 112, 119, 35, 115, 113, 108, 117, 106, 103, 102, 35, 101, 111, 98, 100, 35, 83, 81, 70, 35, 108, 113, 35, 83, 76, 80, 87};
        if (A03[1].charAt(27) != 'j') {
            throw new RuntimeException();
        }
        A03[0] = "DMTuNl";
        A02 = bArr;
    }

    static {
        A02();
    }

    private QJ A00(AbstractC1796Qg abstractC1796Qg, int i7) {
        C1802Qm c1802QmA0B;
        QJ info;
        int iA08 = this.A00.A08(abstractC1796Qg);
        if (iA08 >= 0 && (c1802QmA0B = this.A00.A0B(iA08)) != null) {
            int i9 = c1802QmA0B.A00;
            if (A03[2].length() != 2) {
                throw new RuntimeException();
            }
            A03[2] = "6x";
            if ((i9 & i7) != 0) {
                int i10 = c1802QmA0B.A00;
                int index = ~i7;
                c1802QmA0B.A00 = i10 & index;
                if (i7 == 4) {
                    info = c1802QmA0B.A02;
                } else if (i7 == 8) {
                    info = c1802QmA0B.A01;
                } else {
                    throw new IllegalArgumentException(A01(0, 29, 14));
                }
                int index2 = c1802QmA0B.A00;
                if ((index2 & 12) == 0) {
                    this.A00.A0A(iA08);
                    C1802Qm.A02(c1802QmA0B);
                }
                return info;
            }
        }
        return null;
    }

    public final QJ A03(AbstractC1796Qg abstractC1796Qg) {
        return A00(abstractC1796Qg, 8);
    }

    public final QJ A04(AbstractC1796Qg abstractC1796Qg) {
        return A00(abstractC1796Qg, 4);
    }

    public final AbstractC1796Qg A05(long j) {
        return this.A01.A08(j);
    }

    public final void A06() {
        this.A00.clear();
        this.A01.A09();
    }

    public final void A07() {
        C1802Qm.A01();
    }

    public final void A08(long j, AbstractC1796Qg abstractC1796Qg) {
        this.A01.A0B(j, abstractC1796Qg);
    }

    public final void A09(AbstractC1796Qg abstractC1796Qg) {
        C1802Qm c1802QmA00 = this.A00.get(abstractC1796Qg);
        if (c1802QmA00 == null) {
            c1802QmA00 = C1802Qm.A00();
            this.A00.put(abstractC1796Qg, c1802QmA00);
        }
        c1802QmA00.A00 |= 1;
    }

    public final void A0A(AbstractC1796Qg abstractC1796Qg) {
        C1802Qm c1802Qm = this.A00.get(abstractC1796Qg);
        if (c1802Qm == null) {
            return;
        }
        c1802Qm.A00 &= -2;
    }

    public final void A0B(AbstractC1796Qg abstractC1796Qg) {
        int iA06 = this.A01.A06() - 1;
        while (true) {
            if (iA06 < 0) {
                break;
            }
            if (abstractC1796Qg == this.A01.A07(iA06)) {
                this.A01.A0A(iA06);
                break;
            }
            iA06--;
        }
        C1802Qm info = this.A00.remove(abstractC1796Qg);
        if (info != null) {
            C1802Qm.A02(info);
        }
    }

    public final void A0C(AbstractC1796Qg abstractC1796Qg) {
        A0A(abstractC1796Qg);
    }

    public final void A0D(AbstractC1796Qg abstractC1796Qg, QJ qj) {
        C1802Qm c1802QmA00 = this.A00.get(abstractC1796Qg);
        if (c1802QmA00 == null) {
            c1802QmA00 = C1802Qm.A00();
            this.A00.put(abstractC1796Qg, c1802QmA00);
        }
        c1802QmA00.A00 |= 2;
        c1802QmA00.A02 = qj;
    }

    public final void A0E(AbstractC1796Qg abstractC1796Qg, QJ qj) {
        C1802Qm c1802QmA00 = this.A00.get(abstractC1796Qg);
        if (c1802QmA00 == null) {
            c1802QmA00 = C1802Qm.A00();
            this.A00.put(abstractC1796Qg, c1802QmA00);
        }
        c1802QmA00.A01 = qj;
        c1802QmA00.A00 |= 8;
    }

    public final void A0F(AbstractC1796Qg abstractC1796Qg, QJ qj) {
        C1802Qm c1802QmA00 = this.A00.get(abstractC1796Qg);
        if (c1802QmA00 == null) {
            c1802QmA00 = C1802Qm.A00();
            this.A00.put(abstractC1796Qg, c1802QmA00);
        }
        c1802QmA00.A02 = qj;
        c1802QmA00.A00 |= 4;
    }

    public final void A0G(InterfaceC1803Qn interfaceC1803Qn) {
        for (int size = this.A00.size() - 1; size >= 0; size--) {
            AbstractC1796Qg abstractC1796QgA09 = this.A00.A09(size);
            C1802Qm c1802QmA0A = this.A00.A0A(size);
            if ((c1802QmA0A.A00 & 3) == 3) {
                interfaceC1803Qn.AJo(abstractC1796QgA09);
            } else {
                int index = c1802QmA0A.A00;
                if ((index & 1) != 0) {
                    if (c1802QmA0A.A02 == null) {
                        interfaceC1803Qn.AJo(abstractC1796QgA09);
                    } else {
                        interfaceC1803Qn.AGR(abstractC1796QgA09, c1802QmA0A.A02, c1802QmA0A.A01);
                    }
                } else if ((c1802QmA0A.A00 & 14) == 14) {
                    interfaceC1803Qn.AGP(abstractC1796QgA09, c1802QmA0A.A02, c1802QmA0A.A01);
                } else if ((c1802QmA0A.A00 & 12) == 12) {
                    interfaceC1803Qn.AGT(abstractC1796QgA09, c1802QmA0A.A02, c1802QmA0A.A01);
                } else {
                    int index2 = c1802QmA0A.A00;
                    if ((index2 & 4) != 0) {
                        interfaceC1803Qn.AGR(abstractC1796QgA09, c1802QmA0A.A02, null);
                    } else {
                        int index3 = c1802QmA0A.A00;
                        if ((index3 & 8) != 0) {
                            QJ qj = c1802QmA0A.A02;
                            if (A03[4].charAt(6) == 'y') {
                                throw new RuntimeException();
                            }
                            A03[7] = "pRTOxDzzIVV0VuKMKqyuKOShfW9n8";
                            interfaceC1803Qn.AGP(abstractC1796QgA09, qj, c1802QmA0A.A01);
                        } else {
                            continue;
                        }
                    }
                }
            }
            C1802Qm.A02(c1802QmA0A);
        }
    }

    public final boolean A0H(AbstractC1796Qg abstractC1796Qg) {
        C1802Qm record = this.A00.get(abstractC1796Qg);
        return (record == null || (record.A00 & 1) == 0) ? false : true;
    }

    public final boolean A0I(AbstractC1796Qg abstractC1796Qg) {
        C1802Qm record = this.A00.get(abstractC1796Qg);
        return (record == null || (record.A00 & 4) == 0) ? false : true;
    }
}
