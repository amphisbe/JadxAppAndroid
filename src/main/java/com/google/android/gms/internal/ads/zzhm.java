package com.google.android.gms.internal.ads;

import com.ss.ttm.player.C;

/* JADX INFO: loaded from: classes2.dex */
public class zzhm {
    private int zza;

    public final void zza(int i7) {
        this.zza |= C.ENCODING_PCM_A_LAW;
    }

    public void zzb() {
        this.zza = 0;
    }

    public final void zzc(int i7) {
        this.zza = i7;
    }

    public final boolean zzd(int i7) {
        return (this.zza & i7) == i7;
    }

    public final boolean zze() {
        return zzd(C.ENCODING_PCM_MU_LAW);
    }

    public final boolean zzf() {
        return zzd(4);
    }

    public final boolean zzg() {
        return zzd(1);
    }

    public final boolean zzh() {
        return zzd(C.ENCODING_PCM_A_LAW);
    }

    public final boolean zzi() {
        return zzd(67108864);
    }
}
