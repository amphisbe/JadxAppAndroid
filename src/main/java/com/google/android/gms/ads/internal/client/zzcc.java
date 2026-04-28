package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayt;
import com.google.android.gms.internal.ads.zzayv;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcc extends zzayt implements zzce {
    public zzcc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloadCallback");
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final void zze(zzfv zzfvVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zze(parcelZza, zzfvVar);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final void zzf(zzfv zzfvVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zze(parcelZza, zzfvVar);
        zzdb(2, parcelZza);
    }
}
