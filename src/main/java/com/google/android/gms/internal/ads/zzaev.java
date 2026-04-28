package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaev {
    public static final zzaev zza = new zzaev(0, 0);
    public final long zzb;
    public final long zzc;

    public zzaev(long j, long j9) {
        this.zzb = j;
        this.zzc = j9;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaev.class == obj.getClass()) {
            zzaev zzaevVar = (zzaev) obj;
            if (this.zzb == zzaevVar.zzb && this.zzc == zzaevVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.zzb) * 31) + ((int) this.zzc);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[timeUs=");
        sb2.append(this.zzb);
        sb2.append(", position=");
        return Z1.a.g(this.zzc, "]", sb2);
    }
}
