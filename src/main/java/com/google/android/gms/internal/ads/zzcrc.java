package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcrc implements zzcrd {
    private final Map zza;

    public zzcrc(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzcrd
    @Nullable
    public final zzedm zza(int i7, String str) {
        return (zzedm) this.zza.get(str);
    }
}
