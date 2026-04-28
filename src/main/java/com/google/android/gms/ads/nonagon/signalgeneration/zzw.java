package com.google.android.gms.ads.nonagon.signalgeneration;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdep;
import com.google.android.gms.internal.ads.zzdsd;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzw implements zzdep {
    private final zzdsd zza;
    private final zzv zzb;
    private final String zzc;
    private final int zzd;

    public zzw(zzdsd zzdsdVar, zzv zzvVar, String str, int i7) {
        this.zza = zzdsdVar;
        this.zzb = zzvVar;
        this.zzc = str;
        this.zzd = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzdep
    public final void zze(@Nullable zzbk zzbkVar) {
        String strOptString;
        if (zzbkVar == null || this.zzd == 2) {
            return;
        }
        if (TextUtils.isEmpty(zzbkVar.zzc)) {
            this.zzb.zze(this.zzc, zzbkVar.zzb, this.zza);
            return;
        }
        try {
            strOptString = new JSONObject(zzbkVar.zzc).optString("request_id");
        } catch (JSONException e2) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "RenderSignals.getRequestId");
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        this.zzb.zze(strOptString, zzbkVar.zzc, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdep
    public final void zzf(@Nullable String str) {
    }
}
