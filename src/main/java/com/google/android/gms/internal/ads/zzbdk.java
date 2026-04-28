package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzbdk {
    public static final void zza(zzbdj zzbdjVar, @Nullable zzbdh zzbdhVar) {
        if (zzbdhVar.zza() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        }
        if (TextUtils.isEmpty(zzbdhVar.zzb())) {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        zzbdjVar.zzd(zzbdhVar.zza(), zzbdhVar.zzb(), zzbdhVar.zzc(), zzbdhVar.zzd());
    }
}
