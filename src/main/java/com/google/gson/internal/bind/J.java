package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import java.util.Currency;

/* JADX INFO: loaded from: classes3.dex */
public final class J extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        String strX = c3517a.X();
        try {
            return Currency.getInstance(strX);
        } catch (IllegalArgumentException e2) {
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Failed parsing '", strX, "' as Currency; at path ");
            sbK.append(c3517a.s());
            throw new com.google.gson.y(sbK.toString(), e2);
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        c3519c.Q(((Currency) obj).getCurrencyCode());
    }
}
