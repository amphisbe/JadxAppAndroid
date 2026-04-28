package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC2024Zf implements Runnable {
    public final /* synthetic */ C2025Zg A00;
    public final /* synthetic */ InterfaceC2026Zh A01;

    public RunnableC2024Zf(C2025Zg c2025Zg, InterfaceC2026Zh interfaceC2026Zh) {
        this.A00 = c2025Zg;
        this.A01 = interfaceC2026Zh;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            this.A01.ACO();
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }
}
