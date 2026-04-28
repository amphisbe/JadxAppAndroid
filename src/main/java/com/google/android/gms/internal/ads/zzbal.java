package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbal {
    final long zza;
    final String zzb;
    final int zzc;

    public zzbal(long j, String str, int i7) {
        this.zza = j;
        this.zzb = str;
        this.zzc = i7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzbal)) {
            return false;
        }
        zzbal zzbalVar = (zzbal) obj;
        return zzbalVar.zza == this.zza && zzbalVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return (int) this.zza;
    }
}
