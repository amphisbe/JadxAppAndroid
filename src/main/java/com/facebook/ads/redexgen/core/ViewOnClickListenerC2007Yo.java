package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC2007Yo implements View.OnClickListener {
    public final /* synthetic */ C2000Yh A00;
    public final /* synthetic */ LU A01;

    public ViewOnClickListenerC2007Yo(LU lu, C2000Yh c2000Yh) {
        this.A01 = lu;
        this.A00 = c2000Yh;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0B.AEC(O4.A06);
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
        }
    }
}
