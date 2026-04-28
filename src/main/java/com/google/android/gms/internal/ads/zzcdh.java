package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcdh implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzcdn zze;

    public zzcdh(zzcdn zzcdnVar, String str, String str2, int i7, int i9, boolean z3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i7;
        this.zzd = i9;
        Objects.requireNonNull(zzcdnVar);
        this.zze = zzcdnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap mapQ = N.q(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        mapQ.put("src", this.zza);
        mapQ.put("cachedSrc", this.zzb);
        mapQ.put("bytesLoaded", Integer.toString(this.zzc));
        mapQ.put("totalBytes", Integer.toString(this.zzd));
        mapQ.put("cacheReady", "0");
        zzcdn.zze(this.zze, "onPrecacheEvent", mapQ);
    }
}
