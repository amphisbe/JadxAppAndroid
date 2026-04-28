package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeb {
    private int zza;
    private long[] zzb;

    public zzeb() {
        throw null;
    }

    public final int zza() {
        return this.zza;
    }

    public final long zzb(int i7) {
        if (i7 < 0 || i7 >= this.zza) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, this.zza, "Invalid index ", ", size is "));
        }
        return this.zzb[i7];
    }

    public final void zzc(long j) {
        int i7 = this.zza;
        long[] jArr = this.zzb;
        if (i7 == jArr.length) {
            this.zzb = Arrays.copyOf(jArr, i7 + i7);
        }
        long[] jArr2 = this.zzb;
        int i9 = this.zza;
        this.zza = i9 + 1;
        jArr2[i9] = j;
    }

    public final void zzd(long[] jArr) {
        int i7 = this.zza;
        int length = jArr.length;
        int i9 = i7 + length;
        long[] jArr2 = this.zzb;
        int length2 = jArr2.length;
        if (i9 > length2) {
            this.zzb = Arrays.copyOf(jArr2, Math.max(length2 + length2, i9));
        }
        System.arraycopy(jArr, 0, this.zzb, this.zza, length);
        this.zza = i9;
    }

    public zzeb(int i7) {
        this.zzb = new long[i7];
    }
}
