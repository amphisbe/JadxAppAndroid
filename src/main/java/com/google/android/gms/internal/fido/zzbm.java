package com.google.android.gms.internal.fido;

import com.ss.texturerender.TextureRenderKeys;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbm {
    public static int zza(int i7, int i9, String str) {
        String strZza;
        if (i7 >= 0 && i7 < i9) {
            return i7;
        }
        if (i7 < 0) {
            strZza = zzbo.zza("%s (%s) must not be negative", TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7));
        } else {
            if (i9 < 0) {
                throw new IllegalArgumentException(AbstractC3879d.k(i9, "negative size: "));
            }
            strZza = zzbo.zza("%s (%s) must be less than size (%s)", TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7), Integer.valueOf(i9));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i7, int i9, String str) {
        if (i7 < 0 || i7 > i9) {
            throw new IndexOutOfBoundsException(zzg(i7, i9, TextureRenderKeys.KEY_IS_INDEX));
        }
        return i7;
    }

    public static void zzc(boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException();
        }
    }

    public static void zzd(boolean z3, String str, char c5) {
        if (!z3) {
            throw new IllegalArgumentException(zzbo.zza(str, Character.valueOf(c5)));
        }
    }

    public static void zze(int i7, int i9, int i10) {
        if (i7 < 0 || i9 < i7 || i9 > i10) {
            throw new IndexOutOfBoundsException((i7 < 0 || i7 > i10) ? zzg(i7, i10, "start index") : (i9 < 0 || i9 > i10) ? zzg(i9, i10, "end index") : zzbo.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i7)));
        }
    }

    public static void zzf(boolean z3, Object obj) {
        if (!z3) {
            throw new IllegalStateException((String) obj);
        }
    }

    private static String zzg(int i7, int i9, String str) {
        if (i7 < 0) {
            return zzbo.zza("%s (%s) must not be negative", str, Integer.valueOf(i7));
        }
        if (i9 >= 0) {
            return zzbo.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i7), Integer.valueOf(i9));
        }
        throw new IllegalArgumentException(AbstractC3879d.k(i9, "negative size: "));
    }
}
