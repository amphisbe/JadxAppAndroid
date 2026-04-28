package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfdg implements zzgdj {
    final /* synthetic */ zzcfg zza;
    final /* synthetic */ zzcmq zzb;
    final /* synthetic */ zzfjy zzc;
    final /* synthetic */ zzeca zzd;

    public zzfdg(zzcfg zzcfgVar, zzcmq zzcmqVar, zzfjy zzfjyVar, zzeca zzecaVar) {
        this.zza = zzcfgVar;
        this.zzb = zzcmqVar;
        this.zzc = zzfjyVar;
        this.zzd = zzecaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcmq zzcmqVar;
        String str = (String) obj;
        zzcfg zzcfgVar = this.zza;
        zzfca zzfcaVarZzD = zzcfgVar.zzD();
        if (zzfcaVarZzD != null && !zzfcaVarZzD.zzai) {
            com.google.android.gms.ads.internal.util.client.zzv zzvVar = zzfcaVarZzD.zzax;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkx)).booleanValue() && (zzcmqVar = this.zzb) != null && zzcmq.zzj(str)) {
                zzcmqVar.zzi(str, this.zzc, com.google.android.gms.ads.internal.client.zzbb.zze(), zzvVar);
                return;
            } else {
                this.zzc.zzd(str, zzvVar, null, null);
                return;
            }
        }
        zzfcd zzfcdVarZzR = zzcfgVar.zzR();
        if (zzfcdVarZzR == null) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingClickGmsgHandler");
            return;
        }
        long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
        boolean zZzA = com.google.android.gms.ads.internal.zzv.zzp().zzA(zzcfgVar.getContext());
        boolean z3 = false;
        boolean z7 = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgx)).booleanValue() && zzfcaVarZzD != null && zzfcaVarZzD.zzS;
        if (zzfcaVarZzD != null && zzfcaVarZzD.zzad != null) {
            z3 = true;
        }
        this.zzd.zzd(new zzecc(jCurrentTimeMillis, zzfcdVarZzR.zzb, str, (zZzA || z7 || z3) ? 2 : 1));
    }
}
