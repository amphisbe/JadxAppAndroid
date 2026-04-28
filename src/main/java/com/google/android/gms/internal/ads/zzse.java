package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.facebook.ads.AdError;

/* JADX INFO: loaded from: classes2.dex */
final class zzse implements zzsh {
    @Override // com.google.android.gms.internal.ads.zzsh
    public final int zza(zzz zzzVar) {
        return zzzVar.zzs != null ? 1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.zzsh
    public final /* synthetic */ zzsg zzb(zzsc zzscVar, zzz zzzVar) {
        return zzsg.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzsh
    @Nullable
    public final zzsi zzc(@Nullable zzsc zzscVar, zzz zzzVar) {
        if (zzzVar.zzs == null) {
            return null;
        }
        return new zzsi(new zzsa(new zzsk(1), AdError.MEDIAVIEW_MISSING_ERROR_CODE));
    }
}
