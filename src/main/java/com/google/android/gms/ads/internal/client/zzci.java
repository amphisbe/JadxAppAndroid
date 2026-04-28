package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayt;
import com.google.android.gms.internal.ads.zzayv;
import com.google.android.gms.internal.ads.zzbav;
import com.google.android.gms.internal.ads.zzbaw;
import com.google.android.gms.internal.ads.zzbpq;
import com.google.android.gms.internal.ads.zzbwu;
import com.google.android.gms.internal.ads.zzbwv;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzci extends zzayt implements zzck {
    public zzci(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloader");
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final int zze(int i7, String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(16, parcelZza);
        int i9 = parcelZzda.readInt();
        parcelZzda.recycle();
        return i9;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final Bundle zzf(int i7) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        Parcel parcelZzda = zzda(15, parcelZza);
        Bundle bundle = (Bundle) zzayv.zza(parcelZzda, Bundle.CREATOR);
        parcelZzda.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final zzbaw zzg(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(12, parcelZza);
        zzbaw zzbawVarZzb = zzbav.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbawVarZzb;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final zzbaw zzh(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(5, parcelZza);
        zzbaw zzbawVarZzb = zzbav.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbawVarZzb;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final zzbx zzi(String str) throws RemoteException {
        zzbx zzbvVar;
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(11, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbvVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbvVar = iInterfaceQueryLocalInterface instanceof zzbx ? (zzbx) iInterfaceQueryLocalInterface : new zzbv(strongBinder);
        }
        parcelZzda.recycle();
        return zzbvVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final zzbx zzj(String str) throws RemoteException {
        zzbx zzbvVar;
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(7, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbvVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbvVar = iInterfaceQueryLocalInterface instanceof zzbx ? (zzbx) iInterfaceQueryLocalInterface : new zzbv(strongBinder);
        }
        parcelZzda.recycle();
        return zzbvVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final zzfv zzk(int i7, String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(14, parcelZza);
        zzfv zzfvVar = (zzfv) zzayv.zza(parcelZzda, zzfv.CREATOR);
        parcelZzda.recycle();
        return zzfvVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final zzbwv zzl(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(13, parcelZza);
        zzbwv zzbwvVarZzt = zzbwu.zzt(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbwvVarZzt;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final zzbwv zzm(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(3, parcelZza);
        zzbwv zzbwvVarZzt = zzbwu.zzt(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbwvVarZzt;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final void zzn(int i7) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        zzdb(18, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final void zzo(zzbpq zzbpqVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, zzbpqVar);
        zzdb(8, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final void zzp(List list, zzce zzceVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzayv.zzg(parcelZza, zzceVar);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final boolean zzq(int i7, String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(17, parcelZza);
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final boolean zzr(int i7, String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i7);
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(10, parcelZza);
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final boolean zzs(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(4, parcelZza);
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final boolean zzt(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(6, parcelZza);
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final boolean zzu(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzda = zzda(2, parcelZza);
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.ads.internal.client.zzck
    public final boolean zzv(String str, zzfv zzfvVar, zzch zzchVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzayv.zze(parcelZza, zzfvVar);
        zzayv.zzg(parcelZza, zzchVar);
        Parcel parcelZzda = zzda(9, parcelZza);
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }
}
