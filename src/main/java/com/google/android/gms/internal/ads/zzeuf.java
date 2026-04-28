package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeuf {
    private final Context zza;
    private final Set zzb;
    private final Executor zzc;
    private final zzfhu zzd;
    private final zzdsj zze;
    private long zzf = 0;
    private int zzg = 0;

    public zzeuf(Context context, Executor executor, Set set, zzfhu zzfhuVar, zzdsj zzdsjVar) {
        this.zza = context;
        this.zzc = executor;
        this.zzb = set;
        this.zzd = zzfhuVar;
        this.zze = zzdsjVar;
    }

    public static /* synthetic */ void zzb(zzeuf zzeufVar, long j, zzeuc zzeucVar, Bundle bundle) {
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - j;
        if (((Boolean) zzbfg.zza.zze()).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal runtime (ms) : " + zzfwg.zzc(zzeucVar.getClass().getCanonicalName()) + " = " + jElapsedRealtime);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcq)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcw)).booleanValue()) {
                synchronized (zzeufVar) {
                    bundle.putLong("sig" + zzeucVar.zza(), jElapsedRealtime);
                }
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzco)).booleanValue()) {
            zzdsi zzdsiVarZza = zzeufVar.zze.zza();
            zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "lat_ms");
            zzdsiVarZza.zzb("lat_grp", "sig_lat_grp");
            zzdsiVarZza.zzb("lat_id", String.valueOf(zzeucVar.zza()));
            zzdsiVarZza.zzb("clat_ms", String.valueOf(jElapsedRealtime));
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcp)).booleanValue()) {
                synchronized (zzeufVar) {
                    zzeufVar.zzg++;
                }
                zzdsiVarZza.zzb("seq_num", com.google.android.gms.ads.internal.zzv.zzp().zzh().zzd());
                synchronized (zzeufVar) {
                    try {
                        if (zzeufVar.zzg == zzeufVar.zzb.size() && zzeufVar.zzf != 0) {
                            zzeufVar.zzg = 0;
                            String strValueOf = String.valueOf(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzeufVar.zzf);
                            if (zzeucVar.zza() <= 39 || zzeucVar.zza() >= 52) {
                                zzdsiVarZza.zzb("lat_clsg", strValueOf);
                            } else {
                                zzdsiVarZza.zzb("lat_gmssg", strValueOf);
                            }
                        }
                    } finally {
                    }
                }
            }
            zzdsiVarZza.zzk();
        }
    }

    public final j6.c zza(final Object obj, @Nullable final Bundle bundle, final boolean z3) {
        zzfhj zzfhjVarZza = zzfhi.zza(this.zza, 8);
        zzfhjVarZza.zzi();
        Set<zzeuc> set = this.zzb;
        final ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        zzbcv zzbcvVar = zzbde.zzmg;
        if (!((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).split(","));
        }
        List list = arrayList2;
        this.zzf = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
        final Bundle bundle2 = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcq)).booleanValue() && bundle != null) {
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
            if (obj instanceof zzcva) {
                bundle.putLong(zzdrr.CLIENT_SIGNALS_START.zza(), jCurrentTimeMillis);
            } else {
                bundle.putLong(zzdrr.GMS_SIGNALS_START.zza(), jCurrentTimeMillis);
            }
        }
        for (final zzeuc zzeucVar : set) {
            if (!list.contains(String.valueOf(zzeucVar.zza()))) {
                final long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
                j6.c cVarZzb = zzeucVar.zzb();
                cVarZzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeud
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzeuf.zzb(this.zza, jElapsedRealtime, zzeucVar, bundle2);
                    }
                }, zzcaf.zzg);
                arrayList.add(cVarZzb);
            }
        }
        j6.c cVarZza = zzgdn.zzb(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeue
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object obj2;
                Bundle bundle3;
                Iterator it = arrayList.iterator();
                while (true) {
                    obj2 = obj;
                    if (!it.hasNext()) {
                        break;
                    }
                    zzeub zzeubVar = (zzeub) ((j6.c) it.next()).get();
                    if (zzeubVar != null) {
                        boolean z7 = z3;
                        zzeubVar.zzb(obj2);
                        if (z7) {
                            zzeubVar.zza(obj2);
                        }
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcq)).booleanValue() && (bundle3 = bundle) != null) {
                    Bundle bundle4 = bundle2;
                    long jCurrentTimeMillis2 = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
                    if (obj2 instanceof zzcva) {
                        bundle3.putLong(zzdrr.CLIENT_SIGNALS_END.zza(), jCurrentTimeMillis2);
                        bundle3.putBundle("client_sig_latency_key", bundle4);
                    } else {
                        bundle3.putLong(zzdrr.GMS_SIGNALS_END.zza(), jCurrentTimeMillis2);
                        bundle3.putBundle("gms_sig_latency_key", bundle4);
                    }
                }
                return obj2;
            }
        }, this.zzc);
        if (zzfhx.zza()) {
            zzfht.zza(cVarZza, this.zzd, zzfhjVarZza);
        }
        return cVarZza;
    }
}
