package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class Z9 {
    public static ImageView A00(final C2249dL c2249dL, final C1892Ua c1892Ua, final AbstractC2524hy abstractC2524hy, final InterfaceC1980Xn interfaceC1980Xn, final Z5 z52, Handler handler, Z6 z62) {
        c2249dL.A0F().AAv(z52.name().toLowerCase(Locale.US));
        return abstractC2524hy.A2F() ? new Z4(c2249dL, handler, z62, abstractC2524hy.A1y(), new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Z7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2249dL c2249dL2 = c2249dL;
                C1892Ua c1892Ua2 = c1892Ua;
                InterfaceC1980Xn interfaceC1980Xn2 = interfaceC1980Xn;
                Z5 z53 = z52;
                AbstractC2524hy abstractC2524hy2 = abstractC2524hy;
                Z9.A04(c2249dL2, c1892Ua2, interfaceC1980Xn2, z53, abstractC2524hy2.A25(), abstractC2524hy2.A23());
            }
        }) : new ZA(c2249dL, new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Z8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2249dL c2249dL2 = c2249dL;
                C1892Ua c1892Ua2 = c1892Ua;
                InterfaceC1980Xn interfaceC1980Xn2 = interfaceC1980Xn;
                Z5 z53 = z52;
                AbstractC2524hy abstractC2524hy2 = abstractC2524hy;
                Z9.A04(c2249dL2, c1892Ua2, interfaceC1980Xn2, z53, abstractC2524hy2.A25(), abstractC2524hy2.A23());
            }
        });
    }

    public static ImageView A01(C2249dL c2249dL, C1892Ua c1892Ua, AbstractC2524hy abstractC2524hy, Z5 z52, InterfaceC1980Xn interfaceC1980Xn, Handler handler) {
        return A00(c2249dL, c1892Ua, abstractC2524hy, interfaceC1980Xn, z52, handler, Z6.A03);
    }

    public static void A04(C2249dL c2249dL, C1892Ua c1892Ua, InterfaceC1980Xn interfaceC1980Xn, Z5 z52, String str, N9 n92) {
        if (c1892Ua != null) {
            c1892Ua.A04(UZ.A0A, null);
        }
        c2249dL.A0F().AAu(z52.name().toLowerCase(Locale.US));
        if (O3.A00(c2249dL.A02()).A0O(c2249dL.A02(), true)) {
            interfaceC1980Xn.AAf(str, n92);
        } else {
            if (TextUtils.isEmpty(n92.A00())) {
                return;
            }
            WN.A0O(new WN(), c2249dL, WQ.A00(n92.A00()), str);
        }
    }
}
