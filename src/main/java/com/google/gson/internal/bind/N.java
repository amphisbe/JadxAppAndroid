package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.util.BitSet;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class N extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        boolean zG;
        BitSet bitSet = new BitSet();
        c3517a.d();
        EnumC3518b enumC3518bZ = c3517a.Z();
        int i7 = 0;
        while (enumC3518bZ != EnumC3518b.f32363b) {
            int iOrdinal = enumC3518bZ.ordinal();
            if (iOrdinal == 5 || iOrdinal == 6) {
                int iK = c3517a.K();
                if (iK == 0) {
                    zG = false;
                } else {
                    if (iK != 1) {
                        StringBuilder sbQ = AbstractC3879d.q(iK, "Invalid bitset value ", ", expected 0 or 1; at path ");
                        sbQ.append(c3517a.s());
                        throw new com.google.gson.y(sbQ.toString());
                    }
                    zG = true;
                }
            } else {
                if (iOrdinal != 7) {
                    throw new com.google.gson.y("Invalid bitset value type: " + enumC3518bZ + "; at path " + c3517a.p());
                }
                zG = c3517a.G();
            }
            if (zG) {
                bitSet.set(i7);
            }
            i7++;
            enumC3518bZ = c3517a.Z();
        }
        c3517a.m();
        return bitSet;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        c3519c.h();
        int length = bitSet.length();
        for (int i7 = 0; i7 < length; i7++) {
            c3519c.I(bitSet.get(i7) ? 1L : 0L);
        }
        c3519c.m();
    }
}
