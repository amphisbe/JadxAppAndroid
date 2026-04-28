package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC2173c6 implements Runnable {
    public final /* synthetic */ C12514n A00;

    public RunnableC2173c6(C12514n c12514n) {
        this.A00 = c12514n;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A07 = true;
            this.A00.A0M.AFE(true);
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }
}
