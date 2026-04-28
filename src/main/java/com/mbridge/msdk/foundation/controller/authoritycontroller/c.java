package com.mbridge.msdk.foundation.controller.authoritycontroller;

import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes3.dex */
public class c extends b {
    private static volatile c j;

    private c() {
        h();
    }

    public static void c(boolean z3) {
    }

    public static boolean l() {
        return true;
    }

    public static c m() {
        if (j == null) {
            synchronized (c.class) {
                try {
                    if (j == null) {
                        j = new c();
                    }
                } finally {
                }
            }
        }
        return j;
    }

    @Override // com.mbridge.msdk.foundation.controller.authoritycontroller.b
    public int a(g gVar, String str) {
        if (gVar == null) {
            gVar = h.b().a();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return gVar.t0();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return gVar.s0();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
            return gVar.u0();
        }
        return -1;
    }

    public boolean c(String str) {
        boolean z3;
        g gVarH = N.h(h.b());
        if (gVarH == null) {
            gVarH = h.b().a();
            z3 = true;
        } else {
            z3 = false;
        }
        int iH0 = gVarH.h0();
        boolean z7 = iH0 != 0 ? iH0 == 1 && a(gVarH, str) == 1 : a(str) == 1 && a(gVarH, str) == 1;
        if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
            z7 = a(str) == 1;
        }
        return (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) && m().e() == 2) ? (gVarH.E0() || z3 || a(str) != 1) ? false : true : z7;
    }
}
