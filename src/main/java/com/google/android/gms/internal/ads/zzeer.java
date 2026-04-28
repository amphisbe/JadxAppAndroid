package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeer implements zzeds {
    private final Context zza;
    private final zzcpx zzb;
    private final Executor zzc;

    public zzeer(Context context, zzcpx zzcpxVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcpxVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzeds
    public final /* bridge */ /* synthetic */ Object zza(zzfcn zzfcnVar, final zzfca zzfcaVar, zzedp zzedpVar) throws zzfdd, zzehf {
        final View viewZza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzij)).booleanValue() && zzfcaVar.zzag) {
            zzbpz zzbpzVarZzc = ((zzfdu) zzedpVar.zzb).zzc();
            if (zzbpzVarZzc == null) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                throw new zzfdd(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
            }
            try {
                viewZza = (View) ObjectWrapper.unwrap(zzbpzVarZzc.zze());
                boolean zZzf = zzbpzVarZzc.zzf();
                if (viewZza == null) {
                    throw new zzfdd(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        viewZza = (View) zzgdn.zzn(zzgdn.zzh(null), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzeep
                            @Override // com.google.android.gms.internal.ads.zzgcu
                            public final j6.c zza(Object obj) {
                                return zzgdn.zzh(zzcqm.zza(this.zza.zza, viewZza, zzfcaVar));
                            }
                        }, zzcaf.zzf).get();
                    } catch (InterruptedException | ExecutionException e2) {
                        throw new zzfdd(e2);
                    }
                }
            } catch (RemoteException e10) {
                throw new zzfdd(e10);
            }
        } else {
            viewZza = ((zzfdu) zzedpVar.zzb).zza();
        }
        zzcpx zzcpxVar = this.zzb;
        zzcrq zzcrqVar = new zzcrq(zzfcnVar, zzfcaVar, zzedpVar.zza);
        final zzfdu zzfduVar = (zzfdu) zzedpVar.zzb;
        Objects.requireNonNull(zzfduVar);
        zzcot zzcotVarZza = zzcpxVar.zza(zzcrqVar, new zzcoz(viewZza, null, new zzcqy() { // from class: com.google.android.gms.internal.ads.zzeeq
            @Override // com.google.android.gms.internal.ads.zzcqy
            public final com.google.android.gms.ads.internal.client.zzed zza() {
                return zzfduVar.zzb();
            }
        }, (zzfcb) zzfcaVar.zzu.get(0)));
        zzcotVarZza.zzh().zza(viewZza);
        zzcotVarZza.zzd().zzo(new zzcmg(zzfduVar), this.zzc);
        ((zzefd) zzedpVar.zzc).zzc(zzcotVarZza.zzk());
        return zzcotVarZza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzeds
    public final void zzb(zzfcn zzfcnVar, zzfca zzfcaVar, zzedp zzedpVar) throws zzfdd {
        com.google.android.gms.ads.internal.client.zzr zzrVar;
        zzfcw zzfcwVar = zzfcnVar.zza.zza;
        com.google.android.gms.ads.internal.client.zzr zzrVar2 = zzfcwVar.zze;
        if (zzrVar2.zzn) {
            zzrVar = new com.google.android.gms.ads.internal.client.zzr(this.zza, com.google.android.gms.ads.zzc.zzd(zzrVar2.zze, zzrVar2.zzb));
        } else {
            zzrVar = (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzij)).booleanValue() && zzfcaVar.zzag) ? new com.google.android.gms.ads.internal.client.zzr(this.zza, com.google.android.gms.ads.zzc.zze(zzrVar2.zze, zzrVar2.zzb)) : zzfdc.zza(this.zza, zzfcaVar.zzu);
        }
        com.google.android.gms.ads.internal.client.zzr zzrVar3 = zzrVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzij)).booleanValue() && zzfcaVar.zzag) {
            ((zzfdu) zzedpVar.zzb).zzn(this.zza, zzrVar3, zzfcwVar.zzd, zzfcaVar.zzv.toString(), com.google.android.gms.ads.internal.util.zzbs.zzm(zzfcaVar.zzs), (zzbpw) zzedpVar.zzc);
        } else {
            ((zzfdu) zzedpVar.zzb).zzm(this.zza, zzrVar3, zzfcwVar.zzd, zzfcaVar.zzv.toString(), com.google.android.gms.ads.internal.util.zzbs.zzm(zzfcaVar.zzs), (zzbpw) zzedpVar.zzc);
        }
    }
}
