package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzec {
    private int zza;
    private int zzb;
    private int zzc;
    private long[] zzd;
    private int zze;

    public zzec() {
        throw null;
    }

    public final long zza() {
        if (this.zzc != 0) {
            return this.zzd[this.zza];
        }
        throw new NoSuchElementException();
    }

    public final long zzb() {
        int i7 = this.zzc;
        if (i7 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.zzd;
        int i9 = this.zza;
        long j = jArr[i9];
        this.zza = this.zze & (i9 + 1);
        this.zzc = i7 - 1;
        return j;
    }

    public final void zzc(long j) {
        int i7 = this.zzc;
        long[] jArr = this.zzd;
        int length = jArr.length;
        if (i7 == length) {
            int i9 = length + length;
            if (i9 < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[i9];
            int i10 = this.zza;
            int i11 = length - i10;
            System.arraycopy(jArr, i10, jArr2, 0, i11);
            System.arraycopy(this.zzd, 0, jArr2, i11, i10);
            this.zza = 0;
            this.zzb = this.zzc - 1;
            this.zzd = jArr2;
            this.zze = jArr2.length - 1;
            jArr = jArr2;
        }
        int i12 = (this.zzb + 1) & this.zze;
        this.zzb = i12;
        jArr[i12] = j;
        this.zzc++;
    }

    public final void zzd() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = 0;
    }

    public final boolean zze() {
        return this.zzc == 0;
    }

    public zzec(int i7) {
        int i9 = 16;
        if (Integer.bitCount(16) != 1) {
            int iHighestOneBit = Integer.highestOneBit(15);
            i9 = iHighestOneBit + iHighestOneBit;
        }
        this.zza = 0;
        this.zzb = -1;
        this.zzc = 0;
        this.zzd = new long[i9];
        this.zze = r3.length - 1;
    }
}
