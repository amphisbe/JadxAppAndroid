package com.google.android.gms.internal.play_billing;

import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
final class zzbw {
    public static int zza(int i7, String str) {
        if (i7 >= 0) {
            return i7;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i7);
    }

    public static void zzb(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(AbstractC4549a.g("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
