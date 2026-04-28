package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2037Zs {
    public static void A00(View view, boolean z3, View.OnClickListener onClickListener) {
        if (!z3) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z3) {
                return;
            }
            ViewOnClickListenerC2036Zr viewOnClickListenerC2036Zr = new ViewOnClickListenerC2036Zr(onClickListener);
            view.setOnClickListener(viewOnClickListenerC2036Zr);
            view.setOnTouchListener(new ViewOnTouchListenerC2035Zq(viewOnClickListenerC2036Zr));
        }
    }
}
