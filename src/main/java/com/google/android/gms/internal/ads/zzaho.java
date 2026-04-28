package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaho implements zzau {
    public final List zza;

    public zzaho(List list) {
        this.zza = list;
        boolean z3 = false;
        if (!list.isEmpty()) {
            long j = ((zzahn) list.get(0)).zzb;
            int i7 = 1;
            while (true) {
                if (i7 >= list.size()) {
                    break;
                }
                if (((zzahn) list.get(i7)).zza < j) {
                    z3 = true;
                    break;
                } else {
                    j = ((zzahn) list.get(i7)).zzb;
                    i7++;
                }
            }
        }
        zzdd.zzd(!z3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzaho.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzaho) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.zza.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzau
    public final /* synthetic */ void zza(zzar zzarVar) {
    }
}
