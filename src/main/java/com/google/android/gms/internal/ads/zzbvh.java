package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbvh extends zzayu implements zzbvi {
    public zzbvh() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i7 == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzayv.zza(parcel, ParcelFileDescriptor.CREATOR);
            zzayv.zzd(parcel);
            zzf(parcelFileDescriptor);
        } else if (i7 == 2) {
            com.google.android.gms.ads.internal.util.zzbb zzbbVar = (com.google.android.gms.ads.internal.util.zzbb) zzayv.zza(parcel, com.google.android.gms.ads.internal.util.zzbb.CREATOR);
            zzayv.zzd(parcel);
            zze(zzbbVar);
        } else {
            if (i7 != 3) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) zzayv.zza(parcel, ParcelFileDescriptor.CREATOR);
            zzbvq zzbvqVar = (zzbvq) zzayv.zza(parcel, zzbvq.CREATOR);
            zzayv.zzd(parcel);
            zzg(parcelFileDescriptor2, zzbvqVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
