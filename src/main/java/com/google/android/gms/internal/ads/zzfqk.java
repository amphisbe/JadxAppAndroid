package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfqk extends zzayu implements zzfql {
    public zzfqk() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        switch (i7) {
            case 2:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                parcel.readString();
                zzayv.zzd(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                zzayv.zzd(parcel);
                break;
            case 5:
                parcel.createByteArray();
                zzayv.zzd(parcel);
                break;
            case 6:
                parcel.readInt();
                zzayv.zzd(parcel);
                break;
            case 7:
                parcel.readInt();
                zzayv.zzd(parcel);
                break;
            case 8:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                zzayv.zzd(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
