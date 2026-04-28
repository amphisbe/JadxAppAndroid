package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.El, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RunnableC1493El implements Runnable {
    public final InterfaceC1492Ek A00;

    public RunnableC1493El(InterfaceC1492Ek interfaceC1492Ek) {
        this.A00 = interfaceC1492Ek;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            this.A00.AE4();
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }
}
