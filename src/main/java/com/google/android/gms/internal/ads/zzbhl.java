package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbhl extends zzayt implements zzbhn {
    public zzbhl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbhn
    public final void zze(zzbhe zzbheVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, zzbheVar);
        zzdb(1, parcelZza);
    }
}
