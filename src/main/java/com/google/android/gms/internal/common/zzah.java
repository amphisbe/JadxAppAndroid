package com.google.android.gms.internal.common;

import m.AbstractC3879d;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes2.dex */
@NullMarked
public final class zzah {
    public static Object[] zza(Object[] objArr, int i7) {
        for (int i9 = 0; i9 < i7; i9++) {
            if (objArr[i9] == null) {
                throw new NullPointerException(AbstractC3879d.k(i9, "at index "));
            }
        }
        return objArr;
    }
}
