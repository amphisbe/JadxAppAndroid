package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcdi implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ long zzg;
    final /* synthetic */ boolean zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ int zzj;
    final /* synthetic */ zzcdn zzk;

    public zzcdi(zzcdn zzcdnVar, String str, String str2, long j, long j9, long j10, long j11, long j12, boolean z3, int i7, int i9) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.zzd = j9;
        this.zze = j10;
        this.zzf = j11;
        this.zzg = j12;
        this.zzh = z3;
        this.zzi = i7;
        this.zzj = i9;
        Objects.requireNonNull(zzcdnVar);
        this.zzk = zzcdnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap mapQ = N.q(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        mapQ.put("src", this.zza);
        mapQ.put("cachedSrc", this.zzb);
        mapQ.put("bufferedDuration", Long.toString(this.zzc));
        mapQ.put("totalDuration", Long.toString(this.zzd));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcc)).booleanValue()) {
            mapQ.put("qoeLoadedBytes", Long.toString(this.zze));
            mapQ.put("qoeCachedBytes", Long.toString(this.zzf));
            mapQ.put("totalBytes", Long.toString(this.zzg));
            mapQ.put("reportTime", Long.toString(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis()));
        }
        mapQ.put("cacheReady", true != this.zzh ? "0" : "1");
        mapQ.put("playerCount", Integer.toString(this.zzi));
        mapQ.put("playerPreparedCount", Integer.toString(this.zzj));
        zzcdn.zze(this.zzk, "onPrecacheEvent", mapQ);
    }
}
