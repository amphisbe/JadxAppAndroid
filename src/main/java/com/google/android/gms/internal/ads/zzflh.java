package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzflh extends zzfld {
    public zzflh(ClientApi clientApi, Context context, int i7, zzbpq zzbpqVar, com.google.android.gms.ads.internal.client.zzfv zzfvVar, @Nullable com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfkg zzfkgVar, Clock clock) {
        super(clientApi, context, i7, zzbpqVar, zzfvVar, zzceVar, scheduledExecutorService, zzfkgVar, clock);
    }

    @Override // com.google.android.gms.internal.ads.zzfld
    @Nullable
    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza(Object obj) {
        try {
            return ((zzbwv) obj).zzd();
        } catch (RemoteException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to get response info for the rewarded ad.", e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfld
    public final j6.c zzb(Context context) {
        zzgeh zzgehVarZze = zzgeh.zze();
        zzbwv zzbwvVarZzp = this.zza.zzp(ObjectWrapper.wrap(context), this.zze.zza, this.zzd, this.zzc);
        zzflg zzflgVar = new zzflg(this, zzgehVarZze, zzbwvVarZzp);
        if (zzbwvVarZzp != null) {
            try {
                zzbwvVarZzp.zzh(this.zze.zzc, zzflgVar);
            } catch (RemoteException unused) {
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load rewarded ad.");
                zzgehVarZze.zzd(new zzfka(1, "remote exception"));
            }
        } else {
            zzgehVarZze.zzd(new zzfka(1, "Failed to create a rewarded ad."));
        }
        return zzgehVarZze;
    }

    public zzflh(String str, ClientApi clientApi, Context context, int i7, zzbpq zzbpqVar, com.google.android.gms.ads.internal.client.zzfv zzfvVar, @Nullable com.google.android.gms.ads.internal.client.zzch zzchVar, ScheduledExecutorService scheduledExecutorService, zzfkg zzfkgVar, Clock clock) {
        super(str, clientApi, context, i7, zzbpqVar, zzfvVar, zzchVar, scheduledExecutorService, zzfkgVar, clock);
    }
}
