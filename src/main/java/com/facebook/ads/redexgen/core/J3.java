package com.facebook.ads.redexgen.core;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class J3 implements InterfaceC2033Zo {
    public final /* synthetic */ C1603Is A00;

    public J3(C1603Is c1603Is) {
        this.A00 = c1603Is;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2033Zo
    public final void ADT(C2032Zn c2032Zn) {
        if (this.A00.A02 != null && c2032Zn.A00() != null) {
            this.A00.A02.setImageBitmap(c2032Zn.A00());
            this.A00.A02.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.A00.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }
}
