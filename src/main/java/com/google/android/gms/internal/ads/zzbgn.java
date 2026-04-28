package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.applovin.impl.N;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgn extends zzayt implements zzbgp {
    public zzbgn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzbgp
    public final double zzb() throws RemoteException {
        Parcel parcelZzda = zzda(3, zza());
        double d9 = parcelZzda.readDouble();
        parcelZzda.recycle();
        return d9;
    }

    @Override // com.google.android.gms.internal.ads.zzbgp
    public final int zzc() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        int i7 = parcelZzda.readInt();
        parcelZzda.recycle();
        return i7;
    }

    @Override // com.google.android.gms.internal.ads.zzbgp
    public final int zzd() throws RemoteException {
        Parcel parcelZzda = zzda(4, zza());
        int i7 = parcelZzda.readInt();
        parcelZzda.recycle();
        return i7;
    }

    @Override // com.google.android.gms.internal.ads.zzbgp
    public final Uri zze() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        Uri uri = (Uri) zzayv.zza(parcelZzda, Uri.CREATOR);
        parcelZzda.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbgp
    public final IObjectWrapper zzf() throws RemoteException {
        return N.f(zzda(1, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbgp
    public final Map zzg() throws RemoteException {
        Parcel parcelZzda = zzda(6, zza());
        HashMap mapZzc = zzayv.zzc(parcelZzda);
        parcelZzda.recycle();
        return mapZzc;
    }
}
