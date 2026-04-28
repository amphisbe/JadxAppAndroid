package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgbr implements Serializable {
    private final int[] zza;
    private final int zzb;

    private zzgbr(int[] iArr, int i7, int i9) {
        this.zza = iArr;
        this.zzb = i9;
    }

    public static zzgbr zzb(int[] iArr) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        return new zzgbr(iArrCopyOf, 0, iArrCopyOf.length);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgbr)) {
            return false;
        }
        zzgbr zzgbrVar = (zzgbr) obj;
        int i7 = this.zzb;
        if (i7 != zzgbrVar.zzb) {
            return false;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            if (zza(i9) != zzgbrVar.zza(i9)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i7 = 1;
        for (int i9 = 0; i9 < this.zzb; i9++) {
            i7 = (i7 * 31) + this.zza[i9];
        }
        return i7;
    }

    public final String toString() {
        int i7 = this.zzb;
        if (i7 == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(i7 * 5);
        sb2.append('[');
        int[] iArr = this.zza;
        sb2.append(iArr[0]);
        for (int i9 = 1; i9 < i7; i9++) {
            sb2.append(", ");
            sb2.append(iArr[i9]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public final int zza(int i7) {
        zzfvp.zza(i7, this.zzb, TextureRenderKeys.KEY_IS_INDEX);
        return this.zza[i7];
    }
}
