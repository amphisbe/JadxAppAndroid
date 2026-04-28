package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbvd extends zzayu implements zzbve {
    public zzbvd() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        zzbvi zzbvgVar = null;
        zzbvj zzbvjVar = null;
        zzbvi zzbvgVar2 = null;
        zzbvi zzbvgVar3 = null;
        zzbvi zzbvgVar4 = null;
        switch (i7) {
            case 1:
                zzayv.zzd(parcel);
                parcel2.writeNoException();
                zzayv.zzf(parcel2, null);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                    if (iInterfaceQueryLocalInterface instanceof zzbvf) {
                    }
                }
                zzayv.zzd(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
            default:
                return false;
            case 4:
                zzbvq zzbvqVar = (zzbvq) zzayv.zza(parcel, zzbvq.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzbvgVar = iInterfaceQueryLocalInterface2 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface2 : new zzbvg(strongBinder2);
                }
                zzayv.zzd(parcel);
                zzg(zzbvqVar, zzbvgVar);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbvq zzbvqVar2 = (zzbvq) zzayv.zza(parcel, zzbvq.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzbvgVar4 = iInterfaceQueryLocalInterface3 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface3 : new zzbvg(strongBinder3);
                }
                zzayv.zzd(parcel);
                zzf(zzbvqVar2, zzbvgVar4);
                parcel2.writeNoException();
                return true;
            case 6:
                zzbvq zzbvqVar3 = (zzbvq) zzayv.zza(parcel, zzbvq.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzbvgVar3 = iInterfaceQueryLocalInterface4 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface4 : new zzbvg(strongBinder4);
                }
                zzayv.zzd(parcel);
                zze(zzbvqVar3, zzbvgVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                String string = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzbvgVar2 = iInterfaceQueryLocalInterface5 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface5 : new zzbvg(strongBinder5);
                }
                zzayv.zzd(parcel);
                zzh(string, zzbvgVar2);
                parcel2.writeNoException();
                return true;
            case 8:
                zzbva zzbvaVar = (zzbva) zzayv.zza(parcel, zzbva.CREATOR);
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
                    zzbvjVar = iInterfaceQueryLocalInterface6 instanceof zzbvj ? (zzbvj) iInterfaceQueryLocalInterface6 : new zzbvj(strongBinder6);
                }
                zzayv.zzd(parcel);
                zzi(zzbvaVar, zzbvjVar);
                parcel2.writeNoException();
                return true;
        }
    }
}
