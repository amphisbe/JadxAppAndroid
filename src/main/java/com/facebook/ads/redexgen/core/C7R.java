package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@MetaExoPlayerCustomization("Exo version is final but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
public final class C7R implements InterfaceC2578iw {
    public static byte[] A03;
    public static String[] A04 = {"jtWHdC1JS00IQCACyTEvOJEMPrvoo3Ob", "eCCt1HwS4IToKXyi1WzLFL1R4PlgsDM4", "yXgy4dLxj37Ni2Ba12KifyhgeRBIXCXp", "5p7nRT0g4n3u8StY", "28aCkGMBHBRgMUJ0i4knnGO", "XAmyqmpuCXa4X38XkweYk7F1knbiAlXr", "krkFdswQPRExlipS29WIEjh8hbH7SBjj", "jb"};

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public long A00;

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public final long A01;

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public final TreeSet<C1686Lx> A02 = new TreeSet<>(new Comparator() { // from class: com.facebook.ads.redexgen.X.MB
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C7R.A00((C1686Lx) obj, (C1686Lx) obj2);
        }
    });

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{46, 61, 34, 40, 63, 8, 42, 40, 35, 46};
    }

    static {
        A02();
    }

    public C7R(long j) {
        this.A01 = j;
    }

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public static int A00(C1686Lx c1686Lx, C1686Lx c1686Lx2) {
        if (c1686Lx.A00 - c1686Lx2.A00 == 0) {
            return c1686Lx.compareTo(c1686Lx2);
        }
        return c1686Lx.A00 < c1686Lx2.A00 ? -1 : 1;
    }

    private void A03(InterfaceC1676Ln interfaceC1676Ln, long j) {
        C4S.A02(A01(0, 10, 87));
        while (this.A00 + j > this.A01 && !this.A02.isEmpty()) {
            C1686Lx c1686LxFirst = this.A02.first();
            if (A04[1].charAt(10) != 'T') {
                throw new RuntimeException();
            }
            A04[4] = "DjrmhsDHxGC2SVigK1e7Rl2";
            interfaceC1676Ln.AHl(c1686LxFirst);
        }
        C4S.A00();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1675Lm
    public final void AFJ(InterfaceC1676Ln interfaceC1676Ln, C1686Lx c1686Lx) {
        this.A02.add(c1686Lx);
        this.A00 += c1686Lx.A01;
        A03(interfaceC1676Ln, 0L);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1675Lm
    public final void AFK(InterfaceC1676Ln interfaceC1676Ln, C1686Lx c1686Lx) {
        this.A02.remove(c1686Lx);
        this.A00 -= c1686Lx.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1675Lm
    public final void AFL(InterfaceC1676Ln interfaceC1676Ln, C1686Lx c1686Lx, C1686Lx c1686Lx2) {
        AFK(interfaceC1676Ln, c1686Lx);
        AFJ(interfaceC1676Ln, c1686Lx2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2578iw
    public final void AFM(InterfaceC1676Ln interfaceC1676Ln, String str, long j, long j9) {
        if (j9 != -1) {
            A03(interfaceC1676Ln, j9);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2578iw
    public final boolean AHz() {
        return true;
    }
}
