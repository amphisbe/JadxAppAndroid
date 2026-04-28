package com.google.android.gms.internal.ads;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes2.dex */
final class zzfox implements zzfoy {
    private static final zzatq zza;

    static {
        zzast zzastVarZza = zzatq.zza();
        zzastVarZza.zzv(ExifInterface.LONGITUDE_EAST);
        zza = (zzatq) zzastVarZza.zzbr();
    }

    @Override // com.google.android.gms.internal.ads.zzfoy
    public final zzatq zza() {
        return zza;
    }
}
