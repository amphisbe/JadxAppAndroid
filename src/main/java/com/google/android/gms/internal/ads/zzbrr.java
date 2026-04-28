package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbrr extends zzayu implements zzbrs {
    public zzbrr() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i7 == 1) {
            String string = parcel.readString();
            zzayv.zzd(parcel);
            zze(string);
        } else if (i7 == 2) {
            String string2 = parcel.readString();
            zzayv.zzd(parcel);
            zzf(string2);
        } else {
            if (i7 != 3) {
                return false;
            }
            com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzayv.zza(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
            zzayv.zzd(parcel);
            zzg(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
