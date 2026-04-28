package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbxf implements RewardItem {
    private final zzbws zza;

    public zzbxf(zzbws zzbwsVar) {
        this.zza = zzbwsVar;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public final int getAmount() {
        zzbws zzbwsVar = this.zza;
        if (zzbwsVar != null) {
            try {
                return zzbwsVar.zze();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Could not forward getAmount to RewardItem", e2);
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    @Nullable
    public final String getType() {
        zzbws zzbwsVar = this.zza;
        if (zzbwsVar != null) {
            try {
                return zzbwsVar.zzf();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Could not forward getType to RewardItem", e2);
            }
        }
        return null;
    }
}
