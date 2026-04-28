package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeo {
    public static final zzeo zza = new zzeo(-1, -1);
    private final int zzb;
    private final int zzc;

    static {
        new zzeo(0, 0);
    }

    public zzeo(int i7, int i9) {
        boolean z3 = false;
        if ((i7 == -1 || i7 >= 0) && (i9 == -1 || i9 >= 0)) {
            z3 = true;
        }
        zzdd.zzd(z3);
        this.zzb = i7;
        this.zzc = i9;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzeo) {
            zzeo zzeoVar = (zzeo) obj;
            if (this.zzb == zzeoVar.zzb && this.zzc == zzeoVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.zzb;
        return ((i7 >>> 16) | (i7 << 16)) ^ this.zzc;
    }

    public final String toString() {
        return this.zzb + TextureRenderKeys.KEY_IS_X + this.zzc;
    }

    public final int zza() {
        return this.zzc;
    }

    public final int zzb() {
        return this.zzb;
    }
}
