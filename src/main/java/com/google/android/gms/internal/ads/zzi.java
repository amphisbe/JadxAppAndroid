package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzi {
    private int zza;
    private int zzb;
    private int zzc;

    @Nullable
    private byte[] zzd;
    private int zze;
    private int zzf;

    public zzi() {
        this.zza = -1;
        this.zzb = -1;
        this.zzc = -1;
        this.zze = -1;
        this.zzf = -1;
    }

    public final zzi zza(int i7) {
        this.zzf = i7;
        return this;
    }

    public final zzi zzb(int i7) {
        this.zzb = i7;
        return this;
    }

    public final zzi zzc(int i7) {
        this.zza = i7;
        return this;
    }

    public final zzi zzd(int i7) {
        this.zzc = i7;
        return this;
    }

    public final zzi zze(@Nullable byte[] bArr) {
        this.zzd = bArr;
        return this;
    }

    public final zzi zzf(int i7) {
        this.zze = i7;
        return this;
    }

    public final zzk zzg() {
        return new zzk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
    }

    public /* synthetic */ zzi(zzk zzkVar, zzj zzjVar) {
        this.zza = zzkVar.zzb;
        this.zzb = zzkVar.zzc;
        this.zzc = zzkVar.zzd;
        this.zzd = zzkVar.zze;
        this.zze = zzkVar.zzf;
        this.zzf = zzkVar.zzg;
    }
}
