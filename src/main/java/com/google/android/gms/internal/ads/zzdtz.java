package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdtz extends zzbwx {
    final /* synthetic */ zzdua zza;

    public zzdtz(zzdua zzduaVar) {
        Objects.requireNonNull(zzduaVar);
        this.zza = zzduaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwy
    public final void zze() throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzj(zzduaVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwy
    public final void zzf() throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzo(zzduaVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwy
    public final void zzg() throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzk(zzduaVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwy
    public final void zzh(int i7) throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzn(zzduaVar.zza, i7);
    }

    @Override // com.google.android.gms.internal.ads.zzbwy
    public final void zzi(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzn(zzduaVar.zza, zzeVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwy
    public final void zzj() throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzr(zzduaVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwy
    public final void zzk(zzbws zzbwsVar) throws RemoteException {
        zzdua zzduaVar = this.zza;
        zzduaVar.zzb.zzl(zzduaVar.zza, zzbwsVar);
    }
}
