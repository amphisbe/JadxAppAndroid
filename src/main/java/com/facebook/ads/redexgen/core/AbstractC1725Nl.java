package com.facebook.ads.redexgen.core;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1725Nl {

    @Nullable
    public static HandlerC1724Nk A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static HandlerC1724Nk A00(C2223cu c2223cu) {
        if (A00 == null) {
            A00 = new HandlerC1724Nk(c2223cu);
        }
        return A00;
    }

    public static void A01(C2223cu c2223cu) {
        if (UA.A0F(c2223cu)) {
            A03(c2223cu);
        }
    }

    public static void A02(C2223cu c2223cu) {
        if (UA.A0E(c2223cu)) {
            A03(c2223cu);
        }
    }

    public static void A03(C2223cu c2223cu) {
        if (A01.compareAndSet(false, true)) {
            XJ.A01.execute(new C2459go(c2223cu));
        }
    }
}
