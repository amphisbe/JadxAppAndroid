package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhcg {
    public static final String zzc(ByteBuffer byteBuffer, int i7, int i9) throws zzgzw {
        int i10;
        if ((((byteBuffer.limit() - i7) - i9) | i7 | i9) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i9)));
        }
        int i11 = i7 + i9;
        char[] cArr = new char[i9];
        int i12 = 0;
        while (i7 < i11) {
            byte b8 = byteBuffer.get(i7);
            if (!zzhcf.zzd(b8)) {
                break;
            }
            i7++;
            cArr[i12] = (char) b8;
            i12++;
        }
        int i13 = i12;
        while (i7 < i11) {
            int i14 = i7 + 1;
            byte b10 = byteBuffer.get(i7);
            if (zzhcf.zzd(b10)) {
                cArr[i13] = (char) b10;
                i13++;
                i7 = i14;
                while (i7 < i11) {
                    byte b11 = byteBuffer.get(i7);
                    if (zzhcf.zzd(b11)) {
                        i7++;
                        cArr[i13] = (char) b11;
                        i13++;
                    }
                }
            } else {
                if (zzhcf.zzf(b10)) {
                    if (i14 >= i11) {
                        throw new zzgzw("Protocol message had invalid UTF-8.");
                    }
                    i10 = i13 + 1;
                    i7 += 2;
                    zzhcf.zzc(b10, byteBuffer.get(i14), cArr, i13);
                } else if (zzhcf.zze(b10)) {
                    if (i14 >= i11 - 1) {
                        throw new zzgzw("Protocol message had invalid UTF-8.");
                    }
                    i10 = i13 + 1;
                    int i15 = i7 + 2;
                    i7 += 3;
                    zzhcf.zzb(b10, byteBuffer.get(i14), byteBuffer.get(i15), cArr, i13);
                } else {
                    if (i14 >= i11 - 2) {
                        throw new zzgzw("Protocol message had invalid UTF-8.");
                    }
                    byte b12 = byteBuffer.get(i14);
                    int i16 = i7 + 3;
                    byte b13 = byteBuffer.get(i7 + 2);
                    i7 += 4;
                    zzhcf.zza(b10, b12, b13, byteBuffer.get(i16), cArr, i13);
                    i13 += 2;
                }
                i13 = i10;
            }
        }
        return new String(cArr, 0, i13);
    }

    public abstract int zza(int i7, byte[] bArr, int i9, int i10);

    public abstract String zzb(byte[] bArr, int i7, int i9) throws zzgzw;
}
