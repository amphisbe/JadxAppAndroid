package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ox, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2931ox implements InterfaceC12112z {
    public final C2895oL A00 = new C2895oL();

    @MetaExoPlayerCustomization("Should be final")
    public abstract void A0H(int i7, long j);

    public final int A00() {
        long jA6z = A6z();
        long jA7k = A7k();
        if (jA6z == -9223372036854775807L || jA7k == -9223372036854775807L) {
            return 0;
        }
        if (jA7k == 0) {
            return 100;
        }
        return AbstractC12384a.A07((int) ((100 * jA6z) / jA7k), 0, 100);
    }

    public void A01() {
        AJV(false);
    }

    public final void A02() {
        A03(A7Z());
    }

    public final void A03(int i7) {
        A0H(i7, -9223372036854775807L);
    }

    public final void A04(long j) {
        A0H(A7Z(), j);
    }
}
