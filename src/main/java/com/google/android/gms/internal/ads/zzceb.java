package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class zzceb extends zzgc {
    private final Context zza;
    private final zzgj zzb;
    private final String zzc;
    private final int zzd;
    private final boolean zze;
    private InputStream zzf;
    private boolean zzg;
    private Uri zzh;
    private volatile zzbbo zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private long zzn;
    private j6.c zzo;
    private final AtomicLong zzp;
    private final zzcel zzq;

    public zzceb(Context context, zzgj zzgjVar, String str, int i7, zzhj zzhjVar, zzcel zzcelVar) {
        super(false);
        this.zza = context;
        this.zzb = zzgjVar;
        this.zzq = zzcelVar;
        this.zzc = str;
        this.zzd = i7;
        this.zzj = false;
        this.zzk = false;
        this.zzl = false;
        this.zzm = false;
        this.zzn = 0L;
        this.zzp = new AtomicLong(-1L);
        this.zzo = null;
        this.zze = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcc)).booleanValue();
        zzf(zzhjVar);
    }

    private final boolean zzr() {
        if (!this.zze) {
            return false;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeG)).booleanValue() || this.zzl) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeH)).booleanValue() && !this.zzm;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzl
    public final int zza(byte[] bArr, int i7, int i9) throws IOException {
        if (!this.zzg) {
            throw new IOException("Attempt to read closed GcacheDataSource.");
        }
        InputStream inputStream = this.zzf;
        int iZza = inputStream != null ? inputStream.read(bArr, i7, i9) : this.zzb.zza(bArr, i7, i9);
        if (!this.zze || this.zzf != null) {
            zzg(iZza);
        }
        return iZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.StringBuilder] */
    @Override // com.google.android.gms.internal.ads.zzgj
    public final long zzb(zzgo zzgoVar) throws Throwable {
        zzbbl zzbblVarZzb;
        Long l9;
        boolean z3;
        boolean z7;
        long jElapsedRealtime;
        zzbca zzbcaVar;
        String string = "ms";
        if (this.zzg) {
            throw new IOException("Attempt to open an already open GcacheDataSource.");
        }
        ?? r22 = 1;
        this.zzg = true;
        Uri uri = zzgoVar.zza;
        this.zzh = uri;
        ?? sb2 = this.zze;
        if (sb2 == 0) {
            zzj(zzgoVar);
        }
        this.zzi = zzbbo.zza(uri);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeD)).booleanValue()) {
            if (this.zzi != null) {
                this.zzi.zzh = zzgoVar.zze;
                this.zzi.zzi = zzfwg.zzc(this.zzc);
                this.zzi.zzj = this.zzd;
                zzbblVarZzb = com.google.android.gms.ads.internal.zzv.zzc().zzb(this.zzi);
            } else {
                zzbblVarZzb = null;
            }
            if (zzbblVarZzb != null && zzbblVarZzb.zze()) {
                this.zzj = zzbblVarZzb.zzd();
                this.zzl = zzbblVarZzb.zzg();
                this.zzm = zzbblVarZzb.zzf();
                this.zzn = zzbblVarZzb.zza();
                this.zzk = true;
                if (!zzr()) {
                    this.zzf = zzbblVarZzb.zzc();
                    if (this.zze) {
                        zzj(zzgoVar);
                    }
                    return -1L;
                }
            }
        } else if (this.zzi != null) {
            this.zzi.zzh = zzgoVar.zze;
            this.zzi.zzi = zzfwg.zzc(this.zzc);
            this.zzi.zzj = this.zzd;
            if (this.zzi.zzg) {
                l9 = (Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeF);
            } else {
                l9 = (Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeE);
            }
            long jLongValue = l9.longValue();
            long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
            com.google.android.gms.ads.internal.zzv.zzd();
            Future futureZza = zzbbz.zza(this.zza, this.zzi);
            try {
                try {
                    zzbcaVar = (zzbca) futureZza.get(jLongValue, TimeUnit.MILLISECONDS);
                } catch (InterruptedException unused) {
                    z7 = false;
                } catch (ExecutionException | TimeoutException unused2) {
                    z3 = false;
                } catch (Throwable th) {
                    th = th;
                    r22 = 0;
                }
                try {
                    this.zzj = zzbcaVar.zzd();
                    this.zzl = zzbcaVar.zzf();
                    this.zzm = zzbcaVar.zze();
                    this.zzn = zzbcaVar.zza();
                    if (!zzr()) {
                        this.zzf = zzbcaVar.zzc();
                        if (sb2 != 0) {
                            zzj(zzgoVar);
                        }
                        long jElapsedRealtime3 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime2;
                        zzceo.zzab(this.zzq.zza, true, jElapsedRealtime3);
                        this.zzk = true;
                        com.google.android.gms.ads.internal.util.zze.zza("Cache connection took " + jElapsedRealtime3 + "ms");
                        return -1L;
                    }
                    long jElapsedRealtime4 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime2;
                    zzceo.zzab(this.zzq.zza, true, jElapsedRealtime4);
                    this.zzk = true;
                    string = "Cache connection took " + jElapsedRealtime4 + "ms";
                } catch (InterruptedException unused3) {
                    z7 = true;
                    futureZza.cancel(true);
                    Thread.currentThread().interrupt();
                    jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime2;
                    zzceo.zzab(this.zzq.zza, z7, jElapsedRealtime);
                    this.zzk = z7;
                    sb2 = new StringBuilder("Cache connection took ");
                    sb2.append(jElapsedRealtime);
                    sb2.append("ms");
                    string = sb2.toString();
                } catch (ExecutionException | TimeoutException unused4) {
                    z3 = true;
                    futureZza.cancel(true);
                    jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime2;
                    zzceo.zzab(this.zzq.zza, z3, jElapsedRealtime);
                    this.zzk = z3;
                    sb2 = new StringBuilder("Cache connection took ");
                    sb2.append(jElapsedRealtime);
                    sb2.append("ms");
                    string = sb2.toString();
                } catch (Throwable th2) {
                    th = th2;
                    long jElapsedRealtime5 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime2;
                    zzceo.zzab(this.zzq.zza, r22, jElapsedRealtime5);
                    this.zzk = r22;
                    com.google.android.gms.ads.internal.util.zze.zza("Cache connection took " + jElapsedRealtime5 + string);
                    throw th;
                }
                com.google.android.gms.ads.internal.util.zze.zza(string);
            } catch (Throwable th3) {
                th = th3;
                r22 = sb2;
            }
        }
        this.zzk = false;
        if (this.zzi != null) {
            zzgm zzgmVarZza = zzgoVar.zza();
            zzgmVarZza.zzd(Uri.parse(this.zzi.zza));
            zzgoVar = zzgmVarZza.zze();
        }
        return this.zzb.zzb(zzgoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final Uri zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final void zzd() throws IOException {
        if (!this.zzg) {
            throw new IOException("Attempt to close an already closed GcacheDataSource.");
        }
        this.zzg = false;
        this.zzh = null;
        boolean z3 = (this.zze && this.zzf == null) ? false : true;
        InputStream inputStream = this.zzf;
        if (inputStream != null) {
            IOUtils.closeQuietly(inputStream);
            this.zzf = null;
        } else {
            this.zzb.zzd();
        }
        if (z3) {
            zzh();
        }
    }

    public final long zzk() {
        return this.zzn;
    }

    public final long zzl() {
        if (this.zzi != null) {
            AtomicLong atomicLong = this.zzp;
            if (atomicLong.get() != -1) {
                return atomicLong.get();
            }
            synchronized (this) {
                try {
                    if (this.zzo == null) {
                        this.zzo = zzcaf.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzcea
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return Long.valueOf(com.google.android.gms.ads.internal.zzv.zzc().zza(this.zza.zzi));
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.zzo.isDone()) {
                try {
                    this.zzp.compareAndSet(-1L, ((Long) this.zzo.get()).longValue());
                    return this.zzp.get();
                } catch (InterruptedException | ExecutionException unused) {
                }
            }
        }
        return -1L;
    }

    public final boolean zzn() {
        return this.zzj;
    }

    public final boolean zzo() {
        return this.zzm;
    }

    public final boolean zzp() {
        return this.zzl;
    }

    public final boolean zzq() {
        return this.zzk;
    }
}
