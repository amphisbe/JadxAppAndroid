package com.google.android.gms.internal.ads;

import Yb.l;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdrp implements zzcza, zzcxm, zzcwb, zzdep {
    private final zzdsd zza;
    private final zzdso zzb;
    private final int zzc;

    public zzdrp(zzdsd zzdsdVar, zzdso zzdsoVar, int i7) {
        this.zza = zzdsdVar;
        this.zzb = zzdsoVar;
        this.zzc = i7;
    }

    private final void zzc(@Nullable Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            long j = bundle.getLong(str);
            if (j >= 0) {
                this.zza.zzd(str, String.valueOf(j));
            }
        }
    }

    private final void zzd(Bundle bundle, zzfyq zzfyqVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcq)).booleanValue() || bundle == null) {
            return;
        }
        N.s(bundle, zzdrr.PUBLIC_API_CALLBACK.zza());
        zzdsd zzdsdVar = this.zza;
        zzdsdVar.zzc();
        if (bundle.containsKey("ls")) {
            zzdsdVar.zzd("ls", true != bundle.getBoolean("ls") ? "0" : "1");
        }
        int size = zzfyqVar.size();
        for (int i7 = 0; i7 < size; i7++) {
            zzdrs zzdrsVar = (zzdrs) zzfyqVar.get(i7);
            long j = bundle.getLong(zzdrsVar.zza().zza(), -1L);
            long j9 = bundle.getLong(zzdrsVar.zzb().zza(), -1L);
            if (j > 0 && j9 > 0) {
                zzdsdVar.zzd(zzdrsVar.zzc(), String.valueOf(j9 - j));
            }
        }
        zzc(bundle.getBundle("client_sig_latency_key"));
        zzc(bundle.getBundle("gms_sig_latency_key"));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhN)).booleanValue()) {
            if (bundle.containsKey("sod_h")) {
                zzdsdVar.zzd("sod_h", true != bundle.getBoolean("sod_h") ? "0" : "1");
            }
            if (bundle.containsKey("cmr")) {
                zzdsdVar.zzd("cmr", String.valueOf(bundle.getInt("cmr")));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwb
    public final void zzdD(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzdsd zzdsdVar = this.zza;
        zzdsdVar.zzb().put(TextureRenderKeys.KEY_IS_ACTION, "ftl");
        zzdsdVar.zzd("ftl", String.valueOf(zzeVar.zza));
        zzdsdVar.zzd("ed", zzeVar.zzc);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhv)).booleanValue()) {
            zzdsdVar.zzd("emsg", zzeVar.zzb);
        }
        this.zzb.zzg(zzdsdVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzcza
    public final void zzdn(zzbvq zzbvqVar) {
        this.zza.zzf(zzbvqVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcza
    public final void zzdo(zzfcn zzfcnVar) {
        this.zza.zze(zzfcnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdep
    public final void zze(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbk zzbkVar) {
        String str;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhg)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhN)).booleanValue()) {
                this.zza.zzb().put("sgw", String.valueOf(this.zzc));
            }
            if (zzbkVar == null) {
                zzdsd zzdsdVar = this.zza;
                zzdsdVar.zzb().put(TextureRenderKeys.KEY_IS_ACTION, "sgs");
                zzdsdVar.zzb().put("request_id", PerfUtils.NATIVE_SECURITY_SESSION_ID);
                this.zzb.zzg(zzdsdVar.zzb());
                return;
            }
            zzbvq zzbvqVar = zzbkVar.zzd;
            Bundle bundle = zzbkVar.zze;
            if (zzbvqVar != null) {
                zzd(zzbvqVar.zzm, zzdrs.zza);
            } else if (bundle != null && !bundle.isEmpty()) {
                zzd(bundle, zzdrs.zza);
            }
            try {
                JSONObject jSONObject = new JSONObject(TextUtils.isEmpty(zzbkVar.zzc) ? zzbkVar.zzb : zzbkVar.zzc);
                zzdsd zzdsdVar2 = this.zza;
                zzdsdVar2.zzb().put(TextureRenderKeys.KEY_IS_ACTION, "sgs");
                Map mapZzb = zzdsdVar2.zzb();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkd)).booleanValue()) {
                    try {
                        str = jSONObject.getJSONObject("extras").getBoolean("accept_3p_cookie") ? "1" : "0";
                    } catch (JSONException e2) {
                        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Error retrieving JSONObject from the requestJson, ", e2);
                        str = "na";
                    }
                } else {
                    str = "na";
                }
                mapZzb.put("tpc", str);
                zzbvq zzbvqVar2 = zzbkVar.zzd;
                if (zzbvqVar2 != null) {
                    this.zza.zzf(zzbvqVar2.zza);
                }
                this.zzb.zzg(this.zza.zzb());
            } catch (JSONException unused) {
                zzdsd zzdsdVar3 = this.zza;
                zzdsdVar3.zzb().put(TextureRenderKeys.KEY_IS_ACTION, "sgf");
                zzdsdVar3.zzb().put("sgf_reason", "request_invalid");
                this.zzb.zzg(zzdsdVar3.zzb());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdep
    public final void zzf(@Nullable String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhg)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhN)).booleanValue()) {
                this.zza.zzb().put("sgw", String.valueOf(this.zzc));
            }
            zzdsd zzdsdVar = this.zza;
            zzdsdVar.zzb().put(TextureRenderKeys.KEY_IS_ACTION, "sgf");
            zzdsdVar.zzd("sgf_reason", str);
            this.zzb.zzg(zzdsdVar.zzb());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcxm
    public final void zzu() {
        zzdsd zzdsdVar = this.zza;
        zzdsdVar.zzb().put(TextureRenderKeys.KEY_IS_ACTION, "loaded");
        zzd(zzdsdVar.zza(), zzdrs.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmZ)).booleanValue()) {
            zzdsdVar.zzb().put("mafe", true != l.W("MUTE_AUDIO") ? "0" : "1");
        }
        this.zzb.zzg(zzdsdVar.zzb());
    }
}
