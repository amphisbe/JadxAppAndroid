package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class A8 implements SharedViewpointManager {
    public static boolean A07;
    public static byte[] A08;
    public static String[] A09 = {"BoSaZzMMCoBoab6kFzr2tWGVTni5", "Vk9jbaVPkS6rtGXBWv67wEIKcLe3GnXQ", "GJsVZyBqNYZRU43kGmqANe", "Uv9MZIJr", "GbPwVrzkFOEMxWNTB1P9oG5CUgrItJXy", "gWutc4DO", "1FOrRj10jdO8", "rnakDij4LZYpzXru71B"};
    public InterfaceC2979q2 A00;
    public InterfaceC2968pp A01;
    public C2955pb A02;
    public final InterfaceC2969pq A04;
    public final ViewpointQeConfig A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC2968pp A03 = new A9(this);

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-28};
    }

    static {
        A04();
        A07 = false;
    }

    public A8(ViewpointQeConfig viewpointQeConfig, InterfaceC2979q2 interfaceC2979q2, InterfaceC2969pq interfaceC2969pq) {
        this.A05 = viewpointQeConfig;
        this.A00 = interfaceC2979q2;
        this.A04 = interfaceC2969pq;
    }

    public static A8 A01() {
        return new A8(new ViewpointQeConfig(), new AC(), null);
    }

    private void A05(AbstractC2971ps abstractC2971ps, InterfaceC2976px interfaceC2976px, A6 a62) {
        this.A02 = C2955pb.A00(this.A05, abstractC2971ps, interfaceC2976px, a62);
        if (0 != 0) {
            this.A02.A01(null);
        }
        this.A02.A02(this.A03);
        String[] strArr = A09;
        if (strArr[4].charAt(11) == strArr[1].charAt(11)) {
            throw new RuntimeException();
        }
        A09[7] = "2MhPhimmgHBptxasGUILH2";
    }

    private void A06(DspViewableNode dspViewableNode, C2977q0 c2977q0) {
        C2955pb c2955pb = this.A02;
        if (c2955pb != null && dspViewableNode != null) {
            if (this.A05.A00 && c2977q0 != null) {
                c2955pb.A04(dspViewableNode, c2977q0);
            } else {
                c2955pb.A03(dspViewableNode);
            }
        }
    }

    private void A07(DspViewableNode dspViewableNode, C2977q0 c2977q0, C2973pu c2973pu) {
        C2955pb c2955pb = this.A02;
        if (c2955pb != null && dspViewableNode != null && c2973pu != null) {
            if (this.A05.A00 && c2977q0 != null) {
                c2973pu.A02 = dspViewableNode.hashCode() + A02(0, 1, 27) + c2973pu.A08 + c2977q0;
                c2955pb.A05(dspViewableNode, c2977q0, c2973pu);
            } else {
                c2955pb.A06(dspViewableNode, c2973pu);
            }
        }
    }

    public final void A08(View view) {
        A06(view != null ? ViewpointViewNode.A00(view) : null, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public final void A09(View view, C2973pu<?, ?> c2973pu) {
        A07(view != null ? ViewpointViewNode.A00(view) : null, null, c2973pu);
    }

    public final void A0A(AbstractC2971ps abstractC2971ps, View view) {
        if (abstractC2971ps != null && view != null) {
            A05(abstractC2971ps, new AA(view, this.A00), new C1H(null));
        }
    }
}
