package com.google.android.gms.internal.ads;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzfya {
    public static int zza(int i7) {
        return (i7 + 1) * (i7 < 32 ? 4 : 2);
    }

    public static int zzb(Object obj, Object obj2, int i7, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i9;
        int i10;
        int iZzb = zzfyi.zzb(obj);
        int i11 = iZzb & i7;
        int iZzc = zzc(obj3, i11);
        if (iZzc != 0) {
            int i12 = ~i7;
            int i13 = iZzb & i12;
            int i14 = -1;
            while (true) {
                i9 = iZzc - 1;
                int i15 = iArr[i9];
                i10 = i15 & i7;
                if ((i15 & i12) != i13 || !zzfvm.zza(obj, objArr[i9]) || (objArr2 != null && !zzfvm.zza(obj2, objArr2[i9]))) {
                    if (i10 == 0) {
                        break;
                    }
                    i14 = i9;
                    iZzc = i10;
                } else {
                    break;
                }
            }
            if (i14 == -1) {
                zze(obj3, i11, i10);
            } else {
                iArr[i14] = (iArr[i14] & i12) | (i10 & i7);
            }
            return i9;
        }
        return -1;
    }

    public static int zzc(Object obj, int i7) {
        return obj instanceof byte[] ? ((byte[]) obj)[i7] & 255 : obj instanceof short[] ? (char) ((short[]) obj)[i7] : ((int[]) obj)[i7];
    }

    public static Object zzd(int i7) {
        if (i7 < 2 || i7 > 1073741824 || Integer.highestOneBit(i7) != i7) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "must be power of 2 between 2^1 and 2^30: "));
        }
        return i7 <= 256 ? new byte[i7] : i7 <= 65536 ? new short[i7] : new int[i7];
    }

    public static void zze(Object obj, int i7, int i9) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i7] = (byte) i9;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i7] = (short) i9;
        } else {
            ((int[]) obj)[i7] = i9;
        }
    }
}
