package com.facebook.ads.redexgen.core;

import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2731le implements InterfaceC1485Ed {
    public final int A00;

    public C2731le() {
        this(-1);
    }

    public C2731le(int i7) {
        this.A00 = i7;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1485Ed
    public final int A8R(int i7) {
        if (this.A00 == -1) {
            if (i7 == 7) {
                return 6;
            }
            return 3;
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1485Ed
    public final long A8m(C1484Ec c1484Ec) {
        IOException iOException = c1484Ec.A03;
        if ((iOException instanceof C11942i) || (iOException instanceof FileNotFoundException) || (iOException instanceof C13629h) || (iOException instanceof C1495En) || C12634z.A00(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((c1484Ec.A00 - 1) * 1000, 5000);
    }
}
