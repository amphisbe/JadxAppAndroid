package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzaia {
    private static final long[] zza = {128, 64, 32, 16, 8, 4, 2, 1};
    private final byte[] zzb = new byte[8];
    private int zzc;
    private int zzd;

    public static int zzb(int i7) {
        int i9 = 0;
        while (i9 < 8) {
            int i10 = i9 + 1;
            if ((zza[i9] & ((long) i7)) != 0) {
                return i10;
            }
            i9 = i10;
        }
        return -1;
    }

    public static long zzc(byte[] bArr, int i7, boolean z3) {
        long j = ((long) bArr[0]) & 255;
        if (z3) {
            j &= ~zza[i7 - 1];
        }
        for (int i9 = 1; i9 < i7; i9++) {
            j = (j << 8) | (((long) bArr[i9]) & 255);
        }
        return j;
    }

    public final int zza() {
        return this.zzd;
    }

    public final long zzd(zzadw zzadwVar, boolean z3, boolean z7, int i7) throws IOException {
        if (this.zzc == 0) {
            byte[] bArr = this.zzb;
            if (!zzadwVar.zzn(bArr, 0, 1, z3)) {
                return -1L;
            }
            int iZzb = zzb(bArr[0] & 255);
            this.zzd = iZzb;
            if (iZzb == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.zzc = 1;
        }
        int i9 = this.zzd;
        if (i9 > i7) {
            this.zzc = 0;
            return -2L;
        }
        if (i9 != 1) {
            zzadwVar.zzi(this.zzb, 1, i9 - 1);
        }
        this.zzc = 0;
        return zzc(this.zzb, this.zzd, z7);
    }

    public final void zze() {
        this.zzc = 0;
        this.zzd = 0;
    }
}
