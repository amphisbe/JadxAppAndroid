package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.applovin.impl.N;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgk extends zzayt implements zzbgm {
    public zzbgk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final float zze() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        float f5 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f5;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final float zzf() throws RemoteException {
        Parcel parcelZzda = zzda(6, zza());
        float f5 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f5;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final float zzg() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        float f5 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f5;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final com.google.android.gms.ads.internal.client.zzed zzh() throws RemoteException {
        Parcel parcelZzda = zzda(7, zza());
        com.google.android.gms.ads.internal.client.zzed zzedVarZzb = com.google.android.gms.ads.internal.client.zzec.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzedVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final IObjectWrapper zzi() throws RemoteException {
        return N.f(zzda(4, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, iObjectWrapper);
        zzdb(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final boolean zzk() throws RemoteException {
        Parcel parcelZzda = zzda(10, zza());
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final boolean zzl() throws RemoteException {
        Parcel parcelZzda = zzda(8, zza());
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    public final void zzm(zzbhx zzbhxVar) throws RemoteException {
        throw null;
    }
}
