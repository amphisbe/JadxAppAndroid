package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzahz {
    private final zzen zza = new zzen(8);
    private int zzb;

    private final long zzb(zzadw zzadwVar) throws IOException {
        int i7;
        zzen zzenVar = this.zza;
        zzadl zzadlVar = (zzadl) zzadwVar;
        int i9 = 0;
        zzadlVar.zzm(zzenVar.zzN(), 0, 1, false);
        int i10 = zzenVar.zzN()[0] & 255;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int i11 = 128;
        int i12 = 0;
        while (true) {
            i7 = i12 + 1;
            if ((i10 & i11) != 0) {
                break;
            }
            i11 >>= 1;
            i12 = i7;
        }
        int i13 = i10 & (~i11);
        zzadlVar.zzm(zzenVar.zzN(), 1, i12, false);
        while (i9 < i12) {
            i9++;
            i13 = (zzenVar.zzN()[i9] & 255) + (i13 << 8);
        }
        this.zzb += i7;
        return i13;
    }

    public final boolean zza(zzadw zzadwVar) throws IOException {
        long jZzd = zzadwVar.zzd();
        long j = 1024;
        if (jZzd != -1 && jZzd <= 1024) {
            j = jZzd;
        }
        zzen zzenVar = this.zza;
        zzadl zzadlVar = (zzadl) zzadwVar;
        zzadlVar.zzm(zzenVar.zzN(), 0, 4, false);
        this.zzb = 4;
        for (long jZzu = zzenVar.zzu(); jZzu != 440786851; jZzu = ((jZzu << 8) & (-256)) | ((long) (zzenVar.zzN()[0] & 255))) {
            int i7 = (int) j;
            int i9 = this.zzb + 1;
            this.zzb = i9;
            if (i9 == i7) {
                return false;
            }
            zzadlVar.zzm(zzenVar.zzN(), 0, 1, false);
        }
        long jZzb = zzb(zzadwVar);
        long j9 = this.zzb;
        if (jZzb != Long.MIN_VALUE) {
            long j10 = j9 + jZzb;
            if (jZzd == -1 || j10 < jZzd) {
                while (true) {
                    long j11 = this.zzb;
                    if (j11 < j10) {
                        if (zzb(zzadwVar) == Long.MIN_VALUE) {
                            return false;
                        }
                        long jZzb2 = zzb(zzadwVar);
                        if (jZzb2 < 0) {
                            return false;
                        }
                        if (jZzb2 != 0) {
                            int i10 = (int) jZzb2;
                            zzadlVar.zzl(i10, false);
                            this.zzb += i10;
                        }
                    } else if (j11 == j10) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
