package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzekc extends com.google.android.gms.ads.internal.client.zzbp {
    private final zzelj zza;

    public zzekc(Context context, zzche zzcheVar, zzfcu zzfcuVar, zzdje zzdjeVar, com.google.android.gms.ads.internal.client.zzbk zzbkVar) {
        zzell zzellVar = new zzell(zzdjeVar, zzcheVar.zzi());
        zzellVar.zze(zzbkVar);
        this.zza = new zzelj(new zzelv(zzcheVar, context, zzellVar, zzfcuVar), zzfcuVar.zzN());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final synchronized String zze() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final synchronized String zzf() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzg(com.google.android.gms.ads.internal.client.zzm zzmVar) throws RemoteException {
        this.zza.zzd(zzmVar, 1);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final synchronized void zzh(com.google.android.gms.ads.internal.client.zzm zzmVar, int i7) throws RemoteException {
        this.zza.zzd(zzmVar, i7);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final synchronized boolean zzi() throws RemoteException {
        return this.zza.zze();
    }
}
