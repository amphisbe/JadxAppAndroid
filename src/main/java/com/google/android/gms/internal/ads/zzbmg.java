package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbmg extends zzayu implements zzbmh {
    public zzbmg() {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    public static zzbmh zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        return iInterfaceQueryLocalInterface instanceof zzbmh ? (zzbmh) iInterfaceQueryLocalInterface : new zzbmf(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i7 == 2) {
            zzf();
        } else {
            if (i7 != 3) {
                return false;
            }
            String string = parcel.readString();
            zzayv.zzd(parcel);
            zze(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
