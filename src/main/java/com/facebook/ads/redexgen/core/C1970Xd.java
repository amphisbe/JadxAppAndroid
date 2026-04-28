package com.facebook.ads.redexgen.core;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1970Xd {
    public static C1970Xd A02;
    public final C1750Om A00;
    public final C1972Xf A01;

    public C1970Xd(C2249dL c2249dL, Executor executor, TE te) {
        this.A01 = new C1972Xf(c2249dL);
        this.A00 = new C1750Om(executor, te, c2249dL);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C2249dL c2249dL, Executor executor, TE te) {
        if (!U7.A1X(c2249dL)) {
            return;
        }
        if (A02 == null) {
            A02 = new C1970Xd(c2249dL, executor, te);
            A02.A00();
        } else {
            A02.A02(te);
        }
    }

    private void A02(TE te) {
        this.A00.A07(te);
    }
}
