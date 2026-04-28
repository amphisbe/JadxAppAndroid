package com.google.android.gms.internal.ads;

import C.h;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class zzelw implements zzeuc {
    private final Context zza;

    public zzelw(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return zzgdn.zzh(new zzelx(h.checkSelfPermission(this.zza, "com.google.android.gms.permission.AD_ID") == 0));
    }
}
