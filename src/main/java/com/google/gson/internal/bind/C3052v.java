package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.gson.internal.bind.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3052v extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() != EnumC3518b.f32370i) {
            return Float.valueOf((float) c3517a.I());
        }
        c3517a.U();
        return null;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        Number numberValueOf = (Number) obj;
        if (numberValueOf == null) {
            c3519c.q();
            return;
        }
        if (!(numberValueOf instanceof Float)) {
            numberValueOf = Float.valueOf(numberValueOf.floatValue());
        }
        c3519c.P(numberValueOf);
    }
}
