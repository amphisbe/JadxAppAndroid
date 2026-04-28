package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayu;
import com.google.android.gms.internal.ads.zzayv;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzef extends zzayu implements zzeg {
    public zzef() {
        super("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i7 == 1) {
            zzi();
        } else if (i7 == 2) {
            zzh();
        } else if (i7 == 3) {
            zzg();
        } else if (i7 == 4) {
            zze();
        } else {
            if (i7 != 5) {
                return false;
            }
            boolean zZzh = zzayv.zzh(parcel);
            zzayv.zzd(parcel);
            zzf(zZzh);
        }
        parcel2.writeNoException();
        return true;
    }
}
