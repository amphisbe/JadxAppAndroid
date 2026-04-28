package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzboz implements zzbku {
    final /* synthetic */ zzbpa zza;
    private final zzboc zzb;
    private final zzcak zzc;

    public zzboz(zzbpa zzbpaVar, zzboc zzbocVar, zzcak zzcakVar) {
        Objects.requireNonNull(zzbpaVar);
        this.zza = zzbpaVar;
        this.zzb = zzbocVar;
        this.zzc = zzcakVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbku
    public final void zza(@Nullable String str) {
        try {
            if (str == null) {
                this.zzc.zzd(new zzbol());
            } else {
                this.zzc.zzd(new zzbol(str));
            }
        } catch (IllegalStateException unused) {
        } catch (Throwable th) {
            this.zzb.zzb();
            throw th;
        }
        this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbku
    public final void zzb(JSONObject jSONObject) {
        try {
            try {
                this.zzc.zzc(this.zza.zza.zza(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e2) {
                this.zzc.zzd(e2);
            }
        } finally {
            this.zzb.zzb();
        }
    }
}
