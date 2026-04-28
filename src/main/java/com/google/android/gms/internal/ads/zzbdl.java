package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzbdl {
    public static boolean zza(@Nullable zzbdt zzbdtVar, @Nullable zzbdq zzbdqVar, String... strArr) {
        if (zzbdqVar == null) {
            return false;
        }
        zzbdtVar.zze(zzbdqVar, com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime(), strArr);
        return true;
    }
}
