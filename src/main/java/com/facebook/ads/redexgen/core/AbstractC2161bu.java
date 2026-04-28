package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2161bu {
    public static String[] A00 = {"M7M7680JiQXMJzeuHBUdBK3CqcsunIE3", "7YJQc0MEUr6fNb1HoLhvfznehf2fNPi1", "fqXve0BGHc", "EJDyhBK8ScH8NN0H4G45MCvGKFSIU6i3", "lE5hsHUrpnTpaSUAUiDOdKdDJm2EXpBt", "fXhWa5fzMs", "jGMjXmbPjJmsUXbAj46daPhZmilD9JtA", "gy7nSuWAyo"};
    public static final Map<String, WeakReference<C2160bt>> A01 = new HashMap();

    public static int A00() {
        Map<String, WeakReference<C2160bt>> map = A01;
        if (A00[4].charAt(3) != 'h') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[3] = "KcOG1rzwVGm5OqslsWQoAqhkYEC7FRij";
        strArr[1] = "Dhj4Lprngz6YVn4AutwbBiUWJOZdaDii";
        return map.size();
    }

    public static C2160bt A01(C2249dL c2249dL, AbstractC2524hy abstractC2524hy, int i7, InterfaceC2158br interfaceC2158br) {
        C2160bt c2160bt = new C2160bt(c2249dL, abstractC2524hy, c2249dL.A02().A0A(), i7);
        c2160bt.A0b(interfaceC2158br);
        c2160bt.A0X();
        A01.put(abstractC2524hy.A17(), new WeakReference<>(c2160bt));
        return c2160bt;
    }

    public static C2160bt A02(String str) {
        WeakReference<C2160bt> weakReference = A01.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC2524hy abstractC2524hy, C2160bt c2160bt) {
        A01.put(abstractC2524hy.A17(), new WeakReference<>(c2160bt));
    }

    public static void A04(String str) {
        A01.remove(str);
    }
}
