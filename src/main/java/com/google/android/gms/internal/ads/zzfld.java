package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfld {
    protected final ClientApi zza;
    protected final Context zzb;
    protected final int zzc;
    protected final zzbpq zzd;
    protected com.google.android.gms.ads.internal.client.zzfv zze;
    protected AtomicBoolean zzf;

    @Nullable
    protected com.google.android.gms.ads.internal.client.zzch zzg;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzce zzh;
    private final Queue zzi;
    private final zzfkg zzj;
    private final String zzk;
    private AtomicBoolean zzl;
    private final ScheduledExecutorService zzm;
    private AtomicBoolean zzn;
    private AtomicBoolean zzo;
    private zzfkl zzp;
    private final Clock zzq;
    private final zzfkt zzr;

    public zzfld(ClientApi clientApi, Context context, int i7, zzbpq zzbpqVar, @NonNull com.google.android.gms.ads.internal.client.zzfv zzfvVar, @Nullable com.google.android.gms.ads.internal.client.zzce zzceVar, @NonNull ScheduledExecutorService scheduledExecutorService, zzfkg zzfkgVar, Clock clock) {
        this(DevicePublicKeyStringDef.NONE, clientApi, context, i7, zzbpqVar, zzfvVar, scheduledExecutorService, zzfkgVar, clock);
        this.zzh = zzceVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzD() {
        return true != DevicePublicKeyStringDef.NONE.equals(this.zzk) ? "2" : "1";
    }

    private final synchronized void zzE(Object obj) {
        try {
            Clock clock = this.zzq;
            zzfku zzfkuVar = new zzfku(obj, clock);
            this.zzi.add(zzfkuVar);
            com.google.android.gms.ads.internal.client.zzea zzeaVarZza = zza(obj);
            long jCurrentTimeMillis = clock.currentTimeMillis();
            if (this.zzn.get()) {
                com.google.android.gms.ads.internal.util.zzs.zza.post(new zzfky(this, zzeaVarZza));
            }
            ScheduledExecutorService scheduledExecutorService = this.zzm;
            scheduledExecutorService.execute(new zzfkz(this, jCurrentTimeMillis, zzeaVarZza));
            scheduledExecutorService.schedule(new zzfkx(this), zzfkuVar.zza(), TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzF(Throwable th) {
        try {
            this.zzl.set(false);
            if ((th instanceof zzfka) && ((zzfka) th).zza() == 0) {
                throw null;
            }
            zzN(true);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzG(Object obj) {
        try {
            this.zzl.set(false);
            if (obj != null) {
                this.zzj.zzc();
                this.zzo.set(true);
                zzE(obj);
            }
            zzN(obj == null);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0028 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void zzH(@androidx.annotation.Nullable com.google.android.gms.ads.internal.client.zzea r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.ads.internal.client.zzce r0 = r2.zzh     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto L14
            com.google.android.gms.ads.internal.client.zzfv r1 = r2.zze     // Catch: java.lang.Throwable -> Lb android.os.RemoteException -> Ld
            r0.zze(r1)     // Catch: java.lang.Throwable -> Lb android.os.RemoteException -> Ld
            goto L14
        Lb:
            r3 = move-exception
            goto L2a
        Ld:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza     // Catch: java.lang.Throwable -> Lb
            java.lang.String r0 = "Failed to call onAdsAvailable"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch: java.lang.Throwable -> Lb
        L14:
            com.google.android.gms.ads.internal.client.zzch r0 = r2.zzg     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto L28
            java.lang.String r1 = r2.zzk     // Catch: java.lang.Throwable -> Lb android.os.RemoteException -> L1f
            r0.zzf(r1, r3)     // Catch: java.lang.Throwable -> Lb android.os.RemoteException -> L1f
            monitor-exit(r2)
            return
        L1f:
            int r3 = com.google.android.gms.ads.internal.util.zze.zza     // Catch: java.lang.Throwable -> Lb
            java.lang.String r3 = "Failed to call onAdPreloaded"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r3)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r2)
            return
        L28:
            monitor-exit(r2)
            return
        L2a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfld.zzH(com.google.android.gms.ads.internal.client.zzea):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0028 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void zzI() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.ads.internal.client.zzce r0 = r2.zzh     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto L14
            com.google.android.gms.ads.internal.client.zzfv r1 = r2.zze     // Catch: java.lang.Throwable -> Lb android.os.RemoteException -> Ld
            r0.zzf(r1)     // Catch: java.lang.Throwable -> Lb android.os.RemoteException -> Ld
            goto L14
        Lb:
            r0 = move-exception
            goto L2a
        Ld:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza     // Catch: java.lang.Throwable -> Lb
            java.lang.String r0 = "Failed to call onAdsExhausted"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch: java.lang.Throwable -> Lb
        L14:
            com.google.android.gms.ads.internal.client.zzch r0 = r2.zzg     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto L28
            java.lang.String r1 = r2.zzk     // Catch: java.lang.Throwable -> Lb android.os.RemoteException -> L1f
            r0.zzg(r1)     // Catch: java.lang.Throwable -> Lb android.os.RemoteException -> L1f
            monitor-exit(r2)
            return
        L1f:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza     // Catch: java.lang.Throwable -> Lb
            java.lang.String r0 = "Failed to call onAdsExhausted"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r2)
            return
        L28:
            monitor-exit(r2)
            return
        L2a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfld.zzI():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzJ(com.google.android.gms.ads.internal.client.zze zzeVar) {
        com.google.android.gms.ads.internal.client.zzch zzchVar = this.zzg;
        if (zzchVar != null) {
            try {
                zzchVar.zze(this.zzk, zzeVar);
            } catch (RemoteException unused) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call onAdFailedToPreload");
            }
        }
    }

    private final synchronized void zzK() {
        try {
            if (this.zzo.get() && this.zzi.isEmpty()) {
                this.zzo.set(false);
                if (this.zzn.get()) {
                    com.google.android.gms.ads.internal.util.zzs.zza.post(new zzflb(this));
                }
                this.zzm.execute(new zzflc(this));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzL(com.google.android.gms.ads.internal.client.zze zzeVar) {
        try {
            if (this.zzn.get()) {
                com.google.android.gms.ads.internal.util.zzs.zza.post(new zzfla(this, zzeVar));
            }
            this.zzl.set(false);
            int i7 = zzeVar.zza;
            if (i7 != 1 && i7 != 8 && i7 != 10 && i7 != 11) {
                zzN(true);
                return;
            }
            com.google.android.gms.ads.internal.client.zzfv zzfvVar = this.zze;
            String str = "Preloading " + zzfvVar.zzb + ", for adUnitId:" + zzfvVar.zza + ", Ad load failed. Stop preloading due to non-retriable error:";
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(str);
            this.zzf.set(false);
            zzfkr zzfkrVar = new zzfkr(this.zze.zza, zze());
            zzfkrVar.zzb(this.zzk);
            this.zzp.zzk(this.zzq.currentTimeMillis(), new zzfkt(zzfkrVar, null), zzeVar, this.zze.zzd, zzd(), zzD());
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzM() {
        Iterator it = this.zzi.iterator();
        while (it.hasNext()) {
            if (((zzfku) it.next()).zzd()) {
                it.remove();
            }
        }
    }

    private final synchronized void zzN(boolean z3) {
        try {
            zzfkg zzfkgVar = this.zzj;
            if (zzfkgVar.zze()) {
                return;
            }
            if (z3) {
                zzfkgVar.zzb();
            }
            this.zzm.schedule(new zzfkx(this), zzfkgVar.zza(), TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static final String zzO(@Nullable com.google.android.gms.ads.internal.client.zzea zzeaVar) {
        if (zzeaVar instanceof zzcvr) {
            return ((zzcvr) zzeaVar).zzl();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ double zzc(zzfld zzfldVar, com.google.android.gms.ads.internal.client.zzea zzeaVar) {
        if (zzeaVar instanceof zzcvr) {
            return ((zzcvr) zzeaVar).zzc();
        }
        return 0.0d;
    }

    public final void zzA() {
        this.zzf.set(false);
        this.zzn.set(false);
    }

    public final void zzB(int i7) {
        Preconditions.checkArgument(i7 > 0);
        AdFormat adFormat = AdFormat.getAdFormat(this.zze.zzb);
        int i9 = this.zze.zzd;
        synchronized (this) {
            try {
                com.google.android.gms.ads.internal.client.zzfv zzfvVar = this.zze;
                this.zze = new com.google.android.gms.ads.internal.client.zzfv(zzfvVar.zza, zzfvVar.zzb, zzfvVar.zzc, i7 > 0 ? i7 : zzfvVar.zzd);
                Queue queue = this.zzi;
                if (queue.size() > i7) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzv)).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        for (int i10 = 0; i10 < i7; i10++) {
                            zzfku zzfkuVar = (zzfku) queue.poll();
                            if (zzfkuVar != null) {
                                arrayList.add(zzfkuVar);
                            }
                        }
                        queue.clear();
                        queue.addAll(arrayList);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzfkl zzfklVar = this.zzp;
        if (zzfklVar == null || adFormat == null) {
            return;
        }
        zzfklVar.zza(i9, i7, this.zzq.currentTimeMillis(), new zzfkt(new zzfkr(this.zze.zza, adFormat), null));
    }

    public final synchronized boolean zzC() {
        zzM();
        return !this.zzi.isEmpty();
    }

    @Nullable
    public abstract com.google.android.gms.ads.internal.client.zzea zza(Object obj);

    public abstract j6.c zzb(Context context);

    public final synchronized int zzd() {
        return this.zzi.size();
    }

    @Nullable
    public final AdFormat zze() {
        return AdFormat.getAdFormat(this.zze.zzb);
    }

    public final synchronized zzfld zzh() {
        this.zzm.submit(new zzfkx(this));
        return this;
    }

    @Nullable
    public final synchronized Object zzj() {
        zzfku zzfkuVar = (zzfku) this.zzi.peek();
        if (zzfkuVar == null) {
            return null;
        }
        return zzfkuVar.zzc();
    }

    @Nullable
    public final synchronized Object zzk() {
        try {
            this.zzj.zzc();
            Queue queue = this.zzi;
            zzfku zzfkuVar = (zzfku) queue.poll();
            this.zzo.set(zzfkuVar != null);
            if (zzfkuVar == null) {
                zzfkuVar = null;
            } else if (!queue.isEmpty()) {
                zzfku zzfkuVar2 = (zzfku) queue.peek();
                AdFormat adFormat = AdFormat.getAdFormat(this.zze.zzb);
                String strZzO = zzO(zza(zzfkuVar.zzc()));
                if (zzfkuVar2 != null && adFormat != null && strZzO != null && zzfkuVar2.zzb() < zzfkuVar.zzb()) {
                    this.zzp.zzn(this.zzq.currentTimeMillis(), this.zze.zzd, zzd(), strZzO, this.zzr, zzD());
                }
            }
            zzw();
            if (zzfkuVar == null) {
                return null;
            }
            return zzfkuVar.zzc();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String zzn() {
        return this.zzk;
    }

    @Nullable
    public final synchronized String zzo() {
        Object objZzj;
        objZzj = zzj();
        return zzO(objZzj == null ? null : zza(objZzj));
    }

    public final void zzv() {
        this.zzi.clear();
    }

    public final synchronized void zzw() {
        j6.c cVarZzb;
        try {
            zzM();
            zzK();
            if (!this.zzl.get() && this.zzf.get() && this.zzi.size() < this.zze.zzd) {
                this.zzl.set(true);
                Activity activityZza = com.google.android.gms.ads.internal.zzv.zzb().zza();
                if (activityZza == null) {
                    String strValueOf = String.valueOf(this.zze.zza);
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Empty activity context at preloading: ".concat(strValueOf));
                    cVarZzb = zzb(this.zzb);
                } else {
                    cVarZzb = zzb(activityZza);
                }
                zzgdn.zzr(cVarZzb, new zzfkv(this), this.zzm);
            }
        } finally {
        }
    }

    public final synchronized void zzx(int i7) {
        Preconditions.checkArgument(i7 >= 5);
        this.zzj.zzd(i7);
    }

    public final synchronized void zzy() {
        this.zzf.set(true);
        this.zzn.set(true);
        this.zzm.submit(new zzfkx(this));
    }

    public final void zzz(zzfkl zzfklVar) {
        this.zzp = zzfklVar;
    }

    public zzfld(String str, ClientApi clientApi, Context context, int i7, zzbpq zzbpqVar, @NonNull com.google.android.gms.ads.internal.client.zzfv zzfvVar, @Nullable com.google.android.gms.ads.internal.client.zzch zzchVar, @NonNull ScheduledExecutorService scheduledExecutorService, zzfkg zzfkgVar, Clock clock) {
        this(str, clientApi, context, i7, zzbpqVar, zzfvVar, scheduledExecutorService, zzfkgVar, clock);
        this.zzg = zzchVar;
    }

    private zzfld(String str, ClientApi clientApi, Context context, int i7, zzbpq zzbpqVar, @NonNull com.google.android.gms.ads.internal.client.zzfv zzfvVar, @NonNull ScheduledExecutorService scheduledExecutorService, zzfkg zzfkgVar, Clock clock) {
        this.zzk = str;
        this.zza = clientApi;
        this.zzb = context;
        this.zzc = i7;
        this.zzd = zzbpqVar;
        this.zze = zzfvVar;
        this.zzi = new PriorityQueue(Math.max(1, zzfvVar.zzd), new zzfkw(this));
        this.zzf = new AtomicBoolean(true);
        this.zzl = new AtomicBoolean(false);
        this.zzm = scheduledExecutorService;
        this.zzj = zzfkgVar;
        this.zzn = new AtomicBoolean(true);
        this.zzo = new AtomicBoolean(false);
        this.zzq = clock;
        zzfkr zzfkrVar = new zzfkr(zzfvVar.zza, AdFormat.getAdFormat(this.zze.zzb));
        zzfkrVar.zzb(str);
        this.zzr = new zzfkt(zzfkrVar, null);
    }
}
