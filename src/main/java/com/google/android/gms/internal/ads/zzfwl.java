package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfwl {
    public static zzfwh zza(zzfwh zzfwhVar) {
        return ((zzfwhVar instanceof zzfwk) || (zzfwhVar instanceof zzfwi)) ? zzfwhVar : zzfwhVar instanceof Serializable ? new zzfwi(zzfwhVar) : new zzfwk(zzfwhVar);
    }
}
