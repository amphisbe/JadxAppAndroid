package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2955pb {
    public static C2955pb A03 = null;
    public final ViewpointQeConfig A00;
    public final ViewpointRegistry A01;
    public final C2966pm A02;

    public C2955pb(ViewpointQeConfig viewpointQeConfig, AbstractC2971ps abstractC2971ps, C2966pm c2966pm, ViewpointRegistry viewpointRegistry) {
        this.A00 = viewpointQeConfig;
        this.A01 = viewpointRegistry;
        this.A02 = c2966pm;
        abstractC2971ps.A03(new A4(c2966pm));
    }

    public static C2955pb A00(ViewpointQeConfig viewpointQeConfig, AbstractC2971ps abstractC2971ps, InterfaceC2976px interfaceC2976px, A6 a62) {
        C2955pb localsTestInstance = A03;
        if (localsTestInstance != null) {
            return localsTestInstance;
        }
        ViewpointRegistry viewpointRegistry = new ViewpointRegistry(viewpointQeConfig);
        return new C2955pb(viewpointQeConfig, abstractC2971ps, new C2966pm(viewpointQeConfig, interfaceC2976px, C1412Bg.A00, a62, viewpointRegistry, new Handler(Looper.getMainLooper())), viewpointRegistry);
    }

    public final void A01(InterfaceC2970pr interfaceC2970pr) {
        this.A02.A0E(interfaceC2970pr);
    }

    public final void A02(InterfaceC2968pp interfaceC2968pp) {
        this.A02.A0F(interfaceC2968pp);
    }

    public final void A03(DspViewableNode dspViewableNode) {
        A04(dspViewableNode, null);
    }

    public final void A04(DspViewableNode dspViewableNode, C2977q0 c2977q0) {
        if (this.A00.A00 && c2977q0 != null) {
            this.A01.A06(dspViewableNode, c2977q0);
        } else {
            this.A01.A05(dspViewableNode);
        }
    }

    public final void A05(DspViewableNode dspViewableNode, C2977q0 c2977q0, C2973pu c2973pu) {
        if (this.A00.A00 && c2977q0 != null) {
            this.A01.A07(dspViewableNode, c2977q0, c2973pu);
        } else {
            this.A01.A08(dspViewableNode, c2973pu);
        }
    }

    public final void A06(DspViewableNode dspViewableNode, C2973pu c2973pu) {
        A05(dspViewableNode, null, c2973pu);
    }
}
