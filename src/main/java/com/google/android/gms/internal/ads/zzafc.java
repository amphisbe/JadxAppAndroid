package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafc {
    private final byte[] zza = new byte[10];
    private boolean zzb;
    private int zzc;
    private long zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public final void zza(zzafb zzafbVar, @Nullable zzafa zzafaVar) {
        if (this.zzc > 0) {
            zzafbVar.zzt(this.zzd, this.zze, this.zzf, this.zzg, zzafaVar);
            this.zzc = 0;
        }
    }

    public final void zzb() {
        this.zzb = false;
        this.zzc = 0;
    }

    public final void zzc(zzafb zzafbVar, long j, int i7, int i9, int i10, @Nullable zzafa zzafaVar) {
        zzdd.zzg(this.zzg <= i9 + i10, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.zzb) {
            int i11 = this.zzc;
            int i12 = i11 + 1;
            this.zzc = i12;
            if (i11 == 0) {
                this.zzd = j;
                this.zze = i7;
                this.zzf = 0;
            }
            this.zzf += i9;
            this.zzg = i10;
            if (i12 >= 16) {
                zza(zzafbVar, zzafaVar);
            }
        }
    }

    public final void zzd(zzadw zzadwVar) throws IOException {
        if (this.zzb) {
            return;
        }
        byte[] bArr = this.zza;
        zzadwVar.zzh(bArr, 0, 10);
        zzadwVar.zzj();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.zzb = true;
        }
    }
}
