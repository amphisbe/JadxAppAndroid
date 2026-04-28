package com.mbridge.msdk.util;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.MBConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Boolean f29068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Boolean f29069b;

    public static boolean a() {
        if (f29068a == null) {
            try {
                boolean z3 = Integer.parseInt(String.valueOf(MBConfiguration.SDK_VERSION.charAt(10))) == 2;
                f29068a = Boolean.valueOf(z3);
                return z3;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("CommonUtils", "isChina", e2);
                }
            }
        }
        return f29068a != null && f29068a.booleanValue();
    }

    public static boolean b() {
        if (f29069b == null) {
            try {
                boolean z3 = Integer.parseInt(String.valueOf(MBConfiguration.SDK_VERSION.charAt(10))) == 1;
                f29069b = Boolean.valueOf(z3);
                return z3;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("CommonUtils", "isOversea", e2);
                }
            }
        }
        return f29069b != null && f29069b.booleanValue();
    }
}
