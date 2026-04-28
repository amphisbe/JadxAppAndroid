package com.google.android.gms.internal.ads;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyq {
    private final Object zza;
    private final int zzb;

    public zzgyq(Object obj, int i7) {
        this.zza = obj;
        this.zzb = i7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgyq)) {
            return false;
        }
        zzgyq zzgyqVar = (zzgyq) obj;
        return this.zza == zzgyqVar.zza && this.zzb == zzgyqVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * ExifInterface.COLOR_SPACE_UNCALIBRATED) + this.zzb;
    }
}
