package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzm {
    private int zza;
    private int zzb;
    private int zzc = 0;
    private zzzf[] zzd = new zzzf[100];

    public zzzm(boolean z3, int i7) {
    }

    public final synchronized int zza() {
        return this.zzb * 65536;
    }

    public final synchronized zzzf zzb() {
        zzzf zzzfVar;
        try {
            this.zzb++;
            int i7 = this.zzc;
            if (i7 > 0) {
                zzzf[] zzzfVarArr = this.zzd;
                int i9 = i7 - 1;
                this.zzc = i9;
                zzzfVar = zzzfVarArr[i9];
                if (zzzfVar == null) {
                    throw null;
                }
                zzzfVarArr[i9] = null;
            } else {
                zzzfVar = new zzzf(new byte[65536], 0);
                int i10 = this.zzb;
                zzzf[] zzzfVarArr2 = this.zzd;
                int length = zzzfVarArr2.length;
                if (i10 > length) {
                    this.zzd = (zzzf[]) Arrays.copyOf(zzzfVarArr2, length + length);
                    return zzzfVar;
                }
            }
            return zzzfVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzc(zzzf zzzfVar) {
        zzzf[] zzzfVarArr = this.zzd;
        int i7 = this.zzc;
        this.zzc = i7 + 1;
        zzzfVarArr[i7] = zzzfVar;
        this.zzb--;
        notifyAll();
    }

    public final synchronized void zzd(@Nullable zzzg zzzgVar) {
        while (zzzgVar != null) {
            try {
                zzzf[] zzzfVarArr = this.zzd;
                int i7 = this.zzc;
                this.zzc = i7 + 1;
                zzzfVarArr[i7] = zzzgVar.zzc();
                this.zzb--;
                zzzgVar = zzzgVar.zzd();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    public final synchronized void zze() {
        zzf(0);
    }

    public final synchronized void zzf(int i7) {
        int i9 = this.zza;
        this.zza = i7;
        if (i7 < i9) {
            zzg();
        }
    }

    public final synchronized void zzg() {
        int i7 = this.zza;
        String str = zzex.zza;
        int iMax = Math.max(0, ((i7 + ExifInterface.COLOR_SPACE_UNCALIBRATED) / 65536) - this.zzb);
        int i9 = this.zzc;
        if (iMax >= i9) {
            return;
        }
        Arrays.fill(this.zzd, iMax, i9, (Object) null);
        this.zzc = iMax;
    }
}
