package com.hjq.gson.factory.other;

import com.google.gson.G;
import g7.C3517a;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes3.dex */
public class AutoToNumberStrategy implements G {
    @Override // com.google.gson.G
    public Number readNumber(C3517a c3517a) throws IOException {
        BigDecimal bigDecimal = new BigDecimal(c3517a.X());
        return bigDecimal.scale() > 0 ? Double.valueOf(bigDecimal.doubleValue()) : bigDecimal.compareTo(BigDecimal.valueOf(2147483647L)) > 0 ? Long.valueOf(bigDecimal.longValue()) : Integer.valueOf(bigDecimal.intValue());
    }
}
