package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdwg {

    @Nullable
    private NativeAdOptions zzb;

    @Nullable
    private VideoOptions zzc;
    private AdSize zzd = AdSize.BANNER;
    private String zze = "";
    private String zzf = "";
    private boolean zzg = false;
    private AdRequest zza = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, AbstractC3879d.h("request_origin", "inspector_ooct")).build();

    public final AdRequest zza() {
        return this.zza;
    }

    public final AdSize zzb() {
        return this.zzd;
    }

    @Nullable
    public final VideoOptions zzc() {
        return this.zzc;
    }

    @Nullable
    public final NativeAdOptions zzd() {
        return this.zzb;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzf;
    }

    public final void zzg(AdRequest adRequest) {
        this.zza = adRequest;
    }

    public final void zzh(AdSize adSize) {
        this.zzd = adSize;
    }

    public final void zzi(String str) {
        this.zze = str;
    }

    public final void zzj(String str) {
        this.zzf = str;
    }

    public final void zzk(boolean z3) {
        this.zzg = z3;
    }

    public final void zzl(NativeAdOptions nativeAdOptions) {
        this.zzb = nativeAdOptions;
    }

    public final void zzm(VideoOptions videoOptions) {
        this.zzc = videoOptions;
    }

    public final boolean zzn() {
        return this.zzg;
    }
}
