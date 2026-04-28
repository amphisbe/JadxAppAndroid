package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class zzhgm {
    final LinkedHashMap zza;

    public zzhgm(int i7) {
        this.zza = zzhgo.zzb(i7);
    }

    public final zzhgm zza(Object obj, zzhha zzhhaVar) {
        zzhgz.zza(obj, "key");
        zzhgz.zza(zzhhaVar, "provider");
        this.zza.put(obj, zzhhaVar);
        return this;
    }
}
