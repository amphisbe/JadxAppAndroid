package com.facebook.ads.redexgen.core;

import android.database.sqlite.SQLiteDatabase;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1844Sd {
    public static byte[] A01;
    public final SZ A00;

    static {
        A04();
    }

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{85, 93, 87, 74, 87, 72, 54, 80, 68, 89, 91, 54, 84, 35, 60, 49, 38, 49, 84, 95, 4, 8, 79, 94, 73, 77, 88, 73, 44, 88, 77, 78, 64, 73, 44, 6, 16, 13, 18, 98, 22, 3, 0, 14, 7, 98, 11, 4, 98, 7, 26, 11, 17, 22, 17, 98, 34, 52, 61, 52, 50, 37, 81};
    }

    public abstract String A06();

    public abstract SX[] A0A();

    public AbstractC1844Sd(SZ sz) {
        this.A00 = sz;
    }

    private String A00() {
        SX[] sxArrA0A = A0A();
        if (sxArrA0A.length < 1) {
            return null;
        }
        String result = A01(0, 0, 12);
        for (int i7 = 0; i7 < sxArrA0A.length - 1; i7++) {
            result = result + sxArrA0A[i7].A02() + A01(20, 2, 43);
        }
        return result + sxArrA0A[sxArrA0A.length - 1].A02();
    }

    public static String A02(String str, SX[] sxArr) {
        StringBuilder sb2 = new StringBuilder(A01(56, 7, 114));
        for (int i7 = 0; i7 < sxArr.length - 1; i7++) {
            sb2.append(sxArr[i7].A01);
            sb2.append(A01(20, 2, 43));
        }
        sb2.append(sxArr[sxArr.length - 1].A01);
        sb2.append(A01(6, 6, 21));
        sb2.append(str);
        return sb2.toString();
    }

    public static String A03(String str, SX[] sxArr, SX sx) {
        return A02(str, sxArr) + A01(12, 7, 119) + sx.A01 + A01(2, 4, 116);
    }

    public final SQLiteDatabase A05() {
        return this.A00.A0E();
    }

    public final void A07(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(A01(22, 13, 15) + A06() + A01(0, 2, 118) + A00() + A01(19, 1, 117));
    }

    public final void A08(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(A01(35, 21, 65) + A06());
    }

    public final boolean A09() {
        return A05().delete(A06(), null, null) > 0;
    }
}
