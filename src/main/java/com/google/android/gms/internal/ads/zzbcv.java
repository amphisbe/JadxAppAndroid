package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbcv {
    private final int zza;
    private final String zzb;
    private final Object zzc;
    private final Object zzd;

    public /* synthetic */ zzbcv(int i7, String str, Object obj, Object obj2, zzbcu zzbcuVar) {
        this.zza = i7;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        com.google.android.gms.ads.internal.client.zzbd.zza().zzd(this);
    }

    public static zzbcv zzf(int i7, String str, float f5, float f10) {
        return new zzbcs(1, str, Float.valueOf(f5), Float.valueOf(f10));
    }

    public static zzbcv zzg(int i7, String str, int i9, int i10) {
        return new zzbcq(1, str, Integer.valueOf(i9), Integer.valueOf(i10));
    }

    public static zzbcv zzh(int i7, String str, long j, long j9) {
        return new zzbcr(1, str, Long.valueOf(j), Long.valueOf(j9));
    }

    public static zzbcv zzi(int i7, String str) {
        zzbct zzbctVar = new zzbct(1, "gads:sdk_core_constants:experiment_id", null, null);
        com.google.android.gms.ads.internal.client.zzbd.zza().zzc(zzbctVar);
        return zzbctVar;
    }

    public static zzbcv zzj(int i7, String str) {
        zzbct zzbctVar = new zzbct(1, "gads:sdk_core_constants_service:experiment_id", null, null);
        com.google.android.gms.ads.internal.client.zzbd.zza().zze(zzbctVar);
        return zzbctVar;
    }

    public abstract Object zza(JSONObject jSONObject);

    public abstract Object zzb(Bundle bundle);

    public abstract Object zzc(SharedPreferences sharedPreferences);

    public abstract void zzd(SharedPreferences.Editor editor, Object obj);

    public final int zze() {
        return this.zza;
    }

    public final Object zzk() {
        return com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(this);
    }

    public final Object zzl() {
        return com.google.android.gms.ads.internal.client.zzbd.zzc().zzf() ? this.zzd : this.zzc;
    }

    public final String zzm() {
        return this.zzb;
    }
}
