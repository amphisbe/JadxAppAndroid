package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Strings;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeop implements zzeuc {

    @Nullable
    private final zzeyy zza;

    public zzeop(@Nullable zzeyy zzeyyVar) {
        this.zza = zzeyyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 15;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        zzeyy zzeyyVar = this.zza;
        if (zzeyyVar == null) {
            return zzgdn.zzh(new zzeoo(null));
        }
        String strZza = zzeyyVar.zza();
        return Strings.isEmptyOrWhitespace(strZza) ? zzgdn.zzh(new zzeoo(null)) : zzgdn.zzh(new zzeoo(strZza));
    }
}
