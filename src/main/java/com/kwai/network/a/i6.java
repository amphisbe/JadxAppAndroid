package com.kwai.network.a;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final class i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i6 f22339a = new i6();

    static {
        System.loadLibrary("alliance");
    }

    public final String a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b8 : bArr) {
            String hexString = Integer.toHexString(b8 & 255);
            Intrinsics.checkNotNullExpressionValue(hexString, "Integer.toHexString(bytes[i].toInt() and 0xFF)");
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            Locale locale = Locale.ROOT;
            sb2.append(AbstractC4549a.j(locale, "Locale.ROOT", hexString, locale, "(this as java.lang.String).toLowerCase(locale)"));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sign.toString()");
        return string;
    }
}
