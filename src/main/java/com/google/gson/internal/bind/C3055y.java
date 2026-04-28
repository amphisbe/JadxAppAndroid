package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.gson.internal.bind.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3055y extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        EnumC3518b enumC3518bZ = c3517a.Z();
        if (enumC3518bZ != EnumC3518b.f32370i) {
            return enumC3518bZ == EnumC3518b.f32369h ? Boolean.toString(c3517a.G()) : c3517a.X();
        }
        c3517a.U();
        return null;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        c3519c.Q((String) obj);
    }
}
