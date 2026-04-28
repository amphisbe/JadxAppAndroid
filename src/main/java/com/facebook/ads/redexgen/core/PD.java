package com.facebook.ads.redexgen.core;

import com.google.common.primitives.ElementTypesAreNonnullByDefault;

/* JADX INFO: loaded from: assets/audience_network.dex */
@ElementTypesAreNonnullByDefault
public abstract class PD {
    public static int A00(boolean a3, boolean b8) {
        if (a3 == b8) {
            return 0;
        }
        return a3 ? 1 : -1;
    }
}
