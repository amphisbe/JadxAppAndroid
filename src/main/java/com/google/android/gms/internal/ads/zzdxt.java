package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdxt implements zzdyw {
    private static final Pattern zza = Pattern.compile("Received error HTTP response code: (.*)");
    private final zzdwu zzb;
    private final zzgdy zzc;
    private final zzfcw zzd;
    private final ScheduledExecutorService zze;
    private final zzeaw zzf;
    private final zzfhu zzg;
    private final Context zzh;

    public zzdxt(Context context, zzfcw zzfcwVar, zzdwu zzdwuVar, zzgdy zzgdyVar, ScheduledExecutorService scheduledExecutorService, zzeaw zzeawVar, zzfhu zzfhuVar) {
        this.zzh = context;
        this.zzd = zzfcwVar;
        this.zzb = zzdwuVar;
        this.zzc = zzgdyVar;
        this.zze = scheduledExecutorService;
        this.zzf = zzeawVar;
        this.zzg = zzfhuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdyw
    public final j6.c zzc(zzbvq zzbvqVar) {
        Context context = this.zzh;
        j6.c cVarZzc = this.zzb.zzc(zzbvqVar);
        zzfhj zzfhjVarZza = zzfhi.zza(context, 11);
        zzfht.zzd(cVarZzc, zzfhjVarZza);
        j6.c cVarZzn = zzgdn.zzn(cVarZzc, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdxq
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                zzdyy zzdyyVar = (zzdyy) obj;
                return zzgdn.zzh(new zzfcn(new zzfck(this.zza.zzd), zzfcm.zza(new InputStreamReader(zzdyyVar.zzb()), zzdyyVar.zza().zzm)));
            }
        }, this.zzc);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfR)).booleanValue()) {
            cVarZzn = zzgdn.zzf(zzgdn.zzo(cVarZzn, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfS)).intValue(), TimeUnit.SECONDS, this.zze), TimeoutException.class, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdxr
                @Override // com.google.android.gms.internal.ads.zzgcu
                public final j6.c zza(Object obj) {
                    return zzgdn.zzg(new zzdwm(5));
                }
            }, zzcaf.zzg);
        }
        zzfht.zza(cVarZzn, this.zzg, zzfhjVarZza);
        zzgdn.zzr(cVarZzn, new zzdxs(this), zzcaf.zzg);
        return cVarZzn;
    }
}
