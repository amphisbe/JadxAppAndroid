package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcvr extends com.google.android.gms.ads.internal.client.zzdz {
    private final String zza;

    @Nullable
    private final String zzb;
    private final String zzc;

    @Nullable
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;

    @Nullable
    private final zzedr zzh;
    private final Bundle zzi;
    private final double zzj;

    public zzcvr(@Nullable zzfca zzfcaVar, String str, zzedr zzedrVar, @Nullable zzfcd zzfcdVar, String str2) {
        String string = null;
        this.zzb = zzfcaVar == null ? null : zzfcaVar.zzab;
        this.zzc = str2;
        this.zzd = zzfcdVar == null ? null : zzfcdVar.zzb;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && zzfcaVar != null) {
            try {
                string = zzfcaVar.zzv.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.zza = string != null ? string : str;
        this.zze = zzedrVar.zzc();
        this.zzh = zzedrVar;
        this.zzj = zzfcaVar == null ? 0.0d : zzfcaVar.zzaz;
        this.zzf = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() / 1000;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgY)).booleanValue() || zzfcdVar == null) {
            this.zzi = new Bundle();
        } else {
            this.zzi = zzfcdVar.zzk;
        }
        this.zzg = (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjG)).booleanValue() || zzfcdVar == null || TextUtils.isEmpty(zzfcdVar.zzi)) ? "" : zzfcdVar.zzi;
    }

    public final double zzc() {
        return this.zzj;
    }

    public final long zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    public final Bundle zze() {
        return this.zzi;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzv zzf() {
        zzedr zzedrVar = this.zzh;
        if (zzedrVar != null) {
            return zzedrVar.zza();
        }
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    public final String zzg() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    public final String zzh() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    @Nullable
    public final String zzi() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    public final List zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzg;
    }

    @Nullable
    public final String zzl() {
        return this.zzd;
    }
}
