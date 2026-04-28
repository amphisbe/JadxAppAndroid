package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbpu extends zzayt implements zzbpw {
    public zzbpu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zze() throws RemoteException {
        zzdb(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzf() throws RemoteException {
        zzdb(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzg(int i7) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        zzdb(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzh(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zze(parcelZza, zzeVar);
        zzdb(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzi(int i7, String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        parcelZza.writeString(str);
        zzdb(22, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzj(int i7) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzk(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zze(parcelZza, zzeVar);
        zzdb(24, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzl(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzdb(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzm() throws RemoteException {
        zzdb(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzn() throws RemoteException {
        zzdb(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzo() throws RemoteException {
        zzdb(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzp() throws RemoteException {
        zzdb(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzq(String str, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzdb(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzr(zzbhj zzbhjVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, zzbhjVar);
        parcelZza.writeString(str);
        zzdb(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzs(zzbwo zzbwoVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzt(zzbws zzbwsVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, zzbwsVar);
        zzdb(16, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzu() throws RemoteException {
        zzdb(25, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzv() throws RemoteException {
        zzdb(18, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzw() throws RemoteException {
        zzdb(11, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzx() throws RemoteException {
        zzdb(15, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzy() throws RemoteException {
        zzdb(20, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzz() throws RemoteException {
        zzdb(13, zza());
    }
}
