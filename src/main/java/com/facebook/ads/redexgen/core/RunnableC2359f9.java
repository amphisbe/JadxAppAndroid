package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC2359f9 implements Runnable {
    public final /* synthetic */ C1427Bw A00;

    public RunnableC2359f9(C1427Bw c1427Bw) {
        this.A00 = c1427Bw;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            C1427Bw.A03(this.A00);
            throw null;
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }
}
