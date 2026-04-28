package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public final class zzavm implements zzavp {

    @Nullable
    private static zzavm zzb;
    private final Context zzc;
    private final zzfpv zzd;
    private final zzfqc zze;
    private final zzfqe zzf;
    private final zzawr zzg;
    private final zzfoi zzh;
    private final Executor zzi;
    private final zzfqb zzj;
    private final zzaxg zzl;

    @Nullable
    private final zzawy zzm;

    @Nullable
    private final zzawp zzn;
    private volatile boolean zzp;
    private volatile boolean zzq;
    private final int zzr;
    volatile long zza = 0;
    private final Object zzo = new Object();
    private final CountDownLatch zzk = new CountDownLatch(1);

    public zzavm(@NonNull Context context, @NonNull zzfoi zzfoiVar, @NonNull zzfpv zzfpvVar, @NonNull zzfqc zzfqcVar, @NonNull zzfqe zzfqeVar, @NonNull zzawr zzawrVar, @NonNull Executor executor, @NonNull zzfod zzfodVar, int i7, @Nullable zzaxg zzaxgVar, @Nullable zzawy zzawyVar, @Nullable zzawp zzawpVar) {
        this.zzq = false;
        this.zzc = context;
        this.zzh = zzfoiVar;
        this.zzd = zzfpvVar;
        this.zze = zzfqcVar;
        this.zzf = zzfqeVar;
        this.zzg = zzawrVar;
        this.zzi = executor;
        this.zzr = i7;
        this.zzl = zzaxgVar;
        this.zzm = zzawyVar;
        this.zzn = zzawpVar;
        this.zzq = false;
        this.zzj = new zzavk(this, zzfodVar);
    }

    public static synchronized zzavm zza(@NonNull Context context, @NonNull zzarx zzarxVar, boolean z3) {
        zzfoj zzfojVarZzc;
        zzfojVarZzc = zzfok.zzc();
        zzfojVarZzc.zza(zzarxVar.zzf());
        zzfojVarZzc.zzg(zzarxVar.zzi());
        return zzs(context, Executors.newCachedThreadPool(), zzfojVarZzc.zzh(), z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00fd A[Catch: all -> 0x009e, zzgzw -> 0x00a1, TryCatch #0 {zzgzw -> 0x00a1, blocks: (B:6:0x0021, B:8:0x0033, B:12:0x0039, B:13:0x0045, B:15:0x0053, B:17:0x0061, B:20:0x006e, B:32:0x00a4, B:36:0x00bd, B:42:0x00d6, B:43:0x00e3, B:45:0x00e9, B:47:0x00f1, B:48:0x00f3, B:39:0x00c7, B:40:0x00ce, B:23:0x0075, B:25:0x008b, B:49:0x00fd, B:50:0x010a, B:51:0x0117), top: B:58:0x0021, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* bridge */ /* synthetic */ void zzj(com.google.android.gms.internal.ads.zzavm r12) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzavm.zzj(com.google.android.gms.internal.ads.zzavm):void");
    }

    private static synchronized zzavm zzs(@NonNull Context context, @NonNull Executor executor, zzfok zzfokVar, boolean z3) {
        zzfok zzfokVar2;
        zzawp zzawpVar;
        try {
            if (zzb == null) {
                zzfoi zzfoiVarZza = zzfoi.zza(context, executor, z3);
                zzawa zzawaVarZzc = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdG)).booleanValue() ? zzawa.zzc(context) : null;
                zzaxg zzaxgVarZzd = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdH)).booleanValue() ? zzaxg.zzd(context, executor) : null;
                zzawy zzawyVar = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcV)).booleanValue() ? new zzawy() : null;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdd)).booleanValue()) {
                    zzawpVar = new zzawp();
                    zzfokVar2 = zzfokVar;
                } else {
                    zzfokVar2 = zzfokVar;
                    zzawpVar = null;
                }
                zzfoz zzfozVarZzc = zzfoz.zzc(context, executor, zzfoiVarZza, zzfokVar2);
                zzawq zzawqVar = new zzawq(context);
                zzawr zzawrVar = new zzawr(zzfokVar, zzfozVarZzc, new zzaxe(context, zzawqVar), zzawqVar, zzawaVarZzc, zzaxgVarZzd, zzawyVar, zzawpVar);
                int iZzb = zzfpi.zzb(context, zzfoiVarZza);
                zzfod zzfodVar = new zzfod();
                zzavm zzavmVar = new zzavm(context, zzfoiVarZza, new zzfpv(context, iZzb), new zzfqc(context, iZzb, new zzavj(zzfoiVarZza), ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcF)).booleanValue()), new zzfqe(context, zzawrVar, zzfoiVarZza, zzfodVar, false), zzawrVar, executor, zzfodVar, iZzb, zzaxgVarZzd, zzawyVar, zzawpVar);
                zzb = zzavmVar;
                zzavmVar.zzm();
                zzb.zzp();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb;
    }

    private final void zzt() {
        zzaxg zzaxgVar = this.zzl;
        if (zzaxgVar != null) {
            zzaxgVar.zzh();
        }
    }

    private final zzfpu zzu(int i7) {
        if (zzfpi.zza(this.zzr)) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcD)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzc(1);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zzd(Context context, @Nullable String str, @Nullable View view) {
        return zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zze(Context context, String str, @Nullable View view, @Nullable Activity activity) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcV)).booleanValue()) {
            this.zzm.zzi();
        }
        zzp();
        zzfol zzfolVarZza = this.zzf.zza();
        if (zzfolVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = zzfolVarZza.zza(context, null, str, view, activity);
        this.zzh.zzf(5000, System.currentTimeMillis() - jCurrentTimeMillis, strZza, null);
        return strZza;
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zzf(Context context) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcV)).booleanValue()) {
            this.zzm.zzj();
        }
        zzp();
        zzfol zzfolVarZza = this.zzf.zza();
        if (zzfolVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzc = zzfolVarZza.zzc(context, null);
        this.zzh.zzf(5001, System.currentTimeMillis() - jCurrentTimeMillis, strZzc, null);
        return strZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zzg(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zzh(Context context, @Nullable View view, @Nullable Activity activity) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcV)).booleanValue()) {
            this.zzm.zzk(context, view);
        }
        zzp();
        zzfol zzfolVarZza = this.zzf.zza();
        if (zzfolVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzb = zzfolVarZza.zzb(context, null, view, activity);
        this.zzh.zzf(5002, System.currentTimeMillis() - jCurrentTimeMillis, strZzb, null);
        return strZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final void zzk(@Nullable MotionEvent motionEvent) {
        zzfol zzfolVarZza = this.zzf.zza();
        if (zzfolVarZza != null) {
            try {
                zzfolVarZza.zzd(null, motionEvent);
            } catch (zzfqd e2) {
                this.zzh.zzc(e2.zza(), -1L, e2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final void zzl(int i7, int i9, int i10) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmt)).booleanValue() || (displayMetrics = this.zzc.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f5 = i7;
        float f10 = displayMetrics.density;
        float f11 = i9;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f5 * f10, f11 * f10, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain);
        motionEventObtain.recycle();
        float f12 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f5 * f12, f11 * f12, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain2);
        motionEventObtain2.recycle();
        float f13 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i10, 1, f5 * f13, f11 * f13, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    public final synchronized void zzm() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfpu zzfpuVarZzu = zzu(1);
        if (zzfpuVarZzu == null) {
            this.zzh.zzd(TTVideoEngineInterface.PLAYER_OPTION_VC2_THREAD_PRIORITY_VALUE, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.zzf.zzc(zzfpuVarZzu)) {
            this.zzq = true;
            this.zzk.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzawp zzawpVar = this.zzn;
        if (zzawpVar != null) {
            zzawpVar.zzb(Arrays.asList(stackTraceElementArr));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final void zzo(@Nullable View view) {
        this.zzg.zzd(view);
    }

    public final void zzp() {
        if (this.zzp) {
            return;
        }
        synchronized (this.zzo) {
            try {
                if (!this.zzp) {
                    if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                        return;
                    }
                    zzfpu zzfpuVarZzb = this.zzf.zzb();
                    if ((zzfpuVarZzb == null || zzfpuVarZzb.zzd(3600L)) && zzfpi.zza(this.zzr)) {
                        this.zzi.execute(new zzavl(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean zzr() {
        return this.zzq;
    }
}
