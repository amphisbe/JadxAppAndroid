package com.google.android.gms.internal.measurement;

import U8.b;
import h6.T;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhy {
    private final boolean zza;

    public zzhy(zzhx zzhxVar) {
        b.k(zzhxVar, "BuildInfo must be non-null");
        this.zza = !zzhxVar.zza();
    }

    public final boolean zza(String str) {
        b.k(str, "flagName must not be null");
        if (this.zza) {
            return ((T) zzia.zza.get()).b(str);
        }
        return true;
    }
}
