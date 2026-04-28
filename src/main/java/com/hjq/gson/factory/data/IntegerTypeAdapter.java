package com.hjq.gson.factory.data;

import com.google.gson.H;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes3.dex */
public class IntegerTypeAdapter extends H {

    /* JADX INFO: renamed from: com.hjq.gson.factory.data.IntegerTypeAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[EnumC3518b.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[6] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[5] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[8] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.google.gson.H
    public Integer read(C3517a c3517a) throws IOException {
        EnumC3518b enumC3518bZ = c3517a.Z();
        int iOrdinal = enumC3518bZ.ordinal();
        if (iOrdinal == 5) {
            String strX = c3517a.X();
            if (strX == null || "".equals(strX)) {
                return 0;
            }
            try {
                return Integer.valueOf(Integer.parseInt(strX));
            } catch (NumberFormatException unused) {
                return Integer.valueOf((int) new BigDecimal(strX).floatValue());
            }
        }
        if (iOrdinal == 6) {
            try {
                return Integer.valueOf(c3517a.K());
            } catch (NumberFormatException unused2) {
                return Integer.valueOf((int) c3517a.I());
            }
        }
        if (iOrdinal == 8) {
            c3517a.U();
            return null;
        }
        c3517a.g0();
        throw new IllegalArgumentException("The current parser is of type Integer, but the data is of type " + enumC3518bZ);
    }

    @Override // com.google.gson.H
    public void write(C3519c c3519c, Integer num) throws IOException {
        c3519c.P(num);
    }
}
