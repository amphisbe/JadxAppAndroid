package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbex;
import com.google.android.gms.internal.ads.zzbyx;
import com.google.android.gms.internal.ads.zzbze;
import com.google.android.gms.internal.ads.zzfhj;
import com.google.android.gms.internal.ads.zzfhu;
import com.google.android.gms.internal.ads.zzgdj;
import j6.c;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzaq implements zzgdj {
    final /* synthetic */ c zza;
    final /* synthetic */ zzbze zzb;
    final /* synthetic */ zzbyx zzc;
    final /* synthetic */ zzfhj zzd;
    final /* synthetic */ zzau zze;

    public zzaq(zzau zzauVar, c cVar, zzbze zzbzeVar, zzbyx zzbyxVar, zzfhj zzfhjVar) {
        this.zza = cVar;
        this.zzb = zzbzeVar;
        this.zzc = zzbyxVar;
        this.zzd = zzfhjVar;
        Objects.requireNonNull(zzauVar);
        this.zze = zzauVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zza(Throwable th) {
        String message = th.getMessage();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzia)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(th, "SignalGeneratorImpl.generateSignals");
        } else {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "SignalGeneratorImpl.generateSignals");
        }
        zzfhu zzfhuVarZzs = zzau.zzs(this.zza, this.zzb);
        if (((Boolean) zzbex.zze.zze()).booleanValue() && zzfhuVarZzs != null) {
            zzfhj zzfhjVar = this.zzd;
            zzfhjVar.zzh(th);
            zzfhjVar.zzg(false);
            zzfhuVarZzs.zza(zzfhjVar);
            zzfhuVarZzs.zzh();
        }
        zzbyx zzbyxVar = this.zzc;
        if (zzbyxVar == null) {
            return;
        }
        try {
            if (!"Unknown format is no longer supported.".equals(message)) {
                message = "Internal error. " + message;
            }
            zzbyxVar.zzb(message);
        } catch (RemoteException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("", e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final /* bridge */ /* synthetic */ void zzb(@Nullable Object obj) {
        zzbk zzbkVar = (zzbk) obj;
        zzfhu zzfhuVarZzs = zzau.zzs(this.zza, this.zzb);
        this.zze.zzG.set(true);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhU)).booleanValue()) {
            try {
                zzbyx zzbyxVar = this.zzc;
                if (zzbyxVar != null) {
                    zzbyxVar.zzb("QueryInfo generation has been disabled.");
                }
            } catch (RemoteException e2) {
                String strConcat = "QueryInfo generation has been disabled.".concat(e2.toString());
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg(strConcat);
            }
            if (!((Boolean) zzbex.zze.zze()).booleanValue() || zzfhuVarZzs == null) {
                return;
            }
            zzfhj zzfhjVar = this.zzd;
            zzfhjVar.zzc("QueryInfo generation has been disabled.");
            zzfhjVar.zzg(false);
            zzfhuVarZzs.zza(zzfhjVar);
            zzfhuVarZzs.zzh();
            return;
        }
        try {
            try {
                if (zzbkVar == null) {
                    zzbyx zzbyxVar2 = this.zzc;
                    if (zzbyxVar2 != null) {
                        zzbyxVar2.zzc(null, null, null);
                    }
                    zzfhj zzfhjVar2 = this.zzd;
                    zzfhjVar2.zzg(true);
                    if (!((Boolean) zzbex.zze.zze()).booleanValue() || zzfhuVarZzs == null) {
                        return;
                    }
                    zzfhuVarZzs.zza(zzfhjVar2);
                    zzfhuVarZzs.zzh();
                    return;
                }
                try {
                    if (TextUtils.isEmpty((!TextUtils.isEmpty(zzbkVar.zzc) ? new JSONObject(zzbkVar.zzc) : new JSONObject(zzbkVar.zzb)).optString("request_id", ""))) {
                        int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("The request ID is empty in request JSON.");
                        zzbyx zzbyxVar3 = this.zzc;
                        if (zzbyxVar3 != null) {
                            zzbyxVar3.zzb("Internal error: request ID is empty in request JSON.");
                        }
                        zzfhj zzfhjVar3 = this.zzd;
                        zzfhjVar3.zzc("Request ID empty");
                        zzfhjVar3.zzg(false);
                        if (!((Boolean) zzbex.zze.zze()).booleanValue() || zzfhuVarZzs == null) {
                            return;
                        }
                        zzfhuVarZzs.zza(zzfhjVar3);
                        zzfhuVarZzs.zzh();
                        return;
                    }
                    Bundle bundle = zzbkVar.zzf;
                    zzau zzauVar = this.zze;
                    if (zzauVar.zzu && bundle != null && bundle.getInt(zzauVar.zzw, -1) == -1) {
                        bundle.putInt(zzauVar.zzw, zzauVar.zzx.get());
                    }
                    if (zzauVar.zzt && bundle != null && TextUtils.isEmpty(bundle.getString(zzauVar.zzv))) {
                        if (TextUtils.isEmpty(zzauVar.zzz)) {
                            zzauVar.zzz = com.google.android.gms.ads.internal.zzv.zzr().zzc(zzauVar.zzg, zzauVar.zzy.afmaVersion);
                        }
                        bundle.putString(zzauVar.zzv, zzauVar.zzz);
                    }
                    zzbyx zzbyxVar4 = this.zzc;
                    if (zzbyxVar4 != null) {
                        if (TextUtils.isEmpty(zzbkVar.zzc)) {
                            zzbyxVar4.zzc(zzbkVar.zza, zzbkVar.zzb, bundle);
                        } else {
                            zzbyxVar4.zzc(zzbkVar.zza, zzbkVar.zzc, bundle);
                        }
                    }
                    this.zzd.zzg(true);
                    if (!((Boolean) zzbex.zze.zze()).booleanValue() || zzfhuVarZzs == null) {
                        return;
                    }
                    zzfhuVarZzs.zza(this.zzd);
                    zzfhuVarZzs.zzh();
                } catch (JSONException e10) {
                    int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to create JSON object from the request string.");
                    zzbyx zzbyxVar5 = this.zzc;
                    if (zzbyxVar5 != null) {
                        zzbyxVar5.zzb("Internal error for request JSON: " + e10.toString());
                    }
                    zzfhj zzfhjVar4 = this.zzd;
                    zzfhjVar4.zzh(e10);
                    zzfhjVar4.zzg(false);
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e10, "SignalGeneratorImpl.generateSignals.onSuccess");
                    if (!((Boolean) zzbex.zze.zze()).booleanValue() || zzfhuVarZzs == null) {
                        return;
                    }
                    zzfhuVarZzs.zza(zzfhjVar4);
                    zzfhuVarZzs.zzh();
                }
            } catch (RemoteException e11) {
                zzfhj zzfhjVar5 = this.zzd;
                zzfhjVar5.zzh(e11);
                zzfhjVar5.zzg(false);
                int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("", e11);
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e11, "SignalGeneratorImpl.generateSignals.onSuccess");
                if (!((Boolean) zzbex.zze.zze()).booleanValue() || zzfhuVarZzs == null) {
                    return;
                }
                zzfhuVarZzs.zza(this.zzd);
                zzfhuVarZzs.zzh();
            }
        } catch (Throwable th) {
            if (((Boolean) zzbex.zze.zze()).booleanValue() && zzfhuVarZzs != null) {
                zzfhuVarZzs.zza(this.zzd);
                zzfhuVarZzs.zzh();
            }
            throw th;
        }
    }
}
