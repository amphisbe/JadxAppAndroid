package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbdb implements zzbft {
    final /* synthetic */ SharedPreferences zza;

    public zzbdb(zzbdc zzbdcVar, SharedPreferences sharedPreferences) {
        this.zza = sharedPreferences;
        Objects.requireNonNull(zzbdcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbft
    public final Boolean zza(String str, boolean z3) {
        try {
            return Boolean.valueOf(this.zza.getBoolean(str, z3));
        } catch (ClassCastException unused) {
            return Boolean.valueOf(this.zza.getString(str, String.valueOf(z3)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbft
    public final Double zzb(String str, double d9) {
        try {
            return Double.valueOf(this.zza.getFloat(str, (float) d9));
        } catch (ClassCastException unused) {
            return Double.valueOf(this.zza.getString(str, String.valueOf(d9)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbft
    public final Long zzc(String str, long j) {
        try {
            return Long.valueOf(this.zza.getLong(str, j));
        } catch (ClassCastException unused) {
            return Long.valueOf(this.zza.getInt(str, (int) j));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbft
    public final String zzd(String str, String str2) {
        return this.zza.getString(str, str2);
    }
}
