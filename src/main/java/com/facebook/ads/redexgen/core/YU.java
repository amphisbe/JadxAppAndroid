package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YU implements InterfaceC1926Vj {
    @Override // com.facebook.ads.redexgen.core.InterfaceC1926Vj
    public final void AHp(Throwable th, Object obj) {
        if (obj instanceof SM) {
            C2249dL adContext = ((SM) obj).A6e();
            if (adContext != null) {
                adContext.A0Q(th);
                return;
            }
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        Context context = ((View) obj).getContext();
        if (!(context instanceof C2249dL)) {
            return;
        }
        ((C2249dL) context).A0Q(th);
    }
}
