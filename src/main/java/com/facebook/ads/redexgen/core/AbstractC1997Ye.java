package com.facebook.ads.redexgen.core;

import android.view.View;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1997Ye {
    public static String[] A00 = {"B", "b", "N7Y4O4Xp0bXRpwQYmrnUbbD5XPNn0nfl", "PsTgqcCc8jcMoxm2RXWy1mA6rhf59", "zMLnehec4ICfDGOtTSDp3symXOGZpaRx", "AnvCnC9uV", "JoTWE5M61fQkMjrwCjPz5KG5vu8cqeKb", "O6aKPphMSjoWO4xDWlhiQ7T2kp0fs"};
    public static final int A01 = (int) (AbstractC1952Wl.A02 * 200.0f);
    public static final int A03 = (int) (AbstractC1952Wl.A02 * 200.0f);
    public static final int A02 = (int) (AbstractC1952Wl.A02 * 50.0f);

    public static EnumC1692Md A00(NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return EnumC1692Md.A04;
        }
        if (A03(nativeAdLayout)) {
            return EnumC1692Md.A05;
        }
        return EnumC1692Md.A03;
    }

    public static AbstractC1996Yd A01(C2249dL c2249dL, US us, String str, View view) {
        if (view == null) {
            return null;
        }
        int w9 = view.getWidth();
        int height = view.getHeight();
        if (w9 >= A01 && height >= A01) {
            return new LS(c2249dL, us, str);
        }
        if (w9 >= A03) {
            int i7 = A02;
            String[] strArr = A00;
            if (strArr[6].charAt(28) == strArr[4].charAt(28)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[7] = "MXaU9iKOIfaGo19ccmM4SYJQh1BEv";
            strArr2[3] = "urarsFS1owFx4szCeqq2cq67A77KP";
            if (height >= i7) {
                return new LU(c2249dL, us, str);
            }
        }
        return null;
    }

    public static LV A02(C2249dL c2249dL, US us, String str, N9 n92, InterfaceC1981Xo interfaceC1981Xo, InterfaceC1980Xn interfaceC1980Xn) {
        return new LV(c2249dL, us, str, n92, interfaceC1981Xo, interfaceC1980Xn);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean A03(com.facebook.ads.NativeAdLayout r6) {
        /*
            int r5 = r6.getWidth()
            int r4 = r6.getHeight()
            int r0 = com.facebook.ads.redexgen.core.AbstractC1997Ye.A01
            if (r5 < r0) goto L10
            int r0 = com.facebook.ads.redexgen.core.AbstractC1997Ye.A01
            if (r4 >= r0) goto L2a
        L10:
            int r3 = com.facebook.ads.redexgen.core.AbstractC1997Ye.A03
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.AbstractC1997Ye.A00
            r0 = 1
            r1 = r2[r0]
            r0 = 0
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L2c
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L2a:
            r0 = 0
            goto L3f
        L2c:
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.AbstractC1997Ye.A00
            java.lang.String r1 = "e"
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "I"
            r0 = 0
            r2[r0] = r1
            if (r5 < r3) goto L3e
            int r0 = com.facebook.ads.redexgen.core.AbstractC1997Ye.A02
            if (r4 >= r0) goto L2a
        L3e:
            r0 = 1
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.AbstractC1997Ye.A03(com.facebook.ads.NativeAdLayout):boolean");
    }
}
