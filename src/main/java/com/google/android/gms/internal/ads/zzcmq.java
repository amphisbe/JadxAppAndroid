package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcmq {
    zzbup zza;
    zzbup zzb;
    private final Context zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;
    private final zzedi zze;
    private final zzdpo zzf;
    private final zzgdy zzg;
    private final Executor zzh;
    private final ScheduledExecutorService zzi;

    public zzcmq(Context context, com.google.android.gms.ads.internal.util.zzg zzgVar, zzedi zzediVar, zzdpo zzdpoVar, zzgdy zzgdyVar, zzgdy zzgdyVar2, ScheduledExecutorService scheduledExecutorService) {
        this.zzc = context;
        this.zzd = zzgVar;
        this.zze = zzediVar;
        this.zzf = zzdpoVar;
        this.zzg = zzgdyVar;
        this.zzh = zzgdyVar2;
        this.zzi = scheduledExecutorService;
    }

    public static /* synthetic */ j6.c zzb(zzcmq zzcmqVar, final Uri.Builder builder, String str, InputEvent inputEvent, Integer num) {
        if (num.intValue() != 1) {
            builder.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkG), "10");
            return zzgdn.zzh(builder.toString());
        }
        Uri.Builder builderBuildUpon = builder.build().buildUpon();
        builderBuildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkH), "1");
        builderBuildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkG), "12");
        if (str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkI))) {
            builderBuildUpon.authority((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkJ));
        }
        return (zzgde) zzgdn.zzn(zzgde.zzw(zzcmqVar.zze.zzb(builderBuildUpon.build(), inputEvent)), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzcmm
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                String str2 = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkG);
                Uri.Builder builder2 = builder;
                builder2.appendQueryParameter(str2, "12");
                return zzgdn.zzh(builder2.toString());
            }
        }, zzcmqVar.zzh);
    }

    public static /* synthetic */ j6.c zzc(final zzcmq zzcmqVar, String str, final Throwable th) {
        zzcmqVar.zzg.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmj
            @Override // java.lang.Runnable
            public final void run() {
                zzcmq.zzg(this.zza, th);
            }
        });
        return zzgdn.zzh(str);
    }

    public static /* synthetic */ j6.c zzd(final zzcmq zzcmqVar, Uri.Builder builder, final Throwable th) {
        zzcmqVar.zzg.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmi
            @Override // java.lang.Runnable
            public final void run() {
                zzcmq.zzh(this.zza, th);
            }
        });
        builder.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkG), PerfUtils.EXCEPTION_DESC_ID);
        return zzgdn.zzh(builder.toString());
    }

    public static /* synthetic */ void zzg(zzcmq zzcmqVar, Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkL)).booleanValue()) {
            zzbup zzbupVarZzc = zzbun.zzc(zzcmqVar.zzc);
            zzcmqVar.zzb = zzbupVarZzc;
            zzbupVarZzc.zzh(th, "AttributionReporting.getUpdatedUrlAndRegisterSource");
        } else {
            zzbup zzbupVarZza = zzbun.zza(zzcmqVar.zzc);
            zzcmqVar.zza = zzbupVarZza;
            zzbupVarZza.zzh(th, "AttributionReportingSampled.getUpdatedUrlAndRegisterSource");
        }
    }

    public static /* synthetic */ void zzh(zzcmq zzcmqVar, Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkL)).booleanValue()) {
            zzbup zzbupVarZzc = zzbun.zzc(zzcmqVar.zzc);
            zzcmqVar.zzb = zzbupVarZzc;
            zzbupVarZzc.zzh(th, "AttributionReporting");
        } else {
            zzbup zzbupVarZza = zzbun.zza(zzcmqVar.zzc);
            zzcmqVar.zza = zzbupVarZza;
            zzbupVarZza.zzh(th, "AttributionReportingSampled");
        }
    }

    public static boolean zzj(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkE));
    }

    private final j6.c zzk(final String str, @Nullable final InputEvent inputEvent, Random random) {
        try {
            if (!str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkE)) || this.zzd.zzN()) {
                return zzgdn.zzh(str);
            }
            final Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkF), String.valueOf(random.nextInt(Integer.MAX_VALUE)));
            if (inputEvent != null) {
                return (zzgde) zzgdn.zzf((zzgde) zzgdn.zzn(zzgde.zzw(this.zze.zza()), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzcmk
                    @Override // com.google.android.gms.internal.ads.zzgcu
                    public final j6.c zza(Object obj) {
                        return zzcmq.zzb(this.zza, builderBuildUpon, str, inputEvent, (Integer) obj);
                    }
                }, this.zzh), Throwable.class, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzcml
                    @Override // com.google.android.gms.internal.ads.zzgcu
                    public final j6.c zza(Object obj) {
                        return zzcmq.zzd(this.zza, builderBuildUpon, (Throwable) obj);
                    }
                }, this.zzg);
            }
            builderBuildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkG), "11");
            return zzgdn.zzh(builderBuildUpon.toString());
        } catch (Exception e2) {
            return zzgdn.zzg(e2);
        }
    }

    public final j6.c zze(final String str, Random random) {
        return TextUtils.isEmpty(str) ? zzgdn.zzh(str) : zzgdn.zzf(zzk(str, this.zzf.zza(), random), Throwable.class, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzcmh
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzcmq.zzc(this.zza, str, (Throwable) obj);
            }
        }, this.zzg);
    }

    public final void zzi(String str, zzfjy zzfjyVar, Random random, @Nullable com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzgdn.zzr(zzgdn.zzo(zzk(str, this.zzf.zza(), random), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkK)).intValue(), TimeUnit.MILLISECONDS, this.zzi), new zzcmp(this, zzfjyVar, str, zzvVar), this.zzg);
    }
}
