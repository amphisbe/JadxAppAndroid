package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbcj;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeyx implements zzezr {
    private final zzezr zza;
    private final zzezr zzb;
    private final zzfff zzc;
    private final String zzd;
    private zzcve zze;
    private final Executor zzf;

    public zzeyx(zzezr zzezrVar, zzezr zzezrVar2, zzfff zzfffVar, String str, Executor executor) {
        this.zza = zzezrVar;
        this.zzb = zzezrVar2;
        this.zzc = zzfffVar;
        this.zzd = str;
        this.zzf = executor;
    }

    public static /* synthetic */ j6.c zzb(final zzeyx zzeyxVar, zzezs zzezsVar, zzeyw zzeywVar, zzezq zzezqVar, zzcve zzcveVar, zzezc zzezcVar) {
        if (zzezcVar != null) {
            zzeyw zzeywVar2 = new zzeyw(zzeywVar.zza, zzeywVar.zzb, zzeywVar.zzc, zzeywVar.zzd, zzeywVar.zze, zzeywVar.zzf, zzezcVar.zza);
            zzfes zzfesVar = zzezcVar.zzc;
            if (zzfesVar != null) {
                zzeyxVar.zze = null;
                zzeyxVar.zzc.zzf(zzeywVar2);
                return zzeyxVar.zzg(zzfesVar, zzezsVar);
            }
            zzfff zzfffVar = zzeyxVar.zzc;
            j6.c cVarZza = zzfffVar.zza(zzeywVar2);
            if (cVarZza != null) {
                zzeyxVar.zze = null;
                return zzgdn.zzn(cVarZza, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzeyt
                    @Override // com.google.android.gms.internal.ads.zzgcu
                    public final j6.c zza(Object obj) {
                        return zzeyx.zze(this.zza, (zzffc) obj);
                    }
                }, zzeyxVar.zzf);
            }
            zzfffVar.zzf(zzeywVar2);
            zzezsVar = new zzezs(zzezsVar.zzb, zzezcVar.zzb);
        }
        j6.c cVarZzb = ((zzezh) zzeyxVar.zza).zzb(zzezsVar, zzezqVar, zzcveVar);
        zzeyxVar.zze = zzcveVar;
        return cVarZzb;
    }

    public static /* synthetic */ j6.c zze(zzeyx zzeyxVar, zzffc zzffcVar) throws zzdwm {
        zzfes zzfesVar;
        zzffe zzffeVar;
        if (zzffcVar == null || (zzfesVar = zzffcVar.zza) == null || (zzffeVar = zzffcVar.zzb) == null) {
            throw new zzdwm(1, "Empty prefetch");
        }
        zzbcj.zzb.zzc zzcVarZzd = zzbcj.zzb.zzd();
        zzbcj.zzb.zza.C0173zza c0173zzaZza = zzbcj.zzb.zza.zza();
        c0173zzaZza.zzf(zzbcj.zzb.zzd.IN_MEMORY);
        c0173zzaZza.zzh(zzbcj.zzb.zze.zzi());
        zzcVarZzd.zzd(c0173zzaZza);
        zzfesVar.zza.zzb().zzc().zzm(zzcVarZzd.zzbr());
        return zzeyxVar.zzg(zzfesVar, ((zzeyw) zzffeVar).zzb);
    }

    private final j6.c zzg(zzfes zzfesVar, zzezs zzezsVar) {
        zzcve zzcveVar = zzfesVar.zza;
        this.zze = zzcveVar;
        if (zzfesVar.zzc != null) {
            if (zzcveVar.zze() != null) {
                zzfesVar.zzc.zzp().zzl(zzfesVar.zza.zze());
            }
            return zzgdn.zzh(zzfesVar.zzc);
        }
        zzcveVar.zzb().zzk(zzfesVar.zzb);
        return ((zzezh) this.zza).zzb(zzezsVar, null, zzfesVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzezr
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzcve zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzezr
    public final /* bridge */ /* synthetic */ j6.c zzc(zzezs zzezsVar, zzezq zzezqVar, Object obj) {
        return zzf(zzezsVar, zzezqVar, null);
    }

    public final synchronized j6.c zzf(final zzezs zzezsVar, final zzezq zzezqVar, zzcve zzcveVar) {
        zzcvd zzcvdVarZza = zzezqVar.zza(zzezsVar.zzb);
        zzcvdVarZza.zza(new zzeyy(this.zzd));
        final zzcve zzcveVar2 = (zzcve) zzcvdVarZza.zzh();
        zzcveVar2.zzf();
        zzcveVar2.zzf();
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzcveVar2.zzf().zzd;
        if (zzmVar.zzs == null && zzmVar.zzx == null) {
            zzfcw zzfcwVarZzf = zzcveVar2.zzf();
            com.google.android.gms.ads.internal.client.zzm zzmVar2 = zzfcwVarZzf.zzd;
            String str = zzfcwVarZzf.zzf;
            com.google.android.gms.ads.internal.client.zzx zzxVar = zzfcwVarZzf.zzj;
            Executor executor = this.zzf;
            final zzeyw zzeywVar = new zzeyw(zzezqVar, zzezsVar, zzmVar2, str, executor, zzxVar, null);
            return (zzgde) zzgdn.zzn(zzgde.zzw(((zzezd) this.zzb).zzb(zzezsVar, zzezqVar, zzcveVar2)), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzeyu
                @Override // com.google.android.gms.internal.ads.zzgcu
                public final j6.c zza(Object obj) {
                    return zzeyx.zzb(this.zza, zzezsVar, zzeywVar, zzezqVar, zzcveVar2, (zzezc) obj);
                }
            }, executor);
        }
        this.zze = zzcveVar2;
        return ((zzezh) this.zza).zzb(zzezsVar, zzezqVar, zzcveVar2);
    }
}
