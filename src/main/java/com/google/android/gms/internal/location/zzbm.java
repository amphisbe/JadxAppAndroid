package com.google.android.gms.internal.location;

import com.ss.texturerender.TextureRenderKeys;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbm {
    public static int zza(int i7, int i9, @NullableDecl String str) {
        String strZza;
        if (i7 >= 0 && i7 < i9) {
            return i7;
        }
        if (i7 < 0) {
            strZza = zzbn.zza("%s (%s) must not be negative", TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7));
        } else {
            if (i9 < 0) {
                throw new IllegalArgumentException(AbstractC4653o.a(26, i9, "negative size: "));
            }
            strZza = zzbn.zza("%s (%s) must be less than size (%s)", TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7), Integer.valueOf(i9));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i7, int i9, @NullableDecl String str) {
        if (i7 < 0 || i7 > i9) {
            throw new IndexOutOfBoundsException(zzd(i7, i9, TextureRenderKeys.KEY_IS_INDEX));
        }
        return i7;
    }

    public static void zzc(int i7, int i9, int i10) {
        if (i7 < 0 || i9 < i7 || i9 > i10) {
            throw new IndexOutOfBoundsException((i7 < 0 || i7 > i10) ? zzd(i7, i10, "start index") : (i9 < 0 || i9 > i10) ? zzd(i9, i10, "end index") : zzbn.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i7)));
        }
    }

    private static String zzd(int i7, int i9, @NullableDecl String str) {
        if (i7 < 0) {
            return zzbn.zza("%s (%s) must not be negative", str, Integer.valueOf(i7));
        }
        if (i9 >= 0) {
            return zzbn.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i7), Integer.valueOf(i9));
        }
        throw new IllegalArgumentException(AbstractC4653o.a(26, i9, "negative size: "));
    }
}
