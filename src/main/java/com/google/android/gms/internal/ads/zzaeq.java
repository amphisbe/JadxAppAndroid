package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaeq {
    public static int zza(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    public static int zzb(ByteBuffer byteBuffer) {
        int i7;
        if ((byteBuffer.get(5) & 2) == 0) {
            i7 = 0;
        } else {
            byte b8 = byteBuffer.get(26);
            int i9 = 28;
            int i10 = 28;
            for (int i11 = 0; i11 < b8; i11++) {
                i10 += byteBuffer.get(i11 + 27);
            }
            byte b10 = byteBuffer.get(i10 + 26);
            for (int i12 = 0; i12 < b10; i12++) {
                i9 += byteBuffer.get(i10 + 27 + i12);
            }
            i7 = i10 + i9;
        }
        int i13 = byteBuffer.get(i7 + 26) + 27 + i7;
        return (int) ((zzg(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
    }

    public static int zzc(ByteBuffer byteBuffer) {
        return (int) ((zzg(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    public static long zzd(byte[] bArr) {
        return zzg(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    public static List zze(byte[] bArr) {
        long jZza = zza(bArr);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(zzi(zzh(jZza)));
        arrayList.add(zzi(zzh(3840L)));
        return arrayList;
    }

    public static boolean zzf(long j, long j9) {
        return j - j9 <= zzh(3840L) / 1000;
    }

    private static long zzg(byte b8, byte b10) {
        int i7;
        int i9 = b8 & 255;
        int i10 = b8 & 3;
        if (i10 != 0) {
            i7 = 2;
            if (i10 != 1 && i10 != 2) {
                i7 = b10 & 63;
            }
        } else {
            i7 = 1;
        }
        int i11 = i9 >> 3;
        int i12 = i11 & 3;
        return ((long) i7) * ((long) (i11 >= 16 ? 2500 << i12 : i11 >= 12 ? 10000 << (i11 & 1) : i12 == 3 ? 60000 : 10000 << i12));
    }

    private static long zzh(long j) {
        return (j * 1000000000) / 48000;
    }

    private static byte[] zzi(long j) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array();
    }
}
