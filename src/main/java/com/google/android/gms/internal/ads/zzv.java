package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzv {
    private final SparseBooleanArray zza;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzv) {
            return this.zza.equals(((zzv) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zza(int i7) {
        SparseBooleanArray sparseBooleanArray = this.zza;
        zzdd.zza(i7, 0, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i7);
    }

    public final int zzb() {
        return this.zza.size();
    }

    public final boolean zzc(int i7) {
        return this.zza.get(i7);
    }
}
