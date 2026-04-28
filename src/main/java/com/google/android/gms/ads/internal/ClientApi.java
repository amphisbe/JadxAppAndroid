package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzbt;
import com.google.android.gms.ads.internal.client.zzbx;
import com.google.android.gms.ads.internal.client.zzck;
import com.google.android.gms.ads.internal.client.zzcq;
import com.google.android.gms.ads.internal.client.zzdb;
import com.google.android.gms.ads.internal.client.zzdw;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzac;
import com.google.android.gms.ads.internal.overlay.zzag;
import com.google.android.gms.ads.internal.overlay.zzai;
import com.google.android.gms.ads.internal.overlay.zzaj;
import com.google.android.gms.ads.internal.overlay.zzw;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbgt;
import com.google.android.gms.internal.ads.zzbgz;
import com.google.android.gms.internal.ads.zzble;
import com.google.android.gms.internal.ads.zzblh;
import com.google.android.gms.internal.ads.zzbpq;
import com.google.android.gms.internal.ads.zzbtj;
import com.google.android.gms.internal.ads.zzbtq;
import com.google.android.gms.internal.ads.zzbwf;
import com.google.android.gms.internal.ads.zzbwv;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzche;
import com.google.android.gms.internal.ads.zzdjn;
import com.google.android.gms.internal.ads.zzdjp;
import com.google.android.gms.internal.ads.zzdtt;
import com.google.android.gms.internal.ads.zzekb;
import com.google.android.gms.internal.ads.zzexa;
import com.google.android.gms.internal.ads.zzeyo;
import com.google.android.gms.internal.ads.zzfaf;
import com.google.android.gms.internal.ads.zzfbt;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ClientApi extends zzcq {
    @KeepForSdk
    public ClientApi() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbt zzb(IObjectWrapper iObjectWrapper, String str, zzbpq zzbpqVar, int i7) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        return new zzekb(zzche.zza(context, zzbpqVar, i7), context, str);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbx zzc(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, zzbpq zzbpqVar, int i7) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzexa zzexaVarZzs = zzche.zza(context, zzbpqVar, i7).zzs();
        zzexaVarZzs.zza(str);
        zzexaVarZzs.zzb(context);
        return zzexaVarZzs.zzc().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbx zzd(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, zzbpq zzbpqVar, int i7) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzeyo zzeyoVarZzt = zzche.zza(context, zzbpqVar, i7).zzt();
        zzeyoVarZzt.zzc(context);
        zzeyoVarZzt.zza(zzrVar);
        zzeyoVarZzt.zzb(str);
        return zzeyoVarZzt.zzd().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbx zze(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, zzbpq zzbpqVar, int i7) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzfaf zzfafVarZzu = zzche.zza(context, zzbpqVar, i7).zzu();
        zzfafVarZzu.zzc(context);
        zzfafVarZzu.zza(zzrVar);
        zzfafVarZzu.zzb(str);
        return zzfafVarZzu.zzd().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbx zzf(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, int i7) {
        return new zzu((Context) ObjectWrapper.unwrap(iObjectWrapper), zzrVar, str, new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, i7, true, false));
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzck zzg(IObjectWrapper iObjectWrapper, zzbpq zzbpqVar, int i7) {
        return zzche.zza((Context) ObjectWrapper.unwrap(iObjectWrapper), zzbpqVar, i7).zzz();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzdb zzh(IObjectWrapper iObjectWrapper, int i7) {
        return zzche.zza((Context) ObjectWrapper.unwrap(iObjectWrapper), null, i7).zzb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzdw zzi(IObjectWrapper iObjectWrapper, zzbpq zzbpqVar, int i7) {
        return zzche.zza((Context) ObjectWrapper.unwrap(iObjectWrapper), zzbpqVar, i7).zzl();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbgt zzj(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        return new zzdjp((FrameLayout) ObjectWrapper.unwrap(iObjectWrapper), (FrameLayout) ObjectWrapper.unwrap(iObjectWrapper2), ModuleDescriptor.MODULE_VERSION);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbgz zzk(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        return new zzdjn((View) ObjectWrapper.unwrap(iObjectWrapper), (HashMap) ObjectWrapper.unwrap(iObjectWrapper2), (HashMap) ObjectWrapper.unwrap(iObjectWrapper3));
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzblh zzl(IObjectWrapper iObjectWrapper, zzbpq zzbpqVar, int i7, zzble zzbleVar) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzdtt zzdttVarZzj = zzche.zza(context, zzbpqVar, i7).zzj();
        zzdttVarZzj.zzb(context);
        zzdttVarZzj.zza(zzbleVar);
        return zzdttVarZzj.zzc().zzd();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbtj zzm(IObjectWrapper iObjectWrapper, zzbpq zzbpqVar, int i7) {
        return zzche.zza((Context) ObjectWrapper.unwrap(iObjectWrapper), zzbpqVar, i7).zzm();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbtq zzn(IObjectWrapper iObjectWrapper) {
        Activity activity = (Activity) ObjectWrapper.unwrap(iObjectWrapper);
        AdOverlayInfoParcel adOverlayInfoParcelZza = AdOverlayInfoParcel.zza(activity.getIntent());
        if (adOverlayInfoParcelZza == null) {
            return new zzw(activity);
        }
        int i7 = adOverlayInfoParcelZza.zzk;
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? new zzw(activity) : new zzag(activity) : new zzac(activity, adOverlayInfoParcelZza) : new zzaj(activity) : new zzai(activity) : new com.google.android.gms.ads.internal.overlay.zzv(activity);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbwf zzo(IObjectWrapper iObjectWrapper, zzbpq zzbpqVar, int i7) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzfbt zzfbtVarZzv = zzche.zza(context, zzbpqVar, i7).zzv();
        zzfbtVarZzv.zzb(context);
        return zzfbtVarZzv.zzc().zzb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbwv zzp(IObjectWrapper iObjectWrapper, String str, zzbpq zzbpqVar, int i7) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzfbt zzfbtVarZzv = zzche.zza(context, zzbpqVar, i7).zzv();
        zzfbtVarZzv.zzb(context);
        zzfbtVarZzv.zza(str);
        return zzfbtVarZzv.zzc().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcr
    public final zzbza zzq(IObjectWrapper iObjectWrapper, zzbpq zzbpqVar, int i7) {
        return zzche.zza((Context) ObjectWrapper.unwrap(iObjectWrapper), zzbpqVar, i7).zzp();
    }
}
