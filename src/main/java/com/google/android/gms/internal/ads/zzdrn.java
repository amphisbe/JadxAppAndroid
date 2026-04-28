package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.MobileAds;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService;
import com.ss.texturerender.TextureRenderKeys;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import o.AbstractC4089a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdrn implements zzdax, com.google.android.gms.ads.internal.client.zza, zzcws, zzcwc, zzcyo {
    private final Context zzc;
    private final zzfdo zzd;
    private final zzdsj zze;
    private final zzfcn zzf;
    private final zzfca zzg;
    private final zzeca zzh;
    private final String zzi;

    @Nullable
    private Boolean zzk;
    private long zzj = -1;
    final AtomicBoolean zza = new AtomicBoolean(false);
    final AtomicBoolean zzb = new AtomicBoolean(false);
    private final boolean zzl = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgZ)).booleanValue();

    public zzdrn(Context context, zzfdo zzfdoVar, zzdsj zzdsjVar, zzfcn zzfcnVar, zzfca zzfcaVar, zzeca zzecaVar, String str) {
        this.zzc = context;
        this.zzd = zzfdoVar;
        this.zze = zzdsjVar;
        this.zzf = zzfcnVar;
        this.zzg = zzfcaVar;
        this.zzh = zzecaVar;
        this.zzi = str;
    }

    private final zzdsi zzf(String str) {
        zzfcn zzfcnVar = this.zzf;
        zzfcm zzfcmVar = zzfcnVar.zzb;
        zzdsi zzdsiVarZza = this.zze.zza();
        zzdsiVarZza.zzd(zzfcmVar.zzb);
        zzfca zzfcaVar = this.zzg;
        zzdsiVarZza.zzc(zzfcaVar);
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, str);
        zzdsiVarZza.zzb("ad_format", this.zzi.toUpperCase(Locale.ROOT));
        List list = zzfcaVar.zzt;
        if (!list.isEmpty()) {
            zzdsiVarZza.zzb("ancn", (String) list.get(0));
        }
        if (zzfcaVar.zzb()) {
            zzdsiVarZza.zzb("device_connectivity", true != com.google.android.gms.ads.internal.zzv.zzp().zzA(this.zzc) ? "offline" : AbstractC4089a.ONLINE_EXTRAS_KEY);
            zzdsiVarZza.zzb("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis()));
            zzdsiVarZza.zzb("offline_ad", "1");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhg)).booleanValue()) {
            boolean zZzf = com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzf(zzfcnVar);
            zzdsiVarZza.zzb("scar", String.valueOf(zZzf));
            if (zZzf) {
                com.google.android.gms.ads.internal.client.zzm zzmVar = zzfcnVar.zza.zza.zzd;
                zzdsiVarZza.zzb("ragent", zzmVar.zzp);
                zzdsiVarZza.zzb("rtype", com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(zzmVar)));
            }
        }
        return zzdsiVarZza;
    }

    private final void zzg(zzdsi zzdsiVar) {
        if (!this.zzg.zzb()) {
            zzdsiVar.zzj();
            return;
        }
        this.zzh.zzd(new zzecc(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis(), this.zzf.zzb.zzb.zzb, zzdsiVar.zze(), 2));
    }

    private final boolean zzh() {
        int i7 = this.zzg.zzb;
        return i7 == 2 || i7 == 5 || i7 == 6 || i7 == 7;
    }

    private final boolean zzi() {
        String strZzq;
        if (this.zzk == null) {
            synchronized (this) {
                if (this.zzk == null) {
                    String str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzbF);
                    com.google.android.gms.ads.internal.zzv.zzr();
                    try {
                        strZzq = com.google.android.gms.ads.internal.util.zzs.zzq(this.zzc);
                    } catch (RemoteException unused) {
                        strZzq = null;
                    }
                    boolean zMatches = false;
                    if (str != null && strZzq != null) {
                        try {
                            zMatches = Pattern.matches(str, strZzq);
                        } catch (RuntimeException e2) {
                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "CsiActionsListener.isPatternMatched");
                        }
                    }
                    this.zzk = Boolean.valueOf(zMatches);
                }
            }
        }
        return this.zzk.booleanValue();
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        if (this.zzg.zzb()) {
            zzg(zzf(CampaignEx.JSON_NATIVE_VIDEO_CLICK));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwc
    public final void zzc(com.google.android.gms.ads.internal.client.zze zzeVar) {
        com.google.android.gms.ads.internal.client.zze zzeVar2;
        if (this.zzl) {
            zzdsi zzdsiVarZzf = zzf("ifts");
            zzdsiVarZzf.zzb("reason", "adapter");
            int i7 = zzeVar.zza;
            String str = zzeVar.zzb;
            if (zzeVar.zzc.equals(MobileAds.ERROR_DOMAIN) && (zzeVar2 = zzeVar.zzd) != null && !zzeVar2.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                com.google.android.gms.ads.internal.client.zze zzeVar3 = zzeVar.zzd;
                i7 = zzeVar3.zza;
                str = zzeVar3.zzb;
            }
            if (i7 >= 0) {
                zzdsiVarZzf.zzb("arec", String.valueOf(i7));
            }
            String strZza = this.zzd.zza(str);
            if (strZza != null) {
                zzdsiVarZzf.zzb("areec", strZza);
            }
            zzdsiVarZzf.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwc
    public final void zzd() {
        if (this.zzl) {
            zzdsi zzdsiVarZzf = zzf("ifts");
            zzdsiVarZzf.zzb("reason", "blocked");
            zzdsiVarZzf.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdax
    public final void zzdp() {
        if (zzi()) {
            zzf("adapter_shown").zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdax
    public final void zzdq() {
        if (zzi()) {
            zzdsi zzdsiVarZzf = zzf("adapter_impression");
            zzdsiVarZzf.zzb("imp_type", String.valueOf(this.zzg.zze));
            if (this.zzb.get()) {
                zzdsiVarZzf.zzb("po", "1");
                zzdsiVarZzf.zzb("pil", String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - this.zzj));
            } else {
                zzdsiVarZzf.zzb("po", "0");
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznL)).booleanValue() && zzh()) {
                com.google.android.gms.ads.internal.zzv.zzr();
                zzdsiVarZzf.zzb(DownloadService.KEY_FOREGROUND, true != com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc) ? "1" : "0");
                zzdsiVarZzf.zzb("fg_show", true == this.zza.get() ? "1" : "0");
            }
            zzdsiVarZzf.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwc
    public final void zze(zzdgm zzdgmVar) {
        if (this.zzl) {
            zzdsi zzdsiVarZzf = zzf("ifts");
            zzdsiVarZzf.zzb("reason", "exception");
            if (!TextUtils.isEmpty(zzdgmVar.getMessage())) {
                zzdsiVarZzf.zzb("msg", zzdgmVar.getMessage());
            }
            zzdsiVarZzf.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcws
    public final void zzt() {
        if (zzi() || this.zzg.zzb()) {
            zzdsi zzdsiVarZzf = zzf("impression");
            zzdsiVarZzf.zzb("imp_type", String.valueOf(this.zzg.zze));
            if (this.zzj > 0) {
                zzdsiVarZzf.zzb("p_imp_l", String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - this.zzj));
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznL)).booleanValue() && zzh()) {
                com.google.android.gms.ads.internal.zzv.zzr();
                zzdsiVarZzf.zzb(DownloadService.KEY_FOREGROUND, true != com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc) ? "1" : "0");
                zzdsiVarZzf.zzb("fg_show", true == this.zza.get() ? "1" : "0");
            }
            zzg(zzdsiVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcyo
    public final void zzv() {
        if (zzi()) {
            this.zzb.set(true);
            this.zzj = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
            zzdsi zzdsiVarZzf = zzf("presentation");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznL)).booleanValue() && zzh()) {
                AtomicBoolean atomicBoolean = this.zza;
                com.google.android.gms.ads.internal.zzv.zzr();
                atomicBoolean.set(!com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc));
                zzdsiVarZzf.zzb(DownloadService.KEY_FOREGROUND, true != atomicBoolean.get() ? "0" : "1");
            }
            zzdsiVarZzf.zzj();
        }
    }
}
