package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC1993Ya implements View.OnClickListener {
    public final /* synthetic */ C1995Yc A00;

    public ViewOnClickListenerC1993Ya(C1995Yc c1995Yc) {
        this.A00 = c1995Yc;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A04.AAg();
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }
}
