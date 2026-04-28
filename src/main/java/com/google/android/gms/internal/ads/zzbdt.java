package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzbdt {
    private final List zza = new LinkedList();
    private final Map zzb;
    private final Object zzc;

    public zzbdt(boolean z3, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzb = linkedHashMap;
        this.zzc = new Object();
        linkedHashMap.put(TextureRenderKeys.KEY_IS_ACTION, "make_wv");
        linkedHashMap.put("ad_format", str2);
    }

    public static final zzbdq zzf() {
        return new zzbdq(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime(), null, null);
    }

    public final zzbds zza() {
        zzbds zzbdsVar;
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcc)).booleanValue();
        StringBuilder sb2 = new StringBuilder();
        HashMap map = new HashMap();
        synchronized (this.zzc) {
            try {
                List<zzbdq> list = this.zza;
                for (zzbdq zzbdqVar : list) {
                    long jZza = zzbdqVar.zza();
                    String strZzc = zzbdqVar.zzc();
                    zzbdq zzbdqVarZzb = zzbdqVar.zzb();
                    if (zzbdqVarZzb != null && jZza > 0) {
                        long jZza2 = jZza - zzbdqVarZzb.zza();
                        sb2.append(strZzc);
                        sb2.append('.');
                        sb2.append(jZza2);
                        sb2.append(',');
                        if (zBooleanValue) {
                            if (map.containsKey(Long.valueOf(zzbdqVarZzb.zza()))) {
                                StringBuilder sb3 = (StringBuilder) map.get(Long.valueOf(zzbdqVarZzb.zza()));
                                sb3.append('+');
                                sb3.append(strZzc);
                            } else {
                                map.put(Long.valueOf(zzbdqVarZzb.zza()), new StringBuilder(strZzc));
                            }
                        }
                    }
                }
                list.clear();
                String string = null;
                if (!TextUtils.isEmpty(null)) {
                    sb2.append((String) null);
                } else if (sb2.length() > 0) {
                    sb2.setLength(sb2.length() - 1);
                }
                StringBuilder sb4 = new StringBuilder();
                if (zBooleanValue) {
                    for (Map.Entry entry : map.entrySet()) {
                        sb4.append((CharSequence) entry.getValue());
                        sb4.append('.');
                        sb4.append(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() + (((Long) entry.getKey()).longValue() - com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime()));
                        sb4.append(',');
                    }
                    if (sb4.length() > 0) {
                        sb4.setLength(sb4.length() - 1);
                    }
                    string = sb4.toString();
                }
                zzbdsVar = new zzbds(sb2.toString(), string);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdsVar;
    }

    public final Map zzb() {
        Map map;
        synchronized (this.zzc) {
            com.google.android.gms.ads.internal.zzv.zzp().zzg();
            map = this.zzb;
        }
        return map;
    }

    public final void zzc(@Nullable zzbdt zzbdtVar) {
        synchronized (this.zzc) {
        }
    }

    public final void zzd(String str, String str2) {
        zzbdj zzbdjVarZzg;
        if (TextUtils.isEmpty(str2) || (zzbdjVarZzg = com.google.android.gms.ads.internal.zzv.zzp().zzg()) == null) {
            return;
        }
        synchronized (this.zzc) {
            zzbdp zzbdpVarZza = zzbdjVarZzg.zza(str);
            Map map = this.zzb;
            map.put(str, zzbdpVarZza.zza((String) map.get(str), str2));
        }
    }

    public final boolean zze(zzbdq zzbdqVar, long j, String... strArr) {
        synchronized (this.zzc) {
            this.zza.add(new zzbdq(j, strArr[0], zzbdqVar));
        }
        return true;
    }
}
