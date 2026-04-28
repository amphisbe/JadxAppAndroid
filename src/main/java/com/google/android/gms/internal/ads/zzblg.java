package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzblg extends zzayu implements zzblh {
    public zzblg() {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
    }

    public static zzblh zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
        return iInterfaceQueryLocalInterface instanceof zzblh ? (zzblh) iInterfaceQueryLocalInterface : new zzblf(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i7 == 1) {
            String string = parcel.readString();
            zzayv.zzd(parcel);
            zzf(string);
        } else {
            if (i7 != 2) {
                return false;
            }
            zze();
        }
        parcel2.writeNoException();
        return true;
    }
}
