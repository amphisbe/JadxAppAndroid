package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.extractor.mkv.MatroskaExtractor;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2692kp implements I8 {
    public final /* synthetic */ MatroskaExtractor A00;

    public C2692kp(MatroskaExtractor matroskaExtractor) {
        this.A00 = matroskaExtractor;
    }

    @Override // com.facebook.ads.redexgen.core.I8
    public final void A4a(int i7, int i9, InterfaceC2715lN interfaceC2715lN) throws IOException {
        this.A00.A0U(i7, i9, interfaceC2715lN);
    }

    @Override // com.facebook.ads.redexgen.core.I8
    public final void A6F(int i7) throws C11942i {
        this.A00.A0S(i7);
    }

    @Override // com.facebook.ads.redexgen.core.I8
    public final void A6S(int i7, double d9) throws C11942i {
        this.A00.A0T(i7, d9);
    }

    @Override // com.facebook.ads.redexgen.core.I8
    public final int A7m(int i7) {
        return this.A00.A0R(i7);
    }

    @Override // com.facebook.ads.redexgen.core.I8
    public final void AA9(int i7, long j) throws C11942i {
        this.A00.A0V(i7, j);
    }

    @Override // com.facebook.ads.redexgen.core.I8
    public final boolean AAN(int i7) {
        return this.A00.A0Y(i7);
    }

    @Override // com.facebook.ads.redexgen.core.I8
    public final void AJO(int i7, long j, long j9) throws C11942i {
        this.A00.A0W(i7, j, j9);
    }

    @Override // com.facebook.ads.redexgen.core.I8
    public final void AJZ(int i7, String str) throws C11942i {
        this.A00.A0X(i7, str);
    }
}
