package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzarv;
import com.google.android.gms.internal.ads.zzarx;
import com.google.android.gms.internal.ads.zzavi;
import com.google.android.gms.internal.ads.zzavm;
import com.google.android.gms.internal.ads.zzavp;
import com.google.android.gms.internal.ads.zzavr;
import com.google.android.gms.internal.ads.zzavt;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzfoi;
import com.google.android.gms.internal.ads.zzfpi;
import com.google.android.gms.internal.ads.zzfqc;
import com.google.android.gms.internal.ads.zzgdn;
import com.ss.ttvideoengine.DataLoaderHelper;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk implements Runnable, zzavp {
    private static final long zzc = System.currentTimeMillis();
    protected boolean zza;
    private final boolean zzg;
    private final boolean zzh;
    private final Executor zzi;
    private final zzfoi zzj;
    private Context zzk;
    private final Context zzl;
    private VersionInfoParcel zzm;
    private final VersionInfoParcel zzn;
    private final boolean zzo;
    private int zzp;
    private final List zzd = new Vector();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    final CountDownLatch zzb = new CountDownLatch(1);

    public zzk(Context context, VersionInfoParcel versionInfoParcel) {
        this.zzk = context;
        this.zzl = context;
        this.zzm = versionInfoParcel;
        this.zzn = versionInfoParcel;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.zzi = executorServiceNewCachedThreadPool;
        boolean zBooleanValue = ((Boolean) zzbd.zzc().zzb(zzbde.zzcH)).booleanValue();
        this.zzo = zBooleanValue;
        this.zzj = zzfoi.zza(context, executorServiceNewCachedThreadPool, zBooleanValue);
        this.zzg = ((Boolean) zzbd.zzc().zzb(zzbde.zzcE)).booleanValue();
        this.zzh = ((Boolean) zzbd.zzc().zzb(zzbde.zzcI)).booleanValue();
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcG)).booleanValue()) {
            this.zzp = 2;
        } else {
            this.zzp = 1;
        }
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzdK)).booleanValue()) {
            this.zza = zzi();
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzdE)).booleanValue()) {
            zzcaf.zza.execute(this);
            return;
        }
        zzbb.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzz()) {
            zzcaf.zza.execute(this);
        } else {
            run();
        }
    }

    public static /* synthetic */ void zzc(zzk zzkVar, boolean z3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            zzu(zzkVar.zzl, zzkVar.zzn, z3, zzkVar.zzo).zzp();
        } catch (NullPointerException e2) {
            zzkVar.zzj.zzc(DataLoaderHelper.DATALOADER_KEY_INT_DISABLE_RECENT_CACHE, System.currentTimeMillis() - jCurrentTimeMillis, e2);
        }
    }

    @Nullable
    private final zzavp zzq() {
        return zzm() == 2 ? (zzavp) this.zzf.get() : (zzavp) this.zze.get();
    }

    private final void zzr() {
        List<Object[]> list = this.zzd;
        zzavp zzavpVarZzq = zzq();
        if (list.isEmpty() || zzavpVarZzq == null) {
            return;
        }
        for (Object[] objArr : list) {
            int length = objArr.length;
            if (length == 1) {
                zzavpVarZzq.zzk((MotionEvent) objArr[0]);
            } else if (length == 3) {
                zzavpVarZzq.zzl(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        list.clear();
    }

    private final void zzs(boolean z3) {
        String str = this.zzm.afmaVersion;
        Context contextZzt = zzt(this.zzk);
        zzarv zzarvVarZza = zzarx.zza();
        zzarvVarZza.zza(z3);
        zzarvVarZza.zzb(str);
        this.zze.set(zzavt.zzt(contextZzt, new zzavr((zzarx) zzarvVarZza.zzbr())));
    }

    private static final Context zzt(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    private static final zzavm zzu(Context context, VersionInfoParcel versionInfoParcel, boolean z3, boolean z7) {
        zzarv zzarvVarZza = zzarx.zza();
        zzarvVarZza.zza(z3);
        zzarvVarZza.zzb(versionInfoParcel.afmaVersion);
        return zzavm.zza(zzt(context), (zzarx) zzarvVarZza.zzbr(), z7);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzdK)).booleanValue()) {
                this.zza = zzi();
            }
            boolean z3 = this.zzm.isClientJar;
            final boolean z7 = false;
            if (!((Boolean) zzbd.zzc().zzb(zzbde.zzbj)).booleanValue() && z3) {
                z7 = true;
            }
            if (zzm() == 1) {
                zzs(z7);
                if (this.zzp == 2) {
                    this.zzi.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.zzi
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzk.zzc(this.zza, z7);
                        }
                    });
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    zzavm zzavmVarZzu = zzu(this.zzk, this.zzm, z7, this.zzo);
                    this.zzf.set(zzavmVarZzu);
                    if (this.zzh && !zzavmVarZzu.zzr()) {
                        this.zzp = 1;
                        zzs(z7);
                    }
                } catch (NullPointerException e2) {
                    this.zzp = 1;
                    zzs(z7);
                    this.zzj.zzc(DataLoaderHelper.DATALOADER_KEY_INT_ENABLE_MISS_REASON, System.currentTimeMillis() - jCurrentTimeMillis, e2);
                }
            }
            this.zzb.countDown();
            this.zzk = null;
            this.zzm = null;
        } catch (Throwable th) {
            this.zzb.countDown();
            this.zzk = null;
            this.zzm = null;
            throw th;
        }
    }

    public final String zzb(Context context, byte[] bArr) {
        zzavp zzavpVarZzq;
        if (!zzj() || (zzavpVarZzq = zzq()) == null) {
            return "";
        }
        zzr();
        return zzavpVarZzq.zzf(zzt(context));
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zzd(Context context, String str, View view) {
        return zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zze(Context context, String str, View view, Activity activity) {
        if (!zzj()) {
            return "";
        }
        zzavp zzavpVarZzq = zzq();
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzld)).booleanValue()) {
            zzv.zzr();
            com.google.android.gms.ads.internal.util.zzs.zzK(view, 4, null);
        }
        if (zzavpVarZzq == null) {
            return "";
        }
        zzr();
        return zzavpVarZzq.zze(zzt(context), str, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zzf(Context context) {
        return zzb(context, null);
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zzg(final Context context) {
        try {
            return (String) zzgdn.zzj(new Callable() { // from class: com.google.android.gms.ads.internal.zzh
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzb(context, null);
                }
            }, this.zzi).get(((Integer) zzbd.zzc().zzb(zzbde.zzcY)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            return zzavi.zza(context, this.zzn.afmaVersion, zzc, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final String zzh(Context context, View view, Activity activity) {
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzlc)).booleanValue()) {
            zzavp zzavpVarZzq = zzq();
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzld)).booleanValue()) {
                zzv.zzr();
                com.google.android.gms.ads.internal.util.zzs.zzK(view, 2, null);
            }
            return zzavpVarZzq != null ? zzavpVarZzq.zzh(context, view, activity) : "";
        }
        if (!zzj()) {
            return "";
        }
        zzavp zzavpVarZzq2 = zzq();
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzld)).booleanValue()) {
            zzv.zzr();
            com.google.android.gms.ads.internal.util.zzs.zzK(view, 2, null);
        }
        return zzavpVarZzq2 != null ? zzavpVarZzq2.zzh(context, view, activity) : "";
    }

    public final boolean zzi() {
        Context context = this.zzk;
        zzj zzjVar = new zzj(this);
        zzfoi zzfoiVar = this.zzj;
        return new zzfqc(this.zzk, zzfpi.zzb(context, zzfoiVar), zzjVar, ((Boolean) zzbd.zzc().zzb(zzbde.zzcF)).booleanValue()).zzd(1);
    }

    public final boolean zzj() {
        try {
            this.zzb.await();
            return true;
        } catch (InterruptedException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Interrupted during GADSignals creation.", e2);
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final void zzk(MotionEvent motionEvent) {
        zzavp zzavpVarZzq = zzq();
        if (zzavpVarZzq == null) {
            this.zzd.add(new Object[]{motionEvent});
        } else {
            zzr();
            zzavpVarZzq.zzk(motionEvent);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final void zzl(int i7, int i9, int i10) {
        zzavp zzavpVarZzq = zzq();
        if (zzavpVarZzq == null) {
            this.zzd.add(new Object[]{Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10)});
        } else {
            zzr();
            zzavpVarZzq.zzl(i7, i9, i10);
        }
    }

    public final int zzm() {
        if (!this.zzg || this.zza) {
            return this.zzp;
        }
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzavp zzavpVarZzq;
        zzavp zzavpVarZzq2;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzde)).booleanValue()) {
            if (this.zzb.getCount() != 0 || (zzavpVarZzq2 = zzq()) == null) {
                return;
            }
            zzavpVarZzq2.zzn(stackTraceElementArr);
            return;
        }
        if (!zzj() || (zzavpVarZzq = zzq()) == null) {
            return;
        }
        zzavpVarZzq.zzn(stackTraceElementArr);
    }

    @Override // com.google.android.gms.internal.ads.zzavp
    public final void zzo(View view) {
        zzavp zzavpVarZzq = zzq();
        if (zzavpVarZzq != null) {
            zzavpVarZzq.zzo(view);
        }
    }

    public final int zzp() {
        return this.zzp;
    }
}
