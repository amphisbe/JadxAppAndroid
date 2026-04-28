package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzet {
    private long[] zza;
    private Object[] zzb;
    private int zzc;
    private int zzd;

    public zzet() {
        throw null;
    }

    @Nullable
    private final Object zzf() {
        zzdd.zzf(this.zzd > 0);
        Object[] objArr = this.zzb;
        int i7 = this.zzc;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.zzc = (i7 + 1) % objArr.length;
        this.zzd--;
        return obj;
    }

    public final synchronized int zza() {
        return this.zzd;
    }

    @Nullable
    public final synchronized Object zzb() {
        if (this.zzd == 0) {
            return null;
        }
        return zzf();
    }

    @Nullable
    public final synchronized Object zzc(long j) {
        Object objZzf;
        objZzf = null;
        while (this.zzd > 0 && j - this.zza[this.zzc] >= 0) {
            objZzf = zzf();
        }
        return objZzf;
    }

    public final synchronized void zzd(long j, Object obj) {
        try {
            if (this.zzd > 0) {
                if (j <= this.zza[((this.zzc + r0) - 1) % this.zzb.length]) {
                    zze();
                }
            }
            int length = this.zzb.length;
            if (this.zzd >= length) {
                int i7 = length + length;
                long[] jArr = new long[i7];
                Object[] objArr = new Object[i7];
                int i9 = this.zzc;
                int i10 = length - i9;
                System.arraycopy(this.zza, i9, jArr, 0, i10);
                System.arraycopy(this.zzb, this.zzc, objArr, 0, i10);
                int i11 = this.zzc;
                if (i11 > 0) {
                    System.arraycopy(this.zza, 0, jArr, i10, i11);
                    System.arraycopy(this.zzb, 0, objArr, i10, this.zzc);
                }
                this.zza = jArr;
                this.zzb = objArr;
                this.zzc = 0;
            }
            int i12 = this.zzc;
            int i13 = this.zzd;
            Object[] objArr2 = this.zzb;
            int length2 = (i12 + i13) % objArr2.length;
            this.zza[length2] = j;
            objArr2[length2] = obj;
            this.zzd = i13 + 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zze() {
        this.zzc = 0;
        this.zzd = 0;
        Arrays.fill(this.zzb, (Object) null);
    }

    public zzet(int i7) {
        this.zza = new long[10];
        this.zzb = new Object[10];
    }
}
