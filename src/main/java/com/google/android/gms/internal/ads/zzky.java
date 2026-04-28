package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzky {
    private long zza;
    private float zzb;
    private long zzc;

    public zzky() {
        this.zza = -9223372036854775807L;
        this.zzb = -3.4028235E38f;
        this.zzc = -9223372036854775807L;
    }

    public final zzky zzd(long j) {
        boolean z3 = true;
        if (j < 0) {
            if (j == -9223372036854775807L) {
                j = -9223372036854775807L;
            } else {
                z3 = false;
            }
        }
        zzdd.zzd(z3);
        this.zzc = j;
        return this;
    }

    public final zzky zze(long j) {
        this.zza = j;
        return this;
    }

    public final zzky zzf(float f5) {
        boolean z3 = true;
        if (f5 <= 0.0f && f5 != -3.4028235E38f) {
            z3 = false;
        }
        zzdd.zzd(z3);
        this.zzb = f5;
        return this;
    }

    public final zzla zzg() {
        return new zzla(this, null);
    }

    public /* synthetic */ zzky(zzla zzlaVar, zzkz zzkzVar) {
        this.zza = zzlaVar.zza;
        this.zzb = zzlaVar.zzb;
        this.zzc = zzlaVar.zzc;
    }
}
