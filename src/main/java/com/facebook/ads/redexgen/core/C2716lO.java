package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2716lO implements H1 {
    public final byte[] A00 = new byte[4096];

    @Override // com.facebook.ads.redexgen.core.H1
    public final /* synthetic */ int AI5(AnonymousClass20 anonymousClass20, int i7, boolean z3) {
        return AbstractC1558Gy.A00(this, anonymousClass20, i7, z3);
    }

    @Override // com.facebook.ads.redexgen.core.H1
    public final /* synthetic */ void AI7(C4J c4j, int i7) {
        AbstractC1558Gy.A01(this, c4j, i7);
    }

    @Override // com.facebook.ads.redexgen.core.H1
    public final void A6W(C2926or c2926or) {
    }

    @Override // com.facebook.ads.redexgen.core.H1
    public final int AI6(AnonymousClass20 anonymousClass20, int i7, boolean z3, int i9) throws IOException {
        int bytesSkipped = anonymousClass20.read(this.A00, 0, Math.min(this.A00.length, i7));
        if (bytesSkipped == -1) {
            if (z3) {
                return -1;
            }
            throw new EOFException();
        }
        return bytesSkipped;
    }

    @Override // com.facebook.ads.redexgen.core.H1
    public final void AI8(C4J c4j, int i7, int i9) {
        c4j.A0g(i7);
    }

    @Override // com.facebook.ads.redexgen.core.H1
    public final void AIA(long j, int i7, int i9, int i10, C1559Gz c1559Gz) {
    }

    @Override // com.facebook.ads.redexgen.core.H1
    @MetaExoPlayerCustomization("New API added for Meta")
    public final void AJu(Uri uri) {
    }
}
