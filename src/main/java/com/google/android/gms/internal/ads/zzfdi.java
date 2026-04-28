package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfdi {
    private final zzfca zza;
    private final zzfcd zzb;
    private final zzfjy zzc;
    private final zzfjq zzd;
    private final zzfhu zze;
    private final zzcmq zzf;

    public zzfdi(zzfjy zzfjyVar, zzfjq zzfjqVar, zzfca zzfcaVar, zzfcd zzfcdVar, zzcmq zzcmqVar, zzfhu zzfhuVar) {
        this.zza = zzfcaVar;
        this.zzb = zzfcdVar;
        this.zzc = zzfjyVar;
        this.zzd = zzfjqVar;
        this.zzf = zzcmqVar;
        this.zze = zzfhuVar;
    }

    public final void zza(List list, @Nullable zzcyi zzcyiVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzb((String) it.next(), 2, zzcyiVar);
        }
    }

    public final void zzb(String str, int i7, @Nullable zzcyi zzcyiVar) {
        zzfca zzfcaVar = this.zza;
        if (zzfcaVar.zzai) {
            this.zzd.zza(str, this.zzb.zzb, i7);
            return;
        }
        this.zzc.zzd(str, zzfcaVar.zzax, this.zze, zzcyiVar);
    }

    public final void zzc(List list, int i7) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zzgdn.zzr((((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkx)).booleanValue() && zzcmq.zzj(str)) ? this.zzf.zze(str, com.google.android.gms.ads.internal.client.zzbb.zze()) : zzgdn.zzh(str), new zzfdh(this, i7), zzcaf.zza);
        }
    }
}
