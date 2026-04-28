package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC2077aY implements Runnable {
    public final /* synthetic */ C1634Jx A00;

    public RunnableC2077aY(C1634Jx c1634Jx) {
        this.A00 = c1634Jx;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A02 = true;
            if (((AbstractC2083ae) this.A00).A06.A0E() != null) {
                ((AbstractC2083ae) this.A00).A06.A0E().AFE(true);
            }
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }
}
