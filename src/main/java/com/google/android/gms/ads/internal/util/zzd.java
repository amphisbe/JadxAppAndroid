package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.internal.ads.zzbfa;
import com.google.android.gms.internal.ads.zzcai;
import j6.c;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd {
    public static void zza(Context context) {
        int i7 = com.google.android.gms.ads.internal.util.client.zzl.zza;
        if (((Boolean) zzbfa.zza.zze()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) == 0 || com.google.android.gms.ads.internal.util.client.zzl.zzl()) {
                    return;
                }
                c cVarZzb = new zzc(context).zzb();
                int i9 = zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Updating ad debug logging enablement.");
                zzcai.zza(cVarZzb, "AdDebugLogUpdater.updateEnablement");
            } catch (Exception e2) {
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Fail to determine debug setting.", e2);
            }
        }
    }
}
