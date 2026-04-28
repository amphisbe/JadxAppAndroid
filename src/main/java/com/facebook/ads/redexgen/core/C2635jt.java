package com.facebook.ads.redexgen.core;

import android.util.SparseArray;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2635jt implements InterfaceC1639Kc {
    public static byte[] A02;
    public static String[] A03 = {"H5L2tIFZt", "7T8ctTOgfri2uFWYkrl4fLjFw3zYZmyw", "rpSuNqLmPSNrp8BaktpsZc4frut4njZi", "OS1ujTmztQNXT6hqD6nsoX0kfRSYmmsY", "PkY6KfFeVbpCvwlFdEj", "TmaVkoyYGnCbszGh0vcMc", "p0AihzwiszaEN", "o1l4pHohEGjnpBhSGl6NtukXiQnI0CCo"};
    public final int A00;
    public final List<C2926or> A01;

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private List<C2926or> A03(C1638Kb c1638Kb) {
        String strA02;
        int i7;
        if (A05(32)) {
            return this.A01;
        }
        C4J c4j = new C4J(c1638Kb.A03);
        List<C2926or> arrayList = this.A01;
        while (c4j.A07() > 0) {
            int iA0I = c4j.A0I();
            int iA09 = c4j.A09() + c4j.A0I();
            if (iA0I == 134) {
                arrayList = new ArrayList<>();
                int iA0I2 = c4j.A0I() & 31;
                for (int i9 = 0; i9 < iA0I2; i9++) {
                    String strA0W = c4j.A0W(3);
                    int iA0I3 = c4j.A0I();
                    boolean z3 = (iA0I3 & 128) != 0;
                    if (z3) {
                        strA02 = A02(19, 19, 47);
                        i7 = iA0I3 & 63;
                    } else {
                        strA02 = A02(0, 19, 57);
                        i7 = 1;
                    }
                    byte bA0I = (byte) c4j.A0I();
                    c4j.A0g(1);
                    List<byte[]> listA04 = null;
                    if (z3) {
                        boolean z7 = (bA0I & 64) != 0;
                        if (A03[5].length() != 21) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A03;
                        strArr[6] = "Fx9tcNCtSciYr";
                        strArr[4] = "fWuzF8xs7o61BMX22RC";
                        listA04 = C3U.A04(z7);
                    }
                    arrayList.add(new C2D().A11(strA02).A10(strA0W).A0Z(i7).A12(listA04).A14());
                }
            }
            c4j.A0f(iA09);
        }
        return arrayList;
    }

    public static void A04() {
        A02 = new byte[]{-30, -15, -15, -19, -22, -28, -30, -11, -22, -16, -17, -80, -28, -26, -30, -82, -73, -79, -71, -40, -25, -25, -29, -32, -38, -40, -21, -32, -26, -27, -90, -38, -36, -40, -92, -82, -89, -81, 12, 27, 27, 23, 20, 14, 12, 31, 20, 26, 25, -38, 33, 25, 15, -39, 15, 33, 13, -39, 12, 20, 31, -61, -46, -46, -50, -53, -59, -61, -42, -53, -47, -48, -111, -38, -113, -43, -59, -42, -57, -107, -105};
    }

    static {
        A04();
    }

    public C2635jt() {
        this(0);
    }

    @MetaExoPlayerCustomization("Replaces ImmutableList.of with MetaExoPlayerCustomizedCollections")
    public C2635jt(int i7) {
        this(i7, MetaExoPlayerCustomizedCollections.A03(new C2926or[0]));
    }

    public C2635jt(int i7, List<C2926or> list) {
        this.A00 = i7;
        this.A01 = list;
    }

    private KX A00(C1638Kb c1638Kb) {
        return new KX(A03(c1638Kb));
    }

    private C1644Kh A01(C1638Kb c1638Kb) {
        return new C1644Kh(A03(c1638Kb));
    }

    private boolean A05(int i7) {
        return (this.A00 & i7) != 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1639Kc
    public final SparseArray<InterfaceC1642Kf> A5I() {
        return new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1639Kc
    public final InterfaceC1642Kf A5N(int i7, C1638Kb c1638Kb) {
        switch (i7) {
            case 2:
            case 128:
                return new C2624ji(new C2632jq(A01(c1638Kb)));
            case 3:
            case 4:
                return new C2624ji(new C2626jk(c1638Kb.A01));
            case 15:
                if (A05(2)) {
                    return null;
                }
                return new C2624ji(new C2636ju(false, c1638Kb.A01));
            case 16:
                return new C2624ji(new C2631jp(A01(c1638Kb)));
            case 17:
                if (A05(2)) {
                    return null;
                }
                return new C2624ji(new C2627jl(c1638Kb.A01));
            case 21:
                return new C2624ji(new C2628jm());
            case 27:
                if (A05(4)) {
                    return null;
                }
                return new C2624ji(new C2630jo(A00(c1638Kb), A05(1), A05(8)));
            case 36:
                return new C2624ji(new C2629jn(A00(c1638Kb)));
            case 89:
                return new C2624ji(new C2633jr(c1638Kb.A02));
            case 129:
            case 135:
                return new C2624ji(new C2642k0(c1638Kb.A01));
            case 130:
                if (!A05(64)) {
                    return null;
                }
                break;
            case 134:
                if (A05(16)) {
                    return null;
                }
                return new C2619jd(new C2625jj(A02(61, 20, 26)));
            case 138:
                break;
            case 172:
                return new C2624ji(new C2639jx(c1638Kb.A01));
            case 257:
                return new C2619jd(new C2625jj(A02(38, 23, 99)));
            default:
                return null;
        }
        return new C2624ji(new C2634js(c1638Kb.A01));
    }
}
