package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbtw {
    public final boolean zza;
    public final String zzb;
    public final boolean zzc;

    public zzbtw(boolean z3, String str, boolean z7) {
        this.zza = z3;
        this.zzb = str;
        this.zzc = z7;
    }

    @Nullable
    public static zzbtw zza(JSONObject jSONObject) {
        return new zzbtw(jSONObject.optBoolean("enable_prewarming", false), jSONObject.optString("prefetch_url", ""), jSONObject.optBoolean("skip_offline_notification_flow", false));
    }
}
