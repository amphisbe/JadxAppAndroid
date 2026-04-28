package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class zzuy {
    private static final AtomicLong zza = new AtomicLong();

    public zzuy(long j, zzgo zzgoVar, Uri uri, Map map, long j9, long j10, long j11) {
    }

    public static long zza() {
        return zza.getAndIncrement();
    }

    public zzuy(long j, zzgo zzgoVar, long j9) {
        Uri uri = zzgoVar.zza;
        Collections.emptyMap();
    }
}
