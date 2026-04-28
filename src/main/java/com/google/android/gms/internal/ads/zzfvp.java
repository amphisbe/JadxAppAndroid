package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfvp {
    public static int zza(int i7, int i9, String str) {
        String strZzb;
        if (i7 >= 0 && i7 < i9) {
            return i7;
        }
        if (i7 < 0) {
            strZzb = zzfwg.zzb("%s (%s) must not be negative", TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7));
        } else {
            if (i9 < 0) {
                throw new IllegalArgumentException(AbstractC3879d.k(i9, "negative size: "));
            }
            strZzb = zzfwg.zzb("%s (%s) must be less than size (%s)", TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7), Integer.valueOf(i9));
        }
        throw new IndexOutOfBoundsException(strZzb);
    }

    public static int zzb(int i7, int i9, String str) {
        if (i7 < 0 || i7 > i9) {
            throw new IndexOutOfBoundsException(zzn(i7, i9, TextureRenderKeys.KEY_IS_INDEX));
        }
        return i7;
    }

    public static Object zzc(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException((String) obj2);
    }

    public static Object zzd(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(zzfwg.zzb(str, obj2));
    }

    public static void zze(boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException();
        }
    }

    public static void zzf(boolean z3, Object obj) {
        if (!z3) {
            throw new IllegalArgumentException((String) obj);
        }
    }

    public static void zzg(boolean z3, String str, char c5) {
        if (!z3) {
            throw new IllegalArgumentException(zzfwg.zzb(str, Character.valueOf(c5)));
        }
    }

    public static void zzh(boolean z3, String str, long j) {
        if (!z3) {
            throw new IllegalArgumentException(zzfwg.zzb(str, Long.valueOf(j)));
        }
    }

    public static void zzi(boolean z3, String str, Object obj) {
        if (!z3) {
            throw new IllegalArgumentException(zzfwg.zzb(str, obj));
        }
    }

    public static void zzj(boolean z3, String str, int i7, int i9) {
        if (!z3) {
            throw new IllegalArgumentException(zzfwg.zzb(str, Integer.valueOf(i7), Integer.valueOf(i9)));
        }
    }

    public static void zzk(int i7, int i9, int i10) {
        if (i7 < 0 || i9 < i7 || i9 > i10) {
            throw new IndexOutOfBoundsException((i7 < 0 || i7 > i10) ? zzn(i7, i10, "start index") : (i9 < 0 || i9 > i10) ? zzn(i9, i10, "end index") : zzfwg.zzb("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i7)));
        }
    }

    public static void zzl(boolean z3) {
        if (!z3) {
            throw new IllegalStateException();
        }
    }

    public static void zzm(boolean z3, Object obj) {
        if (!z3) {
            throw new IllegalStateException((String) obj);
        }
    }

    private static String zzn(int i7, int i9, String str) {
        if (i7 < 0) {
            return zzfwg.zzb("%s (%s) must not be negative", str, Integer.valueOf(i7));
        }
        if (i9 >= 0) {
            return zzfwg.zzb("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i7), Integer.valueOf(i9));
        }
        throw new IllegalArgumentException(AbstractC3879d.k(i9, "negative size: "));
    }
}
