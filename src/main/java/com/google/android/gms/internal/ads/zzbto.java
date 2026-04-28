package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbto extends zzayt implements zzbtq {
    public zzbto(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final boolean zzH() throws RemoteException {
        Parcel parcelZzda = zzda(11, zza());
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzh(int i7, int i9, Intent intent) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        parcelZza.writeInt(i9);
        zzayv.zze(parcelZza, intent);
        zzdb(12, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzi() throws RemoteException {
        zzdb(10, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, iObjectWrapper);
        zzdb(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzl(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zze(parcelZza, bundle);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzm() throws RemoteException {
        zzdb(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzo() throws RemoteException {
        zzdb(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzp(int i7, String[] strArr, int[] iArr) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        parcelZza.writeStringArray(strArr);
        parcelZza.writeIntArray(iArr);
        zzdb(15, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzq() throws RemoteException {
        zzdb(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzr() throws RemoteException {
        zzdb(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzs(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zze(parcelZza, bundle);
        Parcel parcelZzda = zzda(6, parcelZza);
        if (parcelZzda.readInt() != 0) {
            bundle.readFromParcel(parcelZzda);
        }
        parcelZzda.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzt() throws RemoteException {
        zzdb(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzu() throws RemoteException {
        zzdb(7, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzv() throws RemoteException {
        zzdb(14, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzx() throws RemoteException {
        zzdb(9, zza());
    }
}
