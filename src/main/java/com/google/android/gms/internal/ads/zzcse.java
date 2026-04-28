package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcse {
    private final zzdyb zza;
    private final zzfcw zzb;
    private final zzfha zzc;
    private final zzcle zzd;
    private final zzehi zze;
    private final zzdbk zzf;

    @Nullable
    private zzfcn zzg;
    private final zzdzj zzh;
    private final zzcvb zzi;
    private final Executor zzj;
    private final zzdyu zzk;
    private final zzedr zzl;

    public zzcse(zzdyb zzdybVar, zzfcw zzfcwVar, zzfha zzfhaVar, zzcle zzcleVar, zzehi zzehiVar, zzdbk zzdbkVar, @Nullable zzfcn zzfcnVar, zzdzj zzdzjVar, zzcvb zzcvbVar, Executor executor, zzdyu zzdyuVar, zzedr zzedrVar) {
        this.zza = zzdybVar;
        this.zzb = zzfcwVar;
        this.zzc = zzfhaVar;
        this.zzd = zzcleVar;
        this.zze = zzehiVar;
        this.zzf = zzdbkVar;
        this.zzg = zzfcnVar;
        this.zzh = zzdzjVar;
        this.zzi = zzcvbVar;
        this.zzj = executor;
        this.zzk = zzdyuVar;
        this.zzl = zzedrVar;
    }

    public static /* synthetic */ zzfcn zzd(zzcse zzcseVar, zzfcn zzfcnVar) throws Exception {
        zzcseVar.zzd.zza(zzfcnVar);
        return zzfcnVar;
    }

    public static /* synthetic */ j6.c zze(zzcse zzcseVar, zzfeq zzfeqVar, zzbvq zzbvqVar) {
        zzbvqVar.zzi = zzfeqVar;
        return zzcseVar.zzh.zze(zzbvqVar);
    }

    public final com.google.android.gms.ads.internal.client.zze zza(Throwable th) {
        return zzfdx.zzb(th, this.zzl);
    }

    public final zzdbk zzc() {
        return this.zzf;
    }

    public final j6.c zzf(final zzfeq zzfeqVar) {
        zzfgg zzfggVarZza = this.zzc.zzb(zzfgu.GET_CACHE_KEY, this.zzi.zzc()).zzf(new zzgcu() { // from class: com.google.android.gms.internal.ads.zzcsa
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzcse.zze(this.zza, zzfeqVar, (zzbvq) obj);
            }
        }).zza();
        zzgdn.zzr(zzfggVarZza, new zzcsc(this), this.zzj);
        return zzfggVarZza;
    }

    public final j6.c zzg(zzbvq zzbvqVar) {
        zzfgg zzfggVarZza = this.zzc.zzb(zzfgu.NOTIFY_CACHE_HIT, this.zzh.zzf(zzbvqVar)).zza();
        zzgdn.zzr(zzfggVarZza, new zzcsd(this), this.zzj);
        return zzfggVarZza;
    }

    public final j6.c zzh(j6.c cVar) {
        zzfgq zzfgqVarZzf = this.zzc.zzb(zzfgu.RENDERER, cVar).zze(new zzfge() { // from class: com.google.android.gms.internal.ads.zzcrz
            @Override // com.google.android.gms.internal.ads.zzfge
            public final Object zza(Object obj) throws Exception {
                zzfcn zzfcnVar = (zzfcn) obj;
                zzcse.zzd(this.zza, zzfcnVar);
                return zzfcnVar;
            }
        }).zzf(this.zze);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfR)).booleanValue()) {
            zzfgqVarZzf = zzfgqVarZzf.zzi(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfS)).intValue(), TimeUnit.SECONDS);
        }
        return zzfgqVarZzf.zza();
    }

    public final j6.c zzi() {
        com.google.android.gms.ads.internal.client.zzm zzmVar = this.zzb.zzd;
        if (zzmVar.zzx == null && zzmVar.zzs == null) {
            return zzj(this.zzi.zzc());
        }
        zzfha zzfhaVar = this.zzc;
        zzfgu zzfguVar = zzfgu.PRELOADED_LOADER;
        Objects.requireNonNull(zzfhaVar);
        return zzfgk.zzc(this.zza.zze(), zzfguVar, zzfhaVar).zza();
    }

    public final j6.c zzj(j6.c cVar) {
        if (this.zzg != null) {
            zzfha zzfhaVar = this.zzc;
            zzfgu zzfguVar = zzfgu.SERVER_TRANSACTION;
            Objects.requireNonNull(zzfhaVar);
            return zzfgk.zzc(zzgdn.zzh(this.zzg), zzfguVar, zzfhaVar).zza();
        }
        com.google.android.gms.ads.internal.zzv.zzc().zzj();
        zzfgq zzfgqVarZzb = this.zzc.zzb(zzfgu.SERVER_TRANSACTION, cVar);
        final zzdyu zzdyuVar = this.zzk;
        Objects.requireNonNull(zzdyuVar);
        return zzfgqVarZzb.zzf(new zzgcu() { // from class: com.google.android.gms.internal.ads.zzcsb
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzdyuVar.zzc((zzbvq) obj);
            }
        }).zza();
    }

    public final void zzk(zzfcn zzfcnVar) {
        this.zzg = zzfcnVar;
    }
}
