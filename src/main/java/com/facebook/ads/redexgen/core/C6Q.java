package com.facebook.ads.redexgen.core;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6Q, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6Q extends C2392fg {
    public InterfaceC2250dM A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A06(NativeAdLayout nativeAdLayout, C2249dL c2249dL, NativeAd nativeAd, C1909Ur c1909Ur) {
        C2063aK c2063aK = new C2063aK(c2249dL);
        MediaView mediaView = new MediaView(c2249dL);
        AdOptionsView adOptionsView = new AdOptionsView(c2249dL, nativeAd, nativeAdLayout);
        c1909Ur.A09(adOptionsView, 28);
        this.A00 = new EP(c2249dL, nativeAd, c1909Ur, C1792Qc.A0L(nativeAd.getInternalNativeAd()).A18(), c2063aK, mediaView, adOptionsView);
        XP.A0K(nativeAdLayout, c1909Ur.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, c2063aK, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.R8, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
