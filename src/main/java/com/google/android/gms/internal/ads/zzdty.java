package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdty extends zzbxb {
    final /* synthetic */ zzdua zza;

    public zzdty(zzdua zzduaVar) {
        Objects.requireNonNull(zzduaVar);
        this.zza = zzduaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbxc
    public final void zze(int i7) throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzm(zzduaVar.zza, i7);
    }

    @Override // com.google.android.gms.internal.ads.zzbxc
    public final void zzf(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzm(zzduaVar.zza, zzeVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxc
    public final void zzg() throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzp(zzduaVar.zza);
    }
}
