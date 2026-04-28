package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzblw extends zzayt implements IInterface {
    public zzblw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    public final void zze(zzblq zzblqVar, zzblv zzblvVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zze(parcelZza, zzblqVar);
        zzayv.zzg(parcelZza, zzblvVar);
        zzdc(2, parcelZza);
    }
}
