package com.facebook.ads.redexgen.core;

import android.content.ContentResolver;
import android.database.Cursor;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1835Rt {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{61, 53, 56, 79, 64, 74, 92, 65, 71, 74, 71, 74, ByteCompanionObject.MAX_VALUE, 115, 114, 104, 121, 114, 104, 38, 51, 51, ByteCompanionObject.MAX_VALUE, 115, 113, 50, 122, 125, ByteCompanionObject.MAX_VALUE, 121, 126, 115, 115, 119, 50, 119, 125, 104, 125, 114, 125, 50, 108, 110, 115, 106, 117, 120, 121, 110, 50, 93, 104, 104, 110, 117, 126, 105, 104, 117, 115, 114, 85, 120, 76, 110, 115, 106, 117, 120, 121, 110, 18, 23, 19, 23, 10, 33, 10, 12, 31, 29, 21, 23, 16, 25};
    }

    public static C1834Rs A00(ContentResolver contentResolver) {
        String strA01 = A01(72, 14, 113);
        String strA012 = A01(3, 9, 33);
        String strA013 = A01(0, 3, 83);
        Cursor c5 = null;
        try {
            c5 = contentResolver.query(WQ.A00(A01(12, 60, 19)), new String[]{strA013, strA012, strA01}, null, null, null);
            if (c5 == null || !c5.moveToFirst()) {
                return new C1834Rs(null, null, false);
            }
            String string = c5.getString(c5.getColumnIndex(strA013));
            String attributionId = c5.getString(c5.getColumnIndex(strA012));
            C1834Rs c1834Rs = new C1834Rs(string, attributionId, Boolean.valueOf(c5.getString(c5.getColumnIndex(strA01))).booleanValue());
            if (c5 != null) {
                c5.close();
            }
            return c1834Rs;
        } finally {
            if (c5 != null) {
                c5.close();
            }
        }
    }
}
