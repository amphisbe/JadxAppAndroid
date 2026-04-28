package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaop {
    public static int zza(byte[] bArr, int i7, int i9) {
        while (i7 < i9 && bArr[i7] != 71) {
            i7++;
        }
        return i7;
    }

    public static long zzb(zzen zzenVar, int i7, int i9) {
        zzenVar.zzL(i7);
        if (zzenVar.zza() < 5) {
            return -9223372036854775807L;
        }
        int iZzg = zzenVar.zzg();
        if ((8388608 & iZzg) != 0 || ((iZzg >> 8) & 8191) != i9 || (iZzg & 32) == 0 || zzenVar.zzm() < 7 || zzenVar.zza() < 7 || (zzenVar.zzm() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        zzenVar.zzH(bArr, 0, 6);
        long j = bArr[0];
        long j9 = bArr[1];
        long j10 = bArr[2];
        long j11 = bArr[3] & 255;
        return ((j & 255) << 25) | ((j9 & 255) << 17) | ((j10 & 255) << 9) | (j11 + j11) | ((((long) bArr[4]) & 255) >> 7);
    }
}
