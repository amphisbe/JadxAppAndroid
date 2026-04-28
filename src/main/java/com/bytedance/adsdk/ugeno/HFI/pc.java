package com.bytedance.adsdk.ugeno.HFI;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static int ZAy(boolean z3, int i7, int i9) {
        if (i9 == 0 || !z3) {
            return i7;
        }
        int i10 = i7 - 512;
        int iAbs = Math.abs(i10) % i9;
        return (i10 >= 0 || iAbs == 0) ? iAbs : i9 - iAbs;
    }

    public static boolean ZAy(int i7, Collection<?> collection) {
        return i7 >= 0 && i7 < collection.size();
    }
}
