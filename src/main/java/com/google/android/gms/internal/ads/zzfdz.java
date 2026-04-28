package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfdz implements zzhgr {
    private zzfdz(zzfdy zzfdyVar) {
    }

    public static zzfdz zza(zzfdy zzfdyVar) {
        return new zzfdz(zzfdyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    public final /* synthetic */ Object zzb() {
        Clock defaultClock = DefaultClock.getInstance();
        zzhgz.zzb(defaultClock);
        return defaultClock;
    }
}
