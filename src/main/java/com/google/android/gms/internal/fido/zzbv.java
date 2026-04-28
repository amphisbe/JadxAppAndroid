package com.google.android.gms.internal.fido;

import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzbv {
    public static void zza(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(AbstractC4549a.g("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
