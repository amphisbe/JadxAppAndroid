package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.internal.ads.zzbmj;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzew extends zzbmj {
    final /* synthetic */ zzey zza;

    public /* synthetic */ zzew(zzey zzeyVar, zzex zzexVar) {
        Objects.requireNonNull(zzeyVar);
        this.zza = zzeyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbmk
    public final void zzb(List list) throws RemoteException {
        int i7;
        ArrayList arrayList;
        zzey zzeyVar = this.zza;
        synchronized (zzeyVar.zzf) {
            zzeyVar.zzi = false;
            zzeyVar.zzj = true;
            arrayList = new ArrayList(zzeyVar.zzh);
            zzeyVar.zzh.clear();
        }
        InitializationStatus initializationStatusZzA = zzey.zzA(list);
        int size = arrayList.size();
        for (i7 = 0; i7 < size; i7++) {
            ((OnInitializationCompleteListener) arrayList.get(i7)).onInitializationComplete(initializationStatusZzA);
        }
    }
}
