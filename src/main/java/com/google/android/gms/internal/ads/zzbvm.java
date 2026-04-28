package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvm extends zzbvk {
    private final Object zza = new Object();
    private final Context zzb;

    @Nullable
    private SharedPreferences zzc;
    private final zzbom zzd;
    private final VersionInfoParcel zze;

    public zzbvm(Context context, zzbom zzbomVar, VersionInfoParcel versionInfoParcel) {
        this.zzb = context.getApplicationContext();
        this.zze = versionInfoParcel;
        this.zzd = zzbomVar;
    }

    public static /* synthetic */ Void zzb(zzbvm zzbvmVar, JSONObject jSONObject) {
        zzbcv zzbcvVar = zzbde.zza;
        com.google.android.gms.ads.internal.client.zzbd.zzb();
        SharedPreferences sharedPreferencesZza = zzbcx.zza(zzbvmVar.zzb);
        if (sharedPreferencesZza == null) {
            return null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesZza.edit();
        Objects.requireNonNull(com.google.android.gms.ads.internal.client.zzbd.zza());
        int i7 = zzbeu.zza;
        com.google.android.gms.ads.internal.client.zzbd.zza().zzf(editorEdit, 1, jSONObject);
        com.google.android.gms.ads.internal.client.zzbd.zzb();
        editorEdit.commit();
        SharedPreferences sharedPreferences = zzbvmVar.zzc;
        if (sharedPreferences == null) {
            return null;
        }
        sharedPreferences.edit().putLong("js_last_update", com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis()).apply();
        return null;
    }

    public static JSONObject zzc(Context context, VersionInfoParcel versionInfoParcel) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (((Boolean) zzbfe.zzb.zze()).booleanValue()) {
                jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, context.getPackageName());
            }
            jSONObject.put("js", versionInfoParcel.afmaVersion);
            jSONObject.put("mf", zzbfe.zzc.zze());
            jSONObject.put("cl", "785558560");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451000);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", DynamiteModule.getRemoteVersion(context, ModuleDescriptor.MODULE_ID));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzbvk
    public final j6.c zza() {
        synchronized (this.zza) {
            try {
                if (this.zzc == null) {
                    this.zzc = this.zzb.getSharedPreferences("google_ads_flags_meta", 0);
                }
            } finally {
            }
        }
        SharedPreferences sharedPreferences = this.zzc;
        if (com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("js_last_update", 0L) : 0L) < ((Long) zzbfe.zzd.zze()).longValue()) {
            return zzgdn.zzh(null);
        }
        return zzgdn.zzm(this.zzd.zzb(zzc(this.zzb, this.zze)), new zzfve() { // from class: com.google.android.gms.internal.ads.zzbvl
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                zzbvm.zzb(this.zza, (JSONObject) obj);
                return null;
            }
        }, zzcaf.zzg);
    }
}
