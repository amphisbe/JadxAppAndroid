package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeja implements zzedm {
    private final Context zza;
    private final zzcpx zzb;

    @Nullable
    private final zzbdz zzc;
    private final zzgdy zzd;
    private final zzfha zze;

    public zzeja(Context context, zzcpx zzcpxVar, zzfha zzfhaVar, zzgdy zzgdyVar, @Nullable zzbdz zzbdzVar) {
        this.zza = context;
        this.zzb = zzcpxVar;
        this.zze = zzfhaVar;
        this.zzd = zzgdyVar;
        this.zzc = zzbdzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final j6.c zza(zzfcn zzfcnVar, zzfca zzfcaVar) {
        zzeiy zzeiyVar = new zzeiy(this, new View(this.zza), null, new zzcqy() { // from class: com.google.android.gms.internal.ads.zzeiw
            @Override // com.google.android.gms.internal.ads.zzcqy
            public final com.google.android.gms.ads.internal.client.zzed zza() {
                return null;
            }
        }, (zzfcb) zzfcaVar.zzu.get(0));
        zzcot zzcotVarZza = this.zzb.zza(new zzcrq(zzfcnVar, zzfcaVar, null), zzeiyVar);
        zzeiz zzeizVarZzm = zzcotVarZza.zzm();
        zzfcf zzfcfVar = zzfcaVar.zzs;
        final zzbdu zzbduVar = new zzbdu(zzeizVarZzm, zzfcfVar.zzb, zzfcfVar.zza);
        zzfgu zzfguVar = zzfgu.CUSTOM_RENDER_SYN;
        zzfha zzfhaVar = this.zze;
        Objects.requireNonNull(zzfhaVar);
        return zzfgk.zzd(new zzfgf() { // from class: com.google.android.gms.internal.ads.zzeix
            @Override // com.google.android.gms.internal.ads.zzfgf
            public final void zza() throws RemoteException {
                this.zza.zzc.zze(zzbduVar);
            }
        }, this.zzd, zzfguVar, zzfhaVar).zzb(zzfgu.CUSTOM_RENDER_ACK).zzd(zzgdn.zzh(zzcotVarZza.zza())).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final boolean zzb(zzfcn zzfcnVar, zzfca zzfcaVar) {
        zzfcf zzfcfVar;
        return (this.zzc == null || (zzfcfVar = zzfcaVar.zzs) == null || zzfcfVar.zza == null) ? false : true;
    }
}
