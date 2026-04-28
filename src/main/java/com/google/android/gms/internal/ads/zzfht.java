package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfht {
    public static void zza(j6.c cVar, zzfhu zzfhuVar, zzfhj zzfhjVar) {
        zzg(cVar, zzfhuVar, zzfhjVar, false);
    }

    public static void zzb(j6.c cVar, zzfhu zzfhuVar, zzfhj zzfhjVar) {
        zzg(cVar, zzfhuVar, zzfhjVar, true);
    }

    public static void zzc(j6.c cVar, zzfhu zzfhuVar, zzfhj zzfhjVar) {
        if (((Boolean) zzbex.zzc.zze()).booleanValue()) {
            zzgdn.zzr(zzgde.zzw(cVar), new zzfhs(zzfhuVar, zzfhjVar), zzcaf.zzg);
        }
    }

    public static void zzd(j6.c cVar, zzfhj zzfhjVar) {
        if (((Boolean) zzbex.zzc.zze()).booleanValue()) {
            zzgdn.zzr(zzgde.zzw(cVar), new zzfhq(zzfhjVar), zzcaf.zzg);
        }
    }

    public static boolean zze(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzji), str);
    }

    public static int zzf(zzfcw zzfcwVar) {
        int iZzg = com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzg(zzfcwVar) - 1;
        return (iZzg == 0 || iZzg == 1) ? 7 : 23;
    }

    private static void zzg(j6.c cVar, zzfhu zzfhuVar, zzfhj zzfhjVar, boolean z3) {
        if (((Boolean) zzbex.zzc.zze()).booleanValue()) {
            zzgdn.zzr(zzgde.zzw(cVar), new zzfhr(zzfhuVar, zzfhjVar, z3), zzcaf.zzg);
        }
    }
}
