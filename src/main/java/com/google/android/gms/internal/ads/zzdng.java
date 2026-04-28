package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import r.k;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdng extends zzbhi {
    private final Context zza;
    private final zzdit zzb;
    private zzdjt zzc;
    private zzdio zzd;

    public zzdng(Context context, zzdit zzditVar, zzdjt zzdjtVar, zzdio zzdioVar) {
        this.zza = context;
        this.zzb = zzditVar;
        this.zzc = zzdjtVar;
        this.zzd = zzdioVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final com.google.android.gms.ads.internal.client.zzed zze() {
        return this.zzb.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final zzbgm zzf() throws RemoteException {
        try {
            return this.zzd.zzc().zza();
        } catch (NullPointerException e2) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "InternalNativeCustomTemplateAdShim.getMediaContent");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final zzbgp zzg(String str) {
        return (zzbgp) this.zzb.zzh().getOrDefault(str, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final IObjectWrapper zzh() {
        return ObjectWrapper.wrap(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final String zzi() {
        return this.zzb.zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final String zzj(String str) {
        return (String) this.zzb.zzi().getOrDefault(str, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final List zzk() {
        try {
            zzdit zzditVar = this.zzb;
            k kVarZzh = zzditVar.zzh();
            k kVarZzi = zzditVar.zzi();
            String[] strArr = new String[kVarZzh.f36573c + kVarZzi.f36573c];
            int i7 = 0;
            for (int i9 = 0; i9 < kVarZzh.f36573c; i9++) {
                strArr[i7] = (String) kVarZzh.i(i9);
                i7++;
            }
            for (int i10 = 0; i10 < kVarZzi.f36573c; i10++) {
                strArr[i7] = (String) kVarZzi.i(i10);
                i7++;
            }
            return Arrays.asList(strArr);
        } catch (NullPointerException e2) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "InternalNativeCustomTemplateAdShim.getAvailableAssetNames");
            return new ArrayList();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzl() {
        zzdio zzdioVar = this.zzd;
        if (zzdioVar != null) {
            zzdioVar.zzb();
        }
        this.zzd = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzm() {
        try {
            String strZzC = this.zzb.zzC();
            if (Objects.equals(strZzC, "Google")) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Illegal argument specified for omid partner name.");
            } else if (TextUtils.isEmpty(strZzC)) {
                int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Not starting OMID session. OM partner name has not been configured.");
            } else {
                zzdio zzdioVar = this.zzd;
                if (zzdioVar != null) {
                    zzdioVar.zzf(strZzC, false);
                }
            }
        } catch (NullPointerException e2) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzn(String str) {
        zzdio zzdioVar = this.zzd;
        if (zzdioVar != null) {
            zzdioVar.zzG(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzo() {
        zzdio zzdioVar = this.zzd;
        if (zzdioVar != null) {
            zzdioVar.zzK();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzp(IObjectWrapper iObjectWrapper) {
        zzdio zzdioVar;
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(objUnwrap instanceof View) || this.zzb.zzu() == null || (zzdioVar = this.zzd) == null) {
            return;
        }
        zzdioVar.zzL((View) objUnwrap);
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final boolean zzq() {
        zzdio zzdioVar = this.zzd;
        if (zzdioVar != null && !zzdioVar.zzY()) {
            return false;
        }
        zzdit zzditVar = this.zzb;
        return zzditVar.zzr() != null && zzditVar.zzs() == null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final boolean zzr(IObjectWrapper iObjectWrapper) {
        zzdjt zzdjtVar;
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(objUnwrap instanceof ViewGroup) || (zzdjtVar = this.zzc) == null || !zzdjtVar.zzf((ViewGroup) objUnwrap)) {
            return false;
        }
        this.zzb.zzq().zzar(new zzdnf(this, NativeCustomFormatAd.ASSET_NAME_VIDEO));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final boolean zzs(IObjectWrapper iObjectWrapper) {
        zzdjt zzdjtVar;
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(objUnwrap instanceof ViewGroup) || (zzdjtVar = this.zzc) == null || !zzdjtVar.zzg((ViewGroup) objUnwrap)) {
            return false;
        }
        this.zzb.zzs().zzar(new zzdnf(this, NativeCustomFormatAd.ASSET_NAME_VIDEO));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final boolean zzt() {
        zzdit zzditVar = this.zzb;
        zzedh zzedhVarZzu = zzditVar.zzu();
        if (zzedhVarZzu == null) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Trying to start OMID session before creation.");
            return false;
        }
        com.google.android.gms.ads.internal.zzv.zzC().zzk(zzedhVarZzu.zza());
        if (zzditVar.zzr() == null) {
            return true;
        }
        zzditVar.zzr().zzd("onSdkLoaded", new r.e());
        return true;
    }
}
