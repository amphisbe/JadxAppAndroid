package com.facebook.ads.redexgen.core;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1525Fr extends AbstractRunnableC1936Vt {
    public final /* synthetic */ InterfaceC2199cW A00;
    public final /* synthetic */ C2200cX A01;

    public C1525Fr(C2200cX c2200cX, InterfaceC2199cW interfaceC2199cW) {
        this.A01 = c2200cX;
        this.A00 = interfaceC2199cW;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1936Vt
    public final void A07() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new C1526Fs(this));
        this.A01.startAnimation(alphaAnimation);
    }
}
