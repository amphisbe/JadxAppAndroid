package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzefu implements zzedo {
    private final zzdpz zza;

    public zzefu(zzdpz zzdpzVar) {
        this.zza = zzdpzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzedo
    @Nullable
    public final zzedp zza(String str, JSONObject jSONObject) throws zzfdd {
        return new zzedp(this.zza.zzc(str, jSONObject), new zzefd(), str);
    }
}
