package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaxr extends zzayk {
    private final Map zzh;
    private final View zzi;
    private final Context zzj;

    public zzaxr(zzawx zzawxVar, String str, String str2, zzast zzastVar, int i7, int i9, Map map, View view, Context context) {
        super(zzawxVar, "q8irn8XqClynUBOsRuq73Jawzwc3gJeVDnk3iDYtMcevrbEAuNWFzcNhN+feXrfp", "dam+Wb9GR7yMSr36KIsK6PGM3yrtzGfNR9lAtk4lliE=", zzastVar, i7, 85);
        this.zzh = map;
        this.zzi = view;
        this.zzj = context;
    }

    private final long zzb(int i7) {
        Map map = this.zzh;
        Integer numValueOf = Integer.valueOf(i7);
        if (map.containsKey(numValueOf)) {
            return ((Long) map.get(numValueOf)).longValue();
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzayk
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long[] jArr = {zzb(1), zzb(2)};
        Context contextZzb = this.zzj;
        if (contextZzb == null) {
            contextZzb = this.zza.zzb();
        }
        long[] jArr2 = (long[]) this.zze.invoke(null, jArr, contextZzb, this.zzi);
        long j = jArr2[0];
        Map map = this.zzh;
        map.put(1, Long.valueOf(jArr2[1]));
        long j9 = jArr2[2];
        map.put(2, Long.valueOf(jArr2[3]));
        zzast zzastVar = this.zzd;
        synchronized (zzastVar) {
            zzastVar.zzt(j);
            zzastVar.zzs(j9);
        }
    }
}
