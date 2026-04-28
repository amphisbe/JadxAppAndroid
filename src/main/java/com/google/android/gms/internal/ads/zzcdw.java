package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdw extends zzcdn implements zzcbr {
    public static final /* synthetic */ int zzd = 0;
    private zzcbs zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private zzcdf zzi;
    private long zzj;
    private long zzk;

    public zzcdw(zzccb zzccbVar, zzcca zzccaVar) {
        super(zzccbVar);
        zzceo zzceoVar = new zzceo(zzccbVar.getContext(), zzccaVar, (zzccb) this.zzc.get(), null);
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("ExoPlayerAdapter initialized.");
        this.zze = zzceoVar;
        zzceoVar.zzL(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void zzb(zzcdw zzcdwVar) throws Throwable {
        String str;
        zzcdw zzcdwVar2;
        zzcdw zzcdwVar3;
        long jLongValue;
        long jIntValue;
        boolean zBooleanValue;
        zzcdw zzcdwVar4;
        long j;
        long j9;
        String str2;
        zzcdw zzcdwVar5;
        long j10;
        String strZzc = zzc(zzcdwVar.zzf);
        try {
            jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzP)).longValue() * 1000;
            jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzu)).intValue();
            zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcc)).booleanValue();
        } catch (Exception e2) {
            e = e2;
            str = strZzc;
            zzcdwVar2 = zzcdwVar;
        }
        try {
            synchronized (zzcdwVar) {
                try {
                    if (com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - zzcdwVar.zzj > jLongValue) {
                        throw new IOException("Timeout reached. Limit: " + jLongValue + " ms");
                    }
                    if (zzcdwVar.zzg) {
                        throw new IOException("Abort requested before buffering finished. ");
                    }
                    if (!zzcdwVar.zzh) {
                        if (!zzcdwVar.zze.zzV()) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        long jZzz = zzcdwVar.zze.zzz();
                        if (jZzz > 0) {
                            long jZzv = zzcdwVar.zze.zzv();
                            if (jZzv != zzcdwVar.zzk) {
                                try {
                                    j9 = jIntValue;
                                    str2 = strZzc;
                                    try {
                                        zzcdwVar.zzo(zzcdwVar.zzf, strZzc, jZzv, jZzz, jZzv > 0, zBooleanValue ? zzcdwVar.zze.zzA() : -1L, zBooleanValue ? zzcdwVar.zze.zzx() : -1L, zBooleanValue ? zzcdwVar.zze.zzB() : -1L, zzcbs.zzs(), zzcbs.zzu());
                                        zzcdwVar5 = zzcdwVar;
                                        j = jZzv;
                                    } catch (Throwable th) {
                                        th = th;
                                        zzcdwVar5 = zzcdwVar;
                                        str = str2;
                                        zzcdwVar2 = zzcdwVar5;
                                        try {
                                            throw th;
                                        } catch (Exception e10) {
                                            e = e10;
                                            String strH = AbstractC4549a.h("Failed to preload url ", zzcdwVar2.zzf, " Exception: ", e.getMessage());
                                            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                                            com.google.android.gms.ads.internal.util.client.zzo.zzj(strH);
                                            com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                            zzcdwVar.release();
                                            zzcdwVar2.zzg(zzcdwVar2.zzf, str, "error", zzd("error", e));
                                            zzcdwVar3 = zzcdwVar2;
                                            com.google.android.gms.ads.internal.zzv.zzA().zzc(zzcdwVar3.zzi);
                                        }
                                    }
                                    try {
                                        zzcdwVar5.zzk = j;
                                        j10 = jZzz;
                                        zzcdwVar5 = zzcdwVar5;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str = str2;
                                        zzcdwVar2 = zzcdwVar5;
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    str2 = strZzc;
                                    zzcdwVar5 = zzcdwVar;
                                }
                            } else {
                                j = jZzv;
                                j9 = jIntValue;
                                str2 = strZzc;
                                zzcdwVar5 = zzcdwVar;
                                j10 = jZzz;
                            }
                            if (j >= j10) {
                                zzcdwVar5.zzj(zzcdwVar5.zzf, str2, j10);
                                zzcdwVar3 = zzcdwVar5;
                            } else {
                                long jZzw = zzcdwVar5.zze.zzw();
                                zzcdwVar4 = zzcdwVar5;
                                if (jZzw >= j9) {
                                    zzcdwVar4 = zzcdwVar5;
                                    if (j > 0) {
                                        zzcdwVar3 = zzcdwVar5;
                                    }
                                }
                            }
                        } else {
                            zzcdwVar4 = zzcdwVar;
                        }
                        zzcdwVar4.zzx(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzQ)).longValue());
                        return;
                    }
                    zzcdwVar3 = zzcdwVar;
                    com.google.android.gms.ads.internal.zzv.zzA().zzc(zzcdwVar3.zzi);
                } catch (Throwable th4) {
                    th = th4;
                    str = strZzc;
                    zzcdwVar2 = zzcdwVar;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            zzcdwVar2 = zBooleanValue;
        }
    }

    public static final String zzc(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzk(str)));
    }

    private static String zzd(String str, Exception exc) {
        return str + "/" + exc.getClass().getCanonicalName() + ":" + exc.getMessage();
    }

    private final void zzx(long j) {
        com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcdv
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                zzcdw.zzb(this.zza);
            }
        }, j);
    }

    @Override // com.google.android.gms.internal.ads.zzcdn, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzcbs zzcbsVar = this.zze;
        if (zzcbsVar != null) {
            zzcbsVar.zzL(null);
            this.zze.zzH();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzD(int i7, int i9) {
    }

    public final zzcbs zza() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzL(null);
        zzcbs zzcbsVar = this.zze;
        this.zze = null;
        return zzcbsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final void zzf() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzg(this.zzf, zzc(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzi(final boolean z3, final long j) {
        final zzccb zzccbVar = (zzccb) this.zzc.get();
        if (zzccbVar != null) {
            zzcaf.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcdu
                @Override // java.lang.Runnable
                public final void run() {
                    zzccbVar.zzv(z3, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzk(String str, Exception exc) {
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzk("Precache error", exc);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzl(String str, Exception exc) {
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzk("Precache exception", exc);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onException");
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzm(int i7) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final void zzp(int i7) {
        this.zze.zzJ(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final void zzq(int i7) {
        this.zze.zzK(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final void zzr(int i7) {
        this.zze.zzM(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final void zzs(int i7) {
        this.zze.zzN(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final boolean zzt(String str) {
        return zzu(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.ads.zzccb] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.android.gms.internal.ads.zzcdn, com.google.android.gms.internal.ads.zzcdw] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.android.gms.internal.ads.zzcdw] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzcdn] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.google.android.gms.internal.ads.zzcdn
    public final boolean zzu(String str, String[] strArr) throws Throwable {
        ?? r62;
        String str2;
        ?? r52;
        long j;
        long j9;
        ?? r63;
        ?? r53;
        long j10;
        long j11;
        long j12;
        String str3;
        long j13;
        ?? r15 = this;
        ?? r13 = str;
        r15.zzf = r13;
        String strZzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i7 = 0; i7 < strArr.length; i7++) {
                uriArr[i7] = Uri.parse(strArr[i7]);
            }
            r15.zze.zzF(uriArr, r15.zzb);
            ?? r02 = (zzccb) r15.zzc.get();
            if (r02 != 0) {
                r02.zzt(strZzc, r15);
            }
            Clock clockZzD = com.google.android.gms.ads.internal.zzv.zzD();
            long jCurrentTimeMillis = clockZzD.currentTimeMillis();
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzQ)).longValue();
            long jLongValue2 = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzP)).longValue() * 1000;
            long jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzu)).intValue();
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcc)).booleanValue();
            long j14 = -1;
            long j15 = jIntValue;
            r13 = r13;
            r15 = r15;
            while (true) {
                synchronized (this) {
                    try {
                        if (clockZzD.currentTimeMillis() - jCurrentTimeMillis > jLongValue2) {
                            throw new IOException("Timeout reached. Limit: " + jLongValue2 + " ms");
                        }
                        if (r15.zzg) {
                            throw new IOException("Abort requested before buffering finished. ");
                        }
                        if (r15.zzh) {
                            break;
                        }
                        if (!r15.zze.zzV()) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        long jZzz = r15.zze.zzz();
                        if (jZzz > 0) {
                            long jZzv = r15.zze.zzv();
                            if (jZzv != j14) {
                                try {
                                    j11 = j15;
                                    long j16 = jZzz;
                                    j9 = jLongValue2;
                                    j12 = jLongValue;
                                    str3 = strZzc;
                                    try {
                                        zzo(str, strZzc, jZzv, j16, jZzv > 0, zBooleanValue ? r15.zze.zzA() : -1L, zBooleanValue ? r15.zze.zzx() : -1L, zBooleanValue ? r15.zze.zzB() : -1L, zzcbs.zzs(), zzcbs.zzu());
                                        j14 = jZzv;
                                        j13 = jZzz;
                                        r63 = j16;
                                    } catch (Throwable th) {
                                        th = th;
                                        r52 = this;
                                        r62 = str;
                                        str2 = str3;
                                        try {
                                            throw th;
                                        } catch (Exception e2) {
                                            e = e2;
                                            String strH = AbstractC4549a.h("Failed to preload url ", r62, " Exception: ", e.getMessage());
                                            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                                            com.google.android.gms.ads.internal.util.client.zzo.zzj(strH);
                                            com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                            release();
                                            r52.zzg(r62, str2, "error", zzd("error", e));
                                            return false;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str3 = strZzc;
                                }
                            } else {
                                j11 = j15;
                                j9 = jLongValue2;
                                j12 = jLongValue;
                                str3 = strZzc;
                                j13 = jZzz;
                                r63 = j15;
                            }
                            r53 = (jZzv > j13 ? 1 : (jZzv == j13 ? 0 : -1));
                            if (r53 >= 0) {
                                zzj(str, str3, j13);
                            } else {
                                try {
                                    zzcdw zzcdwVar = this;
                                    r63 = str;
                                    str2 = str3;
                                    if (zzcdwVar.zze.zzw() < j11 || jZzv <= 0) {
                                        j10 = j12;
                                        r53 = zzcdwVar;
                                        j = j11;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r52 = r53;
                                    r62 = r63;
                                    throw th;
                                }
                            }
                        } else {
                            j = j15;
                            j9 = jLongValue2;
                            r63 = r13;
                            str2 = strZzc;
                            r53 = r15;
                            j10 = jLongValue;
                        }
                        try {
                            r53.wait(j10);
                        } catch (InterruptedException unused) {
                            throw new IOException("Wait interrupted.");
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r62 = r13;
                        str2 = strZzc;
                        r52 = r15;
                    }
                }
                jLongValue = j10;
                r15 = r53;
                r13 = r63;
                strZzc = str2;
                j15 = j;
                jLongValue2 = j9;
            }
            return true;
        } catch (Exception e10) {
            e = e10;
            r62 = r13;
            str2 = strZzc;
            r52 = r15;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzv() {
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final boolean zzw(String str, String[] strArr, zzcdf zzcdfVar) {
        this.zzf = str;
        this.zzi = zzcdfVar;
        String strZzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i7 = 0; i7 < strArr.length; i7++) {
                uriArr[i7] = Uri.parse(strArr[i7]);
            }
            this.zze.zzF(uriArr, this.zzb);
            zzccb zzccbVar = (zzccb) this.zzc.get();
            if (zzccbVar != null) {
                zzccbVar.zzt(strZzc, this);
            }
            this.zzj = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
            this.zzk = -1L;
            zzx(0L);
            return true;
        } catch (Exception e2) {
            String strH = AbstractC4549a.h("Failed to preload url ", str, " Exception: ", e2.getMessage());
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(strH);
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e2, "VideoStreamExoPlayerCache.preload");
            release();
            zzg(str, strZzc, "error", zzd("error", e2));
            return false;
        }
    }
}
