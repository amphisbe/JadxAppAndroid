package com.hjq.gson.factory.data;

import com.google.gson.H;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class BooleanTypeAdapter extends H {

    /* JADX INFO: renamed from: com.hjq.gson.factory.data.BooleanTypeAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[EnumC3518b.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[7] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[5] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[6] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[8] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.google.gson.H
    public Boolean read(C3517a c3517a) throws IOException {
        EnumC3518b enumC3518bZ = c3517a.Z();
        int iOrdinal = enumC3518bZ.ordinal();
        if (iOrdinal == 5) {
            String strX = c3517a.X();
            if (String.valueOf(true).equalsIgnoreCase(strX)) {
                return Boolean.TRUE;
            }
            if (String.valueOf(false).equalsIgnoreCase(strX)) {
                return Boolean.FALSE;
            }
            throw new IllegalArgumentException(AbstractC4549a.g("Data parsing failed, unable to convert ", strX, " to boolean type"));
        }
        if (iOrdinal == 6) {
            return Boolean.valueOf(c3517a.K() != 0);
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(c3517a.G());
        }
        if (iOrdinal == 8) {
            c3517a.U();
            return null;
        }
        c3517a.g0();
        throw new IllegalArgumentException("The current parser is of type Boolean, but the data is of type " + enumC3518bZ);
    }

    @Override // com.google.gson.H
    public void write(C3519c c3519c, Boolean bool) throws IOException {
        c3519c.K(bool);
    }
}
