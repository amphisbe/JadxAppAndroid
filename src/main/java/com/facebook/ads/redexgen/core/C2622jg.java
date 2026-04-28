package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2622jg extends GQ {
    public C2622jg(C4R c4r, long j, long j9) {
        super(new C2721lU(), new C2623jh(c4r), j, 0L, j + 1, 0L, j9, 188L, 1000);
    }

    public static int A00(byte[] bArr, int i7) {
        return ((bArr[i7] & 255) << 24) | ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7 + 2] & 255) << 8) | (bArr[i7 + 3] & 255);
    }
}
