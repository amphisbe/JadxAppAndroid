package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zzfhi {
    public static zzfhj zza(Context context, int i7) {
        boolean zBooleanValue;
        if (zzfhx.zza()) {
            int i9 = i7 - 2;
            if (i9 == 20 || i9 == 21) {
                zBooleanValue = ((Boolean) zzbex.zze.zze()).booleanValue();
            } else if (i9 != 110) {
                switch (i9) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        zBooleanValue = ((Boolean) zzbex.zzc.zze()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        zBooleanValue = ((Boolean) zzbex.zzd.zze()).booleanValue();
                        break;
                    case 5:
                        zBooleanValue = ((Boolean) zzbex.zzb.zze()).booleanValue();
                        break;
                }
            } else {
                zBooleanValue = ((Boolean) zzbex.zzf.zze()).booleanValue();
            }
            if (zBooleanValue) {
                return new zzfhl(context, i7);
            }
        }
        return new zzfiq();
    }

    public static zzfhj zzb(Context context, int i7, int i9, com.google.android.gms.ads.internal.client.zzm zzmVar) {
        zzfhj zzfhjVarZza = zza(context, i7);
        if (zzfhjVarZza instanceof zzfhl) {
            zzfhjVarZza.zzi();
            zzfhjVarZza.zzn(i9);
            zzfhjVarZza.zzf(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zza(zzmVar.zzm));
            String str = zzmVar.zzp;
            if (zzfht.zze(str)) {
                zzfhjVarZza.zze(str);
            }
        }
        return zzfhjVarZza;
    }
}
