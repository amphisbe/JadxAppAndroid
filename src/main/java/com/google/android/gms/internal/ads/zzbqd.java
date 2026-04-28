package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.applovin.impl.N;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqd extends zzayt implements zzbqf {
    public zzbqd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final boolean zzA() throws RemoteException {
        Parcel parcelZzda = zzda(18, zza());
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final boolean zzB() throws RemoteException {
        Parcel parcelZzda = zzda(17, zza());
        boolean zZzh = zzayv.zzh(parcelZzda);
        parcelZzda.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final double zze() throws RemoteException {
        Parcel parcelZzda = zzda(8, zza());
        double d9 = parcelZzda.readDouble();
        parcelZzda.recycle();
        return d9;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final float zzf() throws RemoteException {
        Parcel parcelZzda = zzda(23, zza());
        float f5 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f5;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final float zzg() throws RemoteException {
        Parcel parcelZzda = zzda(25, zza());
        float f5 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f5;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final float zzh() throws RemoteException {
        Parcel parcelZzda = zzda(24, zza());
        float f5 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f5;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final Bundle zzi() throws RemoteException {
        Parcel parcelZzda = zzda(16, zza());
        Bundle bundle = (Bundle) zzayv.zza(parcelZzda, Bundle.CREATOR);
        parcelZzda.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final com.google.android.gms.ads.internal.client.zzed zzj() throws RemoteException {
        Parcel parcelZzda = zzda(11, zza());
        com.google.android.gms.ads.internal.client.zzed zzedVarZzb = com.google.android.gms.ads.internal.client.zzec.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzedVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final zzbgi zzk() throws RemoteException {
        Parcel parcelZzda = zzda(12, zza());
        zzbgi zzbgiVarZzj = zzbgh.zzj(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbgiVarZzj;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final zzbgp zzl() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        zzbgp zzbgpVarZzh = zzbgo.zzh(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbgpVarZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final IObjectWrapper zzm() throws RemoteException {
        return N.f(zzda(13, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final IObjectWrapper zzn() throws RemoteException {
        return N.f(zzda(14, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final IObjectWrapper zzo() throws RemoteException {
        return N.f(zzda(15, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final String zzp() throws RemoteException {
        Parcel parcelZzda = zzda(7, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final String zzq() throws RemoteException {
        Parcel parcelZzda = zzda(4, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final String zzr() throws RemoteException {
        Parcel parcelZzda = zzda(6, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final String zzs() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final String zzt() throws RemoteException {
        Parcel parcelZzda = zzda(10, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final String zzu() throws RemoteException {
        Parcel parcelZzda = zzda(9, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final List zzv() throws RemoteException {
        Parcel parcelZzda = zzda(3, zza());
        ArrayList arrayListZzb = zzayv.zzb(parcelZzda);
        parcelZzda.recycle();
        return arrayListZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final void zzw(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, iObjectWrapper);
        zzdb(20, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final void zzx() throws RemoteException {
        zzdb(19, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final void zzy(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, iObjectWrapper);
        zzayv.zzg(parcelZza, iObjectWrapper2);
        zzayv.zzg(parcelZza, iObjectWrapper3);
        zzdb(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final void zzz(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzayv.zzg(parcelZza, iObjectWrapper);
        zzdb(22, parcelZza);
    }
}
