package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes3.dex */
public final class L extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(c3517a.X(), "_");
        String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        Locale locale = (Locale) obj;
        c3519c.Q(locale == null ? null : locale.toString());
    }
}
