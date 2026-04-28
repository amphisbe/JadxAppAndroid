package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.internal.ads.zzbge;

/* JADX INFO: loaded from: classes2.dex */
public class MediationNativeAdConfiguration extends MediationAdConfiguration {

    @Nullable
    private final zzbge zza;

    public MediationNativeAdConfiguration(Context context, String str, Bundle bundle, Bundle bundle2, boolean z3, @Nullable Location location, int i7, int i9, @Nullable String str2, String str3, @Nullable zzbge zzbgeVar) {
        super(context, str, bundle, bundle2, z3, location, i7, i9, str2, str3);
        this.zza = zzbgeVar;
    }

    @NonNull
    public NativeAdOptions getNativeAdOptions() {
        return zzbge.zza(this.zza);
    }
}
