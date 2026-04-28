package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC2059aG implements View.OnClickListener {
    public final /* synthetic */ C2061aI A00;

    public ViewOnClickListenerC2059aG(C2061aI c2061aI) {
        this.A00 = c2061aI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A05();
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }
}
