package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafa {
    public final int zza;
    public final byte[] zzb;
    public final int zzc;
    public final int zzd;

    public zzafa(int i7, byte[] bArr, int i9, int i10) {
        this.zza = i7;
        this.zzb = bArr;
        this.zzc = i9;
        this.zzd = i10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzafa.class == obj.getClass()) {
            zzafa zzafaVar = (zzafa) obj;
            if (this.zza == zzafaVar.zza && this.zzc == zzafaVar.zzc && this.zzd == zzafaVar.zzd && Arrays.equals(this.zzb, zzafaVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.zza;
        return ((((Arrays.hashCode(this.zzb) + (i7 * 31)) * 31) + this.zzc) * 31) + this.zzd;
    }
}
