package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcdj implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ boolean zzg;
    final /* synthetic */ int zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ zzcdn zzj;

    public zzcdj(zzcdn zzcdnVar, String str, String str2, int i7, int i9, long j, long j9, boolean z3, int i10, int i11) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i7;
        this.zzd = i9;
        this.zze = j;
        this.zzf = j9;
        this.zzg = z3;
        this.zzh = i10;
        this.zzi = i11;
        Objects.requireNonNull(zzcdnVar);
        this.zzj = zzcdnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap mapQ = N.q(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        mapQ.put("src", this.zza);
        mapQ.put("cachedSrc", this.zzb);
        mapQ.put("bytesLoaded", Integer.toString(this.zzc));
        mapQ.put("totalBytes", Integer.toString(this.zzd));
        mapQ.put("bufferedDuration", Long.toString(this.zze));
        mapQ.put("totalDuration", Long.toString(this.zzf));
        mapQ.put("cacheReady", true != this.zzg ? "0" : "1");
        mapQ.put("playerCount", Integer.toString(this.zzh));
        mapQ.put("playerPreparedCount", Integer.toString(this.zzi));
        zzcdn.zze(this.zzj, "onPrecacheEvent", mapQ);
    }
}
