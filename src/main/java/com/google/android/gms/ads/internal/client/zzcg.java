package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayu;
import com.google.android.gms.internal.ads.zzayv;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcg extends zzayu implements zzch {
    public zzcg() {
        super("com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2");
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        zzea zzdyVar;
        if (i7 == 1) {
            String string = parcel.readString();
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzdyVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
                zzdyVar = iInterfaceQueryLocalInterface instanceof zzea ? (zzea) iInterfaceQueryLocalInterface : new zzdy(strongBinder);
            }
            zzayv.zzd(parcel);
            zzf(string, zzdyVar);
        } else if (i7 == 2) {
            String string2 = parcel.readString();
            zzayv.zzd(parcel);
            zzg(string2);
        } else {
            if (i7 != 3) {
                return false;
            }
            String string3 = parcel.readString();
            zze zzeVar = (zze) zzayv.zza(parcel, zze.CREATOR);
            zzayv.zzd(parcel);
            zze(string3, zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
