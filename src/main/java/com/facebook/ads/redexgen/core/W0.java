package com.facebook.ads.redexgen.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class W0 {
    public static final AtomicReference<InterfaceC1942Vz> A00 = new AtomicReference<>(null);

    public static InterfaceC1942Vz A00() {
        InterfaceC1942Vz errorLogger = A00.get();
        if (errorLogger == null) {
            return new PR();
        }
        return errorLogger;
    }

    public static void A01(InterfaceC1942Vz interfaceC1942Vz) {
        A00.set(interfaceC1942Vz);
    }
}
