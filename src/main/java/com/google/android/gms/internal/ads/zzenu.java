package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzenu implements zzeub {

    @Nullable
    final String zza;
    final int zzb;

    public zzenu(@Nullable String str, int i7) {
        this.zza = str;
        this.zzb = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* synthetic */ void zza(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        int i7;
        Bundle bundle = ((zzcva) obj).zza;
        String str = this.zza;
        if (TextUtils.isEmpty(str) || (i7 = this.zzb) == -1) {
            return;
        }
        Bundle bundleZza = zzfdk.zza(bundle, "pii");
        bundle.putBundle("pii", bundleZza);
        bundleZza.putString("pvid", str);
        bundleZza.putInt("pvid_s", i7);
    }
}
