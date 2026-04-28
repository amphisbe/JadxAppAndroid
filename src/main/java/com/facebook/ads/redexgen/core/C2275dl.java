package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2275dl implements LA {
    public static byte[] A01;
    public static String[] A02 = {"DkadTd3hzRbbbOHMxE7l2HcIgF77c2Wg", "0ZuZJmAU8cZIcQf3szyGmXM5AilOTJtQ", "s7OtZpyonCiYFMYFU1WCjmQvHXym6FPj", "3vySfQzjuhiXchKud6RTPthf0ulaYdWV", "CDvhYqwZm7dYJUP65EPDHmFcAmisUun7", "F", "FueLju8lXT0mR7zmJE5", "4fFvsSsvSh6WJapTHyxRGbQ9SIVR6447"};
    public final /* synthetic */ C2223cu A00;

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {-89, -85, -97, -91, -93};
        String[] strArr = A02;
        if (strArr[4].charAt(11) == strArr[0].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[4] = "8YVOAkqjlCZIfPO923uAjm7vB9HJVDjx";
        strArr2[0] = "zjuPMStvlm1D7VGZIKzQB2odE0473uv0";
        A01 = bArr;
    }

    static {
        A01();
    }

    public C2275dl(C2223cu c2223cu) {
        this.A00 = c2223cu;
    }

    @Override // com.facebook.ads.redexgen.core.LA
    public final void AAq(Throwable th) {
        this.A00.A08().AAy(A00(0, 5, 39), AbstractC1862Sv.A1e, new C1863Sw(th));
    }

    @Override // com.facebook.ads.redexgen.core.LA
    public final void AB4(Throwable th) {
        this.A00.A08().AAy(A00(0, 5, 39), AbstractC1862Sv.A1g, new C1863Sw(th));
    }

    @Override // com.facebook.ads.redexgen.core.LA
    public final void AGk(String str, int i7, String str2, Long l9, Long l10, C1658Kv c1658Kv) {
        SI.A05(this.A00, c1658Kv.A06, c1658Kv.A08, c1658Kv.A09, c1658Kv.A07, c1658Kv.A03, i7, str2, l9, l10, null);
    }

    @Override // com.facebook.ads.redexgen.core.LA
    public final void AGl(String str, boolean z3, C1658Kv c1658Kv) {
        SI.A04(this.A00, new SH(c1658Kv.A06, c1658Kv.A08, c1658Kv.A07, c1658Kv.A03, str), z3);
    }
}
