package com.google.android.gms.internal.play_billing;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdd {
    public static Object zza(Object obj, int i7) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(AbstractC3879d.k(i7, "at index "));
    }

    public static Object[] zzb(Object[] objArr, int i7) {
        for (int i9 = 0; i9 < i7; i9++) {
            zza(objArr[i9], i9);
        }
        return objArr;
    }
}
