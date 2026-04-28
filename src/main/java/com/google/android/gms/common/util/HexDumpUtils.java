package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class HexDumpUtils {
    @Nullable
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static String dump(@NonNull byte[] bArr, int i7, int i9, boolean z3) {
        int length;
        if (bArr == null || (length = bArr.length) == 0 || i7 < 0 || i9 <= 0 || i7 + i9 > length) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(((i9 + 15) / 16) * (z3 ? 75 : 57));
        int i10 = i9;
        int i11 = 0;
        int i12 = 0;
        while (i10 > 0) {
            if (i11 == 0) {
                if (i9 < 65536) {
                    sb2.append(String.format("%04X:", Integer.valueOf(i7)));
                } else {
                    sb2.append(String.format("%08X:", Integer.valueOf(i7)));
                }
                i12 = i7;
            } else if (i11 == 8) {
                sb2.append(" -");
            }
            sb2.append(String.format(" %02X", Integer.valueOf(bArr[i7] & 255)));
            i10--;
            i11++;
            if (z3 && (i11 == 16 || i10 == 0)) {
                int i13 = 16 - i11;
                if (i13 > 0) {
                    for (int i14 = 0; i14 < i13; i14++) {
                        sb2.append("   ");
                    }
                }
                if (i13 >= 8) {
                    sb2.append("  ");
                }
                sb2.append("  ");
                for (int i15 = 0; i15 < i11; i15++) {
                    char c5 = (char) bArr[i12 + i15];
                    if (c5 < ' ' || c5 > '~') {
                        c5 = '.';
                    }
                    sb2.append(c5);
                }
            }
            if (i11 == 16 || i10 == 0) {
                sb2.append('\n');
                i11 = 0;
            }
            i7++;
        }
        return sb2.toString();
    }
}
