package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1457Db implements InterfaceC2263dZ {
    public final View A00;
    public final C2249dL A01;

    public C1457Db(C2249dL c2249dL, View view) {
        this.A01 = c2249dL;
        this.A00 = view;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2263dZ
    public final double A9N() {
        C2323eY result = C2322eX.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}
