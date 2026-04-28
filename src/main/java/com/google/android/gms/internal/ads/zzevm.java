package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevm implements zzeuc {
    private final zzbzs zza;
    private final ScheduledExecutorService zzb;
    private final zzgdy zzc;

    public zzevm(String str, zzbbf zzbbfVar, zzbzs zzbzsVar, ScheduledExecutorService scheduledExecutorService, zzgdy zzgdyVar) {
        this.zza = zzbzsVar;
        this.zzb = scheduledExecutorService;
        this.zzc = zzgdyVar;
    }

    public static /* synthetic */ zzevn zzc(zzevm zzevmVar, Exception exc) {
        zzevmVar.zza.zzw(exc, "AppSetIdInfoGmscoreSignal");
        return new zzevn(null, -1);
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 43;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdh)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdm)).booleanValue()) {
                j6.c cVarZza = zzfsj.zza(Tasks.forResult(null), null);
                zzgcu zzgcuVar = new zzgcu() { // from class: com.google.android.gms.internal.ads.zzevk
                    @Override // com.google.android.gms.internal.ads.zzgcu
                    public final j6.c zza(Object obj) {
                        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
                        return appSetIdInfo == null ? zzgdn.zzh(new zzevn(null, -1)) : zzgdn.zzh(new zzevn(appSetIdInfo.getId(), appSetIdInfo.getScope()));
                    }
                };
                zzgdy zzgdyVar = this.zzc;
                j6.c cVarZzn = zzgdn.zzn(cVarZza, zzgcuVar, zzgdyVar);
                if (((Boolean) zzber.zza.zze()).booleanValue()) {
                    cVarZzn = zzgdn.zzo(cVarZzn, ((Long) zzber.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
                }
                return zzgdn.zze(cVarZzn, Exception.class, new zzfve() { // from class: com.google.android.gms.internal.ads.zzevl
                    @Override // com.google.android.gms.internal.ads.zzfve
                    public final Object apply(Object obj) {
                        return zzevm.zzc(this.zza, (Exception) obj);
                    }
                }, zzgdyVar);
            }
        }
        return zzgdn.zzh(new zzevn(null, -1));
    }
}
