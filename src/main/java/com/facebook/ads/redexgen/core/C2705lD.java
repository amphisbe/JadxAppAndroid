package com.facebook.ads.redexgen.core;

import java.util.Objects;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2705lD extends GQ {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2705lD(final C1541Gh c1541Gh, int i7, long j, long j9) {
        super(new GL() { // from class: com.facebook.ads.redexgen.X.lF
            @Override // com.facebook.ads.redexgen.core.GL
            public final long AJf(long j10) {
                return c1541Gh.A07(j10);
            }
        }, new C2706lE(c1541Gh, i7), c1541Gh.A06(), 0L, c1541Gh.A09, j, j9, c1541Gh.A05(), Math.max(6, c1541Gh.A06));
        Objects.requireNonNull(c1541Gh);
    }
}
