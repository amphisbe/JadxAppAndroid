package com.facebook.ads.redexgen.core;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC1777Pn implements Runnable {
    public final /* synthetic */ C12996j A00;
    public final /* synthetic */ ArrayList A01;

    public RunnableC1777Pn(C12996j c12996j, ArrayList arrayList) {
        this.A00 = c12996j;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (C1786Pw c1786Pw : this.A01) {
            this.A00.A0e(c1786Pw.A04, c1786Pw.A00, c1786Pw.A01, c1786Pw.A02, c1786Pw.A03);
        }
        this.A01.clear();
        this.A00.A05.remove(this.A01);
    }
}
