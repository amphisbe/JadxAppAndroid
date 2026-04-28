package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahn {
    public final long zza;
    public final long zzb;
    public final int zzc;

    public zzahn(long j, long j9, int i7) {
        zzdd.zzd(j < j9);
        this.zza = j;
        this.zzb = j9;
        this.zzc = i7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahn.class == obj.getClass()) {
            zzahn zzahnVar = (zzahn) obj;
            if (this.zza == zzahnVar.zza && this.zzb == zzahnVar.zzb && this.zzc == zzahnVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Long.valueOf(this.zzb), Integer.valueOf(this.zzc));
    }

    public final String toString() {
        long j = this.zza;
        long j9 = this.zzb;
        int i7 = this.zzc;
        String str = zzex.zza;
        Locale locale = Locale.US;
        StringBuilder sbR = AbstractC3879d.r(j, "Segment: startTimeMs=", ", endTimeMs=");
        sbR.append(j9);
        sbR.append(", speedDivisor=");
        sbR.append(i7);
        return sbR.toString();
    }
}
