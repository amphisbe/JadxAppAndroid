package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface zzbgp extends IInterface {
    double zzb() throws RemoteException;

    int zzc() throws RemoteException;

    int zzd() throws RemoteException;

    Uri zze() throws RemoteException;

    IObjectWrapper zzf() throws RemoteException;

    @Nullable
    Map zzg() throws RemoteException;
}
